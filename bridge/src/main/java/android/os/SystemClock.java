package android.os;

/** 桌面 shim：站点拿它做超时/耗时计算，桌面用单调时钟等价实现。 */
public final class SystemClock {

    private SystemClock() {
    }

    public static long elapsedRealtime() {
        return System.nanoTime() / 1_000_000L;
    }

    public static long elapsedRealtimeNanos() {
        return System.nanoTime();
    }

    public static long uptimeMillis() {
        return System.nanoTime() / 1_000_000L;
    }

    public static long currentThreadTimeMillis() {
        return System.nanoTime() / 1_000_000L;
    }

    public static void sleep(long ms) {
        try {
            Thread.sleep(Math.max(0L, ms));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static boolean setCurrentTimeMillis(long millis) {
        return false;
    }
}
