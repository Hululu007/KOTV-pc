package android.util;

public final class Log {
    private Log() {}
    public static int v(String tag, String message) { return print("V", tag, message, null); }
    public static int d(String tag, String message) { return print("D", tag, message, null); }
    public static int i(String tag, String message) { return print("I", tag, message, null); }
    public static int w(String tag, String message) { return print("W", tag, message, null); }
    public static int w(String tag, String message, Throwable error) { return print("W", tag, message, error); }
    public static int e(String tag, String message) { return print("E", tag, message, null); }
    public static int e(String tag, String message, Throwable error) { return print("E", tag, message, error); }

    /** TvJar 基线里有按优先级打印的重载，站点直接调 {@code Log.println(priority, tag, msg)}。 */
    public static int println(int priority, String tag, String message) {
        return print(String.valueOf(priority), tag, message, null);
    }

    public static int v(String tag, String message, Throwable error) { return print("V", tag, message, error); }
    public static int d(String tag, String message, Throwable error) { return print("D", tag, message, error); }
    public static int i(String tag, String message, Throwable error) { return print("I", tag, message, error); }
    public static boolean isLoggable(String tag, int level) { return true; }
    public static String getStackTraceString(Throwable tr) {
        if (tr == null) return "";
        java.io.StringWriter sw = new java.io.StringWriter();
        tr.printStackTrace(new java.io.PrintWriter(sw));
        return sw.toString();
    }

    private static int print(String level, String tag, String message, Throwable error) {
        System.err.println(level + "/" + tag + ": " + message);
        if (error != null) error.printStackTrace(System.err);
        return 0;
    }
}
