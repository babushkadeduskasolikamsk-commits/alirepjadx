package com.p125uc.webview.export.internal.android;

import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import com.p125uc.webview.export.WebStorage;
import com.p125uc.webview.export.internal.interfaces.IWebStorage;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.uc.webview.export.internal.android.q */
/* loaded from: classes5.dex */
public final class C13133q implements IWebStorage {

    /* renamed from: a */
    private WebStorage f39039a = WebStorage.getInstance();

    /* renamed from: com.uc.webview.export.internal.android.q$a */
    public class a implements ValueCallback<Map> {

        /* renamed from: b */
        private ValueCallback<Map> f39041b;

        public a(ValueCallback<Map> valueCallback) {
            this.f39041b = valueCallback;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Map map) {
            Map map2 = map;
            ValueCallback<Map> valueCallback = this.f39041b;
            if (valueCallback != null) {
                HashMap map3 = new HashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    WebStorage.Origin origin = (WebStorage.Origin) entry.getValue();
                    map3.put(entry.getKey(), new WebStorage.Origin(origin.getOrigin(), origin.getQuota(), origin.getUsage()));
                }
                valueCallback.onReceiveValue(map3);
            }
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebStorage
    public final void deleteAllData() {
        this.f39039a.deleteAllData();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebStorage
    public final void deleteOrigin(String str) {
        this.f39039a.deleteOrigin(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebStorage
    public final void getOrigins(ValueCallback<Map> valueCallback) {
        this.f39039a.getOrigins(new a(valueCallback));
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebStorage
    public final void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.f39039a.getQuotaForOrigin(str, valueCallback);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebStorage
    public final void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.f39039a.getUsageForOrigin(str, valueCallback);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebStorage
    @Deprecated
    public final void setQuotaForOrigin(String str, long j11) {
        this.f39039a.setQuotaForOrigin(str, j11);
    }
}
