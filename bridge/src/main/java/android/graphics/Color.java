package android.graphics;

public class Color {
    public static final int BLACK = 0xFF000000;
    public static final int DKGRAY = 0xFF444444;
    public static final int GRAY = 0xFF888888;
    public static final int LTGRAY = 0xFFCCCCCC;
    public static final int WHITE = 0xFFFFFFFF;
    public static final int RED = 0xFFFF0000;
    public static final int GREEN = 0xFF00FF00;
    public static final int BLUE = 0xFF0000FF;
    public static final int YELLOW = 0xFFFFFF00;
    public static final int CYAN = 0xFF00FFFF;
    public static final int MAGENTA = 0xFFFF00FF;
    public static final int TRANSPARENT = 0;

    public static int alpha(int color) {
        return (color >>> 24) & 0xFF;
    }

    public static int red(int color) {
        return (color >> 16) & 0xFF;
    }

    public static int green(int color) {
        return (color >> 8) & 0xFF;
    }

    public static int blue(int color) {
        return color & 0xFF;
    }

    public static int rgb(int red, int green, int blue) {
        return 0xFF000000 | (red << 16) | (green << 8) | blue;
    }

    public static int argb(int alpha, int red, int green, int blue) {
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }

    /** 支持 #RGB / #ARGB / #RRGGBB / #AARRGGBB，解析失败返回 0（桌面端只用于取色，不参与渲染）。 */
    public static int parseColor(String colorString) {
        if (colorString == null) return 0;
        String value = colorString.trim();
        if (!value.startsWith("#")) return 0;
        value = value.substring(1);
        try {
            if (value.length() == 3) {
                int r = Integer.parseInt(value.substring(0, 1), 16);
                int g = Integer.parseInt(value.substring(1, 2), 16);
                int b = Integer.parseInt(value.substring(2, 3), 16);
                return argb(255, r * 17, g * 17, b * 17);
            }
            if (value.length() == 4) {
                int a = Integer.parseInt(value.substring(0, 1), 16);
                int r = Integer.parseInt(value.substring(1, 2), 16);
                int g = Integer.parseInt(value.substring(2, 3), 16);
                int b = Integer.parseInt(value.substring(3, 4), 16);
                return argb(a * 17, r * 17, g * 17, b * 17);
            }
            long parsed = Long.parseLong(value, 16);
            if (value.length() == 6) {
                return (int) (0xFF000000L | parsed);
            }
            if (value.length() == 8) {
                return (int) parsed;
            }
        } catch (NumberFormatException ignored) {
        }
        return 0;
    }
}