package android.net;

import java.util.HashMap;
import java.util.Map;

/** 极简实现：只做 query 参数取值，站点用它从播放地址里抽参数。 */
public class UrlQuerySanitizer {
    private final Map<String, String> params = new HashMap<>();
    private boolean allowUnregistered = true;
    private ValueSanitizer sanitizer;

    public String getValue(String parameter) {
        String value = params.get(parameter);
        return sanitizer == null ? value : sanitizer.sanitize(value);
    }

    public void parseUrl(String url) {
        params.clear();
        if (url == null) return;
        int query = url.indexOf('?');
        if (query < 0 || query + 1 >= url.length()) return;
        String[] pairs = url.substring(query + 1).split("&");
        for (String pair : pairs) {
            int eq = pair.indexOf('=');
            if (eq <= 0) continue;
            params.put(pair.substring(0, eq), pair.substring(eq + 1));
        }
    }

    public void setAllowUnregisteredParamaters(boolean allow) {
        this.allowUnregistered = allow;
    }

    public boolean getAllowUnregisteredParamaters() {
        return allowUnregistered;
    }

    public void setUnregisteredParameterValueSanitizer(ValueSanitizer sanitizer) {
        this.sanitizer = sanitizer;
    }

    public interface ValueSanitizer {
        String sanitize(String value);
    }
}