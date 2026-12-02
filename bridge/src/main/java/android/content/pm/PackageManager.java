package android.content.pm;

/** Desktop stub：站点通常只取 versionName / versionCode 做 UA 或缓存 key。 */
public class PackageManager {
    public static final int GET_ACTIVITIES = 0x00000001;
    public static final int GET_META_DATA = 0x00000080;

    public PackageInfo getPackageInfo(String packageName, int flags) {
        PackageInfo info = new PackageInfo();
        info.packageName = packageName == null ? "" : packageName;
        return info;
    }

    public static class PackageInfo {
        public String packageName = "";
        public String versionName = "1.0";
        public int versionCode = 1;
        public ApplicationInfo applicationInfo = new ApplicationInfo();
    }

    public static class ApplicationInfo {
        public String packageName = "";
        public String name = "";
        public int flags;
        public int targetSdkVersion = 33;
    }
}