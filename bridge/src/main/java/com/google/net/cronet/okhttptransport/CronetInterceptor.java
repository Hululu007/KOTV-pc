package com.google.net.cronet.okhttptransport;

import org.chromium.net.CronetEngine;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Response;

/**
 * Desktop stub：不接管请求，直接 {@code chain.proceed}，
 * 等价于让站点源码里的 {@code Cronet.string(...)} 走普通 okhttp。
 * TvJar 里 addInterceptor 外面有 try/catch，但 NoClassDefFoundError 是 Error 抓不住，
 * 所以必须真的把这两个类提供出来。
 */
public final class CronetInterceptor implements Interceptor {

    private CronetInterceptor() {
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        return chain.proceed(chain.request());
    }

    public static Builder newBuilder(CronetEngine engine) {
        return new Builder();
    }

    public static final class Builder {
        public Builder followRedirects(boolean follow) {
            return this;
        }

        public Builder cacheOptions(Object options) {
            return this;
        }

        public CronetInterceptor build() {
            return new CronetInterceptor();
        }
    }
}