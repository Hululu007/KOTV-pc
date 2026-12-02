package android.graphics;

import java.io.InputStream;

public class BitmapFactory {
    public static Bitmap decodeFile(String pathName) {
        return null;
    }

    public static Bitmap decodeByteArray(byte[] data, int offset, int length) {
        return null;
    }

    public static Bitmap decodeStream(InputStream stream) {
        return null;
    }

    public static Bitmap decodeResource(android.content.res.Resources res, int id) {
        return null;
    }

    public static class Options {
        public boolean inJustDecodeBounds;
        public int inSampleSize = 1;
        public Bitmap.Config inPreferredConfig;
    }
}