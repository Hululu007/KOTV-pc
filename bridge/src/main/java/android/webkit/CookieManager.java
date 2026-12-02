package android.webkit;

import java.util.HashMap;
import java.util.Map;

/**
 * Desktop stub：桌面没有 WebView 的 cookie 库，这里用进程内 Map 模拟。
 * 手工 setCookie / getCookie 可用（扫码登录类源若自行注入 cookie 仍能工作），
 * 但依赖真实 WebView 抓取 cookie 的源在桌面不可用。
 */
public class CookieManager {
    private static final CookieManager INSTANCE = new CookieManager();
    private final Map<String, String> cookies = new HashMap<>();

    public static CookieManager getInstance() {
        return INSTANCE;
    }

    public void setAcceptCookie(boolean accept) {
    }

    public void setAcceptThirdPartyCookies(Object webView, boolean accept) {
    }

    public String getCookie(String url) {
        String value = cookies.get(host(url));
        return value == null ? "" : value;
    }

    public void setCookie(String url, String value) {
        if (url == null) return;
        cookies.put(host(url), value == null ? "" : value);
    }

    public void setCookie(String url, String value, ValueCallback<Boolean> callback) {
        setCookie(url, value);
        if (callback != null) callback.onReceiveValue(Boolean.TRUE);
    }

    public void removeAllCookies(ValueCallback<Boolean> callback) {
        cookies.clear();
        if (callback != null) callback.onReceiveValue(Boolean.TRUE);
    }

    public void removeSessionCookies(ValueCallback<Boolean> callback) {
        if (callback != null) callback.onReceiveValue(Boolean.TRUE);
    }

    public void flush() {
    }

    private static String host(String url) {
        if (url == null) return "";
        int scheme = url.indexOf("://");
        String rest = scheme >= 0 ? url.substring(scheme + 3) : url;
        int slash = rest.indexOf('/');
        return slash >= 0 ? rest.substring(0, slash) : rest;
    }
}