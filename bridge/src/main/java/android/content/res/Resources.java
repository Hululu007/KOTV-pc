package android.content.res;

import android.util.DisplayMetrics;

/** Desktop stub：没有资源表，统一返回 0 / 空串，避免站点取 R 资源时抛异常。 */
public class Resources {
    private final DisplayMetrics metrics = new DisplayMetrics();

    public int getIdentifier(String name, String defType, String defPackage) {
        return 0;
    }

    public String getString(int id) {
        return "";
    }

    public String getString(int id, Object... formatArgs) {
        return "";
    }

    public CharSequence getText(int id) {
        return "";
    }

    public int getColor(int id) {
        return 0;
    }

    public DisplayMetrics getDisplayMetrics() {
        return metrics;
    }
}