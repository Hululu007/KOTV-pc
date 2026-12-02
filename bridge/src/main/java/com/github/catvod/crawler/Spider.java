package com.github.catvod.crawler;

import android.content.Context;

import com.github.catvod.net.OkHttp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Dns;
import okhttp3.OkHttpClient;

public abstract class Spider {

    /**
     * TvJar / CatVodSpider 基线里是 {@code public static JSONObject empty = new JSONObject()}。
     * 站点源码普遍直接引用 {@code Spider.empty}，字段缺失会 NoSuchFieldError。
     */
    public static org.json.JSONObject empty = new org.json.JSONObject();

    public String siteKey;

    public static Dns safeDns() {
        return OkHttp.dns();
    }

    /**
     * TvJar 基线是<b>实例方法</b>（{@code public OkHttpClient client()}）。
     * 这里必须保持实例语义：站点字节码里是 {@code invokevirtual}，
     * 若声明为 static 会抛 IncompatibleClassChangeError。
     */
    public OkHttpClient client() {
        return OkHttp.client();
    }

    public void init(Context context) throws Exception {
    }

    public void init(Context context, String extend) throws Exception {
        init(context);
    }

    public String homeContent(boolean filter) throws Exception {
        return "";
    }

    public String homeVideoContent() throws Exception {
        return "";
    }

    public String categoryContent(String tid, String pg, boolean filter, HashMap<String, String> extend) throws Exception {
        return "";
    }

    public String detailContent(List<String> ids) throws Exception {
        return "";
    }

    public String searchContent(String key, boolean quick) throws Exception {
        return "";
    }

    public String searchContent(String key, boolean quick, String pg) throws Exception {
        return "";
    }

    public String playerContent(String flag, String id, List<String> vipFlags) throws Exception {
        return "";
    }

    public String liveContent(String url) throws Exception {
        return "";
    }

    public boolean manualVideoCheck() throws Exception {
        return false;
    }

    public boolean isVideoFormat(String url) throws Exception {
        return false;
    }

    public Object[] proxy(Map<String, String> params) throws Exception {
        return null;
    }

    public String action(String action) throws Exception {
        return null;
    }

    public void destroy() {
    }
}
