package android.webkit;

import android.content.Context;
import android.view.View;

/**
 * Desktop stub：不创建真实渲染，loadUrl 只记录地址。
 * 依赖 WebView 注入 JS 取 cookie 的源在桌面抓不到值（会走空结果分支），但类加载与主流程不崩。
 */
public class WebView extends View {
    private String url;
    private WebViewClient webViewClient;
    private WebChromeClient webChromeClient;
    private final WebSettings settings = new WebSettings();

    public WebView(Context context) {
        super(context);
    }

    public void loadUrl(String url) {
        this.url = url;
    }

    public void loadData(String data, String mimeType, String encoding) {
    }

    public void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
    }

    public void evaluateJavascript(String script, ValueCallback<String> callback) {
        if (callback != null) callback.onReceiveValue("null");
    }

    public void addJavascriptInterface(Object object, String name) {
    }

    public void setWebViewClient(WebViewClient client) {
        this.webViewClient = client;
    }

    public WebViewClient getWebViewClient() {
        return webViewClient;
    }

    public void setWebChromeClient(WebChromeClient client) {
        this.webChromeClient = client;
    }

    public WebSettings getSettings() {
        return settings;
    }

    public String getUrl() {
        return url;
    }

    public void reload() {
    }

    public void stopLoading() {
    }

    public void destroy() {
    }

    public void clearCache(boolean includeDiskFiles) {
    }

    public void clearHistory() {
    }

    public void setUserAgentString(String ua) {
        settings.setUserAgentString(ua);
    }

    public void postUrl(String url, byte[] postData) {
        this.url = url;
    }

    public static void setWebContentsDebuggingEnabled(boolean enabled) {
    }
}