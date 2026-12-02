package com.bobo.kotv.bridge;

import com.googlecode.d2j.dex.Dex2jar;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * 桌面 JVM 只认 {@code .class}：站点 jar 若只有 {@code classes.dex}
 * （TvJar {@code fastJar} / CatVodSpider 产物），先用 dex2jar 反编译出 class，
 * 再交给 {@link java.net.URLClassLoader}。
 *
 * <p>与安卓 {@code JarDexer}（{@code .class} → D8 → dex，给 {@code DexClassLoader}）
 * 方向相反，两者互补：同一份站点源码，PC 侧用 class 包、安卓侧用 dex 包，
 * 反向也要吃得下。
 */
final class DexToClassJar {

    private static final String CACHE_DIR = "kotv_dex2class";
    private static final String SUFFIX = "-dex2class.jar";
    /**
     * 缓存格式版本：转换/修补逻辑变更时必须递增，否则会命中旧产物。
     * v2 = 增加 {@code java/util/Object} 修正。
     */
    private static final String CACHE_VERSION = "v3";
    private static final byte[] DEX_MAGIC = new byte[]{'d', 'e', 'x', '\n'};
    /**
     * dex2jar / R8 会产出若干不存在的类型名，桌面 JVM 解析常量池时直接
     * {@code NoClassDefFoundError}。每一对长度必须相同，才能原地等长替换。
     */
    private static final byte[][] BROKEN_REFS = {
            // R8 脱糖把 java.lang.Object 写成 java.util.Object（Wogg/Quark/Baidu/Uc 全挂在这）
            "java/util/Object".getBytes(StandardCharsets.US_ASCII),
            // 反向错写：把 java.util.Objects 写成 java.lang.Objects（Girigiri）
            "java/lang/Objects".getBytes(StandardCharsets.US_ASCII),
    };
    private static final byte[][] FIXED_REFS = {
            "java/lang/Object".getBytes(StandardCharsets.US_ASCII),
            "java/util/Objects".getBytes(StandardCharsets.US_ASCII),
    };

    private DexToClassJar() {
    }

    /**
     * @param src 站点 jar，或裸 {@code .dex} 文件（Go 侧 {@code writeJarFile} 会接受 {@code dex\n} 头）
     * @return 可交给 URLClassLoader 的文件；不含 dex 时原样返回
     */
    static File ensureClassJar(File src) throws Exception {
        if (Thread.interrupted()) {
            throw new InterruptedException("dex2class interrupted");
        }
        if (src == null || !src.isFile() || src.length() == 0L) {
            throw new IOException("site jar missing: " + src);
        }

        boolean rawDex = isRawDex(src);
        boolean zip = !rawDex && isZip(src);
        if (!rawDex && !zip) {
            // 不是 zip 也不是 dex：保持原样，让上层给出「不是 jar」的原始报错。
            return src;
        }
        if (zip && hasClassEntry(src)) {
            // 已经是标准 JVM 包，一次解压都不必多做。
            return src;
        }

        List<byte[]> dexes = rawDex
                ? Collections.singletonList(Files.readAllBytes(src.toPath()))
                : readDexEntries(src);
        if (dexes.isEmpty()) {
            return src;
        }

        File dir = cacheDir();
        String key = cacheKey(src);
        File out = new File(dir, key + SUFFIX);
        if (isUsable(out)) {
            return out;
        }

        try {
            return convert(src, dexes, dir, key, out);
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e) {
            throw new IOException(
                    "dex2class failed for " + src.getName() + " (" + dexes.size() + " dex): "
                            + e.getMessage(),
                    e);
        }
    }

    private static File convert(File src, List<byte[]> dexes, File dir, String key, File out)
            throws Exception {
        File tmp = new File(dir, key + SUFFIX + ".tmp");
        //noinspection ResultOfMethodCallIgnored
        tmp.delete();

        Set<String> written = new HashSet<>();
        List<String> failures = new ArrayList<>();
        int classes = 0;

        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(tmp))) {
            for (int i = 0; i < dexes.size(); i++) {
                if (Thread.interrupted()) {
                    throw new InterruptedException("dex2class interrupted");
                }
                File single = new File(dir, key + "-" + i + ".jar");
                //noinspection ResultOfMethodCallIgnored
                single.delete();
                try {
                    Dex2jar.from(dexes.get(i))
                            // dex 无 StackMapTable，必须让 ASM 重算，否则 Java 7+ 校验直接拒。
                            .skipDebug(true)
                            .optimizeSynchronized(true)
                            .topoLogicalSort(true)
                            .reUseReg(true)
                            .computeFrames(true)
                            .to(single.toPath());
                    classes += copyClasses(single, zos, written);
                } catch (Throwable t) {
                    failures.add("dex#" + i + "=" + t);
                } finally {
                    //noinspection ResultOfMethodCallIgnored
                    single.delete();
                }
            }
            // 站点 jar 里的 META-INF/services 等资源要跟着过去，否则 SPI 站点起不来。
            if (isZip(src)) {
                copyResources(src, zos, written);
            }
        }

        if (classes <= 0) {
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
            throw new IOException(
                    "no class produced"
                            + (failures.isEmpty() ? "" : " (" + String.join("; ", failures) + ")"));
        }
        if (!isUsable(tmp)) {
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
            throw new IOException("converted jar invalid");
        }

        //noinspection ResultOfMethodCallIgnored
        out.delete();
        try {
            Files.move(tmp.toPath(), out.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException moveFailed) {
            try (InputStream in = new FileInputStream(tmp);
                 FileOutputStream fos = new FileOutputStream(out)) {
                byte[] buf = new byte[64 * 1024];
                int n;
                while ((n = in.read(buf)) >= 0) {
                    fos.write(buf, 0, n);
                }
            }
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
        }
        return out;
    }

    /** 把单个 dex 转出的 class 追加进目标 zip；同名类保留先到者，返回写入数量。 */
    private static int copyClasses(File jar, ZipOutputStream zos, Set<String> written)
            throws IOException {
        int count = 0;
        try (ZipFile zf = new ZipFile(jar)) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (e.isDirectory()) {
                    continue;
                }
                String name = e.getName();
                if (!name.endsWith(".class") || !written.add(name)) {
                    continue;
                }
                zos.putNextEntry(new ZipEntry(name));
                zos.write(patchClass(readZip(zf, e)));
                zos.closeEntry();
                count++;
            }
        }
        return count;
    }

    /**
     * 修正 dex2jar 产物里的非法类型名 {@code java.util.Object}。
     *
     * <p>R8 脱糖后会留下 {@code Ljava/util/Object;} 的局部变量表与常量池条目，
     * 桌面 JVM 解析时直接 {@code NoClassDefFoundError: java/util/Object}
     * （Wogg / Quark / Baidu / Uc 等网盘源全挂在这）。
     *
     * <p>两者字节长度相同（16），可原地等长替换，不需要重算偏移。
     */
    private static byte[] patchClass(byte[] data) {
        if (data == null || data.length == 0) {
            return data;
        }
        for (int k = 0; k < BROKEN_REFS.length; k++) {
            byte[] broken = BROKEN_REFS[k];
            byte[] fixed = FIXED_REFS[k];
            if (broken.length != fixed.length || data.length < broken.length) {
                continue;
            }
            int from = 0;
            while (true) {
                int idx = indexOf(data, broken, from);
                if (idx < 0) {
                    break;
                }
                System.arraycopy(fixed, 0, data, idx, fixed.length);
                from = idx + fixed.length;
            }
        }
        return data;
    }

    private static int indexOf(byte[] data, byte[] needle, int from) {
        int last = data.length - needle.length;
        outer:
        for (int i = Math.max(from, 0); i <= last; i++) {
            for (int j = 0; j < needle.length; j++) {
                if (data[i + j] != needle[j]) {
                    continue outer;
                }
            }
            return i;
        }
        return -1;
    }

    /** 复制非代码条目（services / 配置 / 证书以外的一切）。 */
    private static void copyResources(File srcJar, ZipOutputStream zos, Set<String> written)
            throws IOException {
        try (ZipFile zf = new ZipFile(srcJar)) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (e.isDirectory()) {
                    continue;
                }
                String name = e.getName();
                if (name.endsWith(".class") || isDexName(name) || isSignature(name)) {
                    continue;
                }
                if (!written.add(name)) {
                    continue;
                }
                zos.putNextEntry(new ZipEntry(name));
                zos.write(readZip(zf, e));
                zos.closeEntry();
            }
        }
    }

    private static byte[] readZip(ZipFile zf, ZipEntry e) throws IOException {
        try (InputStream in = zf.getInputStream(e)) {
            return in.readAllBytes();
        }
    }

    private static List<byte[]> readDexEntries(File jar) {
        List<ZipEntry> found = new ArrayList<>();
        try (ZipFile zf = new ZipFile(jar)) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.isDirectory() && isDexName(e.getName())) {
                    found.add(e);
                }
            }
            // classes.dex 在前：多 dex 合并时主导类优先占位。
            found.sort(Comparator.comparing(e -> baseName(e.getName())));
            List<byte[]> out = new ArrayList<>(found.size());
            for (ZipEntry e : found) {
                out.add(readZip(zf, e));
            }
            return out;
        } catch (Throwable ignored) {
            return Collections.emptyList();
        }
    }

    private static boolean isDexName(String name) {
        String base = baseName(name).toLowerCase(Locale.US);
        return base.startsWith("classes") && base.endsWith(".dex");
    }

    private static boolean isSignature(String name) {
        String n = name.toUpperCase(Locale.US);
        return n.startsWith("META-INF/")
                && (n.endsWith(".SF") || n.endsWith(".RSA") || n.endsWith(".DSA")
                || n.startsWith("META-INF/SIG-") || n.endsWith("MANIFEST.MF"));
    }

    private static String baseName(String name) {
        int slash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
        return slash >= 0 ? name.substring(slash + 1) : name;
    }

    private static boolean hasClassEntry(File jar) {
        try (ZipFile zf = new ZipFile(jar)) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.isDirectory() && e.getName().endsWith(".class")) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static boolean isUsable(File f) {
        return f != null && f.isFile() && f.length() > 0L && hasClassEntry(f);
    }

    private static boolean isRawDex(File f) {
        byte[] head = readHead(f, 4);
        if (head.length < 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (head[i] != DEX_MAGIC[i]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isZip(File f) {
        byte[] head = readHead(f, 4);
        return head.length == 4
                && head[0] == 'P' && head[1] == 'K' && head[2] == 3 && head[3] == 4;
    }

    private static byte[] readHead(File f, int n) {
        byte[] buf = new byte[n];
        try (InputStream in = new FileInputStream(f)) {
            int read = 0;
            while (read < n) {
                int r = in.read(buf, read, n - read);
                if (r < 0) {
                    break;
                }
                read += r;
            }
            if (read == n) {
                return buf;
            }
            byte[] part = new byte[read];
            System.arraycopy(buf, 0, part, 0, read);
            return part;
        } catch (Throwable t) {
            return new byte[0];
        }
    }

    private static File cacheDir() throws IOException {
        File dir = new File(System.getProperty("java.io.tmpdir", "."), CACHE_DIR);
        if (!dir.isDirectory() && !dir.mkdirs() && !dir.isDirectory()) {
            throw new IOException("cannot create dex2class cache dir: " + dir);
        }
        return dir;
    }

    private static String cacheKey(File src) throws Exception {
        String seed = CACHE_VERSION + ":" + src.getAbsolutePath() + ":" + src.length() + ":" + src.lastModified();
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] dig = md.digest(seed.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder(dig.length * 2);
        for (byte b : dig) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
