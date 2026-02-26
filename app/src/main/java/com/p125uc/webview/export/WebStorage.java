package com.p125uc.webview.export;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWebStorage;
import java.util.HashMap;
import java.util.Map;

@Api
/* loaded from: classes5.dex */
public class WebStorage {

    /* renamed from: a */
    private static HashMap<Integer, WebStorage> f38819a;

    /* renamed from: b */
    private IWebStorage f38820b;

    private WebStorage(IWebStorage iWebStorage) {
        this.f38820b = iWebStorage;
    }

    /* renamed from: a */
    private static synchronized WebStorage m46853a(int i11) throws RuntimeException {
        WebStorage webStorage;
        try {
            if (f38819a == null) {
                f38819a = new HashMap<>();
            }
            webStorage = f38819a.get(Integer.valueOf(i11));
            if (webStorage == null) {
                webStorage = new WebStorage(SDKFactory.m46919a(i11));
                f38819a.put(Integer.valueOf(i11), webStorage);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return webStorage;
    }

    public static WebStorage getInstance() {
        return m46853a(SDKFactory.m46940e());
    }

    public void deleteAllData() {
        this.f38820b.deleteAllData();
    }

    public void deleteOrigin(String str) {
        this.f38820b.deleteOrigin(str);
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        this.f38820b.getOrigins(valueCallback);
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.f38820b.getQuotaForOrigin(str, valueCallback);
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.f38820b.getUsageForOrigin(str, valueCallback);
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j11) {
        this.f38820b.setQuotaForOrigin(str, j11);
    }

    public String toString() {
        return "WebStorage@" + hashCode() + "[" + this.f38820b + "]";
    }

    public static WebStorage getInstance(WebView webView) {
        return m46853a(webView.getCurrentViewCoreType());
    }

    @Api
    public static class Origin {

        /* renamed from: a */
        private String f38821a;

        /* renamed from: b */
        private long f38822b;

        /* renamed from: c */
        private long f38823c;

        public Origin(String str, long j11, long j12) {
            this.f38821a = str;
            this.f38822b = j11;
            this.f38823c = j12;
        }

        public String getOrigin() {
            return this.f38821a;
        }

        public long getQuota() {
            return this.f38822b;
        }

        public long getUsage() {
            return this.f38823c;
        }

        public Origin(String str, long j11) {
            this.f38823c = 0L;
            this.f38821a = str;
            this.f38822b = j11;
        }

        public Origin(String str) {
            this.f38822b = 0L;
            this.f38823c = 0L;
            this.f38821a = str;
        }
    }
}
