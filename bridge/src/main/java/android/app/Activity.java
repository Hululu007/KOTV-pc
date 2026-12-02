package android.app;

import android.content.Context;

/** Desktop JVM stub；真机由 Android SDK 提供。 */
public class Activity extends Context {

    private final android.view.Window window = new android.view.Window();

    public boolean isFinishing() {
        return false;
    }

    public boolean isDestroyed() {
        return false;
    }

    public android.view.Window getWindow() {
        return window;
    }

    public void setContentView(android.view.View view) {
    }

    public void setContentView(int layoutResId) {
    }

    public android.view.View findViewById(int id) {
        return null;
    }

    public void runOnUiThread(Runnable action) {
        if (action != null) action.run();
    }

    public void finish() {
    }

    public android.content.Intent getIntent() {
        return new android.content.Intent();
    }
}
