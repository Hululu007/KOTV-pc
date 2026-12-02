package android.webkit;

public class WebSettings {
    public static final int MIXED_CONTENT_ALWAYS_ALLOW = 0;
    public static final int MIXED_CONTENT_NEVER_ALLOW = 1;
    public static final int MIXED_CONTENT_COMPATIBILITY_MODE = 2;

    private String userAgent = "";

    public void setJavaScriptEnabled(boolean flag) {
    }

    public void setDomStorageEnabled(boolean flag) {
    }

    public void setDatabaseEnabled(boolean flag) {
    }

    public void setAllowFileAccess(boolean flag) {
    }

    public void setAllowContentAccess(boolean flag) {
    }

    public void setLoadsImagesAutomatically(boolean flag) {
    }

    public void setSupportZoom(boolean flag) {
    }

    public void setUseWideViewPort(boolean flag) {
    }

    public void setLoadWithOverviewMode(boolean flag) {
    }

    public void setBuiltInZoomControls(boolean flag) {
    }

    public void setDisplayZoomControls(boolean flag) {
    }

    public void setMixedContentMode(int mode) {
    }

    public void setMediaPlaybackRequiresUserGesture(boolean require) {
    }

    public void setCacheMode(int mode) {
    }

    public void setUserAgentString(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getUserAgentString() {
        return userAgent == null ? "" : userAgent;
    }
}