package org.chromium.net;

import android.content.Context;

/**
 * Desktop stub of Chromium Cronet。桌面不带 Chromium 网络栈，
 * 这里只负责让 {@code CronetEngine.Builder(...).build()} 成功，
 * 真正的请求由 {@code com.google.net.cronet.okhttptransport.CronetInterceptor}
 * 的 no-op 实现退回 okhttp 原生链路，所以站点仍能正常联网。
 */
public class CronetEngine {
    public String getVersionString() {
        return "KOTV-desktop/noop";
    }

    public void shutdown() {
    }

    public static class Builder {
        public Builder(Context context) {
        }

        public Builder setUserAgent(String userAgent) {
            return this;
        }

        public Builder enableQuic(boolean enable) {
            return this;
        }

        public Builder enableHttp2(boolean enable) {
            return this;
        }

        public Builder enableBrotli(boolean enable) {
            return this;
        }

        public Builder enableHttpCache(int mode, long maxCacheSize) {
            return this;
        }

        public Builder setStoragePath(String path) {
            return this;
        }

        public Builder setThreadPriority(int priority) {
            return this;
        }

        public Builder setLibraryLoader(Object loader) {
            return this;
        }

        public CronetEngine build() {
            return new CronetEngine();
        }
    }
}