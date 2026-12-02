package android.os;

/**
 * 桌面 shim：站点 jar 大量静态初始化会读 {@code Build.VERSION.SDK_INT}。
 * 缺这个类会让整个源以 {@code NoClassDefFoundError} 倒下（例如 SSLSocketFactoryCompat）。
 *
 * <p>桌面按近期 Android 行为对齐，避免站点走「低版本兼容」老分支。
 */
public final class Build {

    private Build() {
    }

    public static final String UNKNOWN = "unknown";
    public static final String BOARD = UNKNOWN;
    public static final String BOOTLOADER = UNKNOWN;
    public static final String BRAND = "KOTV";
    public static final String DEVICE = "desktop";
    public static final String DISPLAY = UNKNOWN;
    public static final String FINGERPRINT = UNKNOWN;
    public static final String HARDWARE = UNKNOWN;
    public static final String HOST = UNKNOWN;
    public static final String ID = UNKNOWN;
    public static final String MANUFACTURER = "KOTV";
    public static final String MODEL = "KOTV Desktop";
    public static final String PRODUCT = "kotv";
    public static final String TAGS = UNKNOWN;
    public static final String TYPE = "user";
    public static final String USER = UNKNOWN;
    public static final long TIME = 0L;
    public static final String SERIAL = UNKNOWN;

    public static final class VERSION {
        public static final int SDK_INT = 33;
        public static final String RELEASE = "13";
        public static final String CODENAME = "REL";
        public static final String INCREMENTAL = "1";
        public static final String SDK = "33";
        public static final String SECURITY_PATCH = "2024-01-01";
        public static final String PREVIEW_SDK_INT = "0";

        private VERSION() {
        }
    }

    public static final class VERSION_CODES {
        public static final int BASE = 1;
        public static final int BASE_1_1 = 2;
        public static final int CUPCAKE = 3;
        public static final int DONUT = 4;
        public static final int ECLAIR = 5;
        public static final int ECLAIR_0_1 = 6;
        public static final int ECLAIR_MR1 = 7;
        public static final int FROYO = 8;
        public static final int GINGERBREAD = 9;
        public static final int GINGERBREAD_MR1 = 10;
        public static final int HONEYCOMB = 11;
        public static final int HONEYCOMB_MR1 = 12;
        public static final int HONEYCOMB_MR2 = 13;
        public static final int ICE_CREAM_SANDWICH = 14;
        public static final int ICE_CREAM_SANDWICH_MR1 = 15;
        public static final int JELLY_BEAN = 16;
        public static final int JELLY_BEAN_MR1 = 17;
        public static final int JELLY_BEAN_MR2 = 18;
        public static final int KITKAT = 19;
        public static final int KITKAT_WATCH = 20;
        public static final int LOLLIPOP = 21;
        public static final int LOLLIPOP_MR1 = 22;
        public static final int M = 23;
        public static final int N = 24;
        public static final int N_MR1 = 25;
        public static final int O = 26;
        public static final int O_MR1 = 27;
        public static final int P = 28;
        public static final int Q = 29;
        public static final int R = 30;
        public static final int S = 31;
        public static final int S_V2 = 32;
        public static final int TIRAMISU = 33;
        public static final int UPSIDE_DOWN_CAKE = 34;

        private VERSION_CODES() {
        }
    }

    public static String getRadioVersion() {
        return UNKNOWN;
    }

    public static String getSerial() {
        return UNKNOWN;
    }
}
