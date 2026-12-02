package android.graphics;

public class Bitmap {
    private final int width;
    private final int height;

    public Bitmap(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean compress(CompressFormat format, int quality, java.io.OutputStream stream) {
        return false;
    }

    public void recycle() {
    }

    public boolean isRecycled() {
        return false;
    }

    public static Bitmap createBitmap(int width, int height, Config config) {
        return new Bitmap(width, height);
    }

    public static Bitmap createBitmap(Bitmap source) {
        return source;
    }

    public static Bitmap createScaledBitmap(Bitmap source, int width, int height, boolean filter) {
        return new Bitmap(width, height);
    }

    public enum CompressFormat {
        JPEG, PNG, WEBP
    }

    public enum Config {
        ALPHA_8, RGB_565, ARGB_4444, ARGB_8888
    }
}