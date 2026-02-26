package com.p125uc.webview.export;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions;
import java.util.HashMap;
import java.util.Set;

@Api
/* loaded from: classes5.dex */
public class GeolocationPermissions implements IGeolocationPermissions {

    /* renamed from: b */
    private static HashMap<Integer, GeolocationPermissions> f38791b;

    /* renamed from: a */
    private IGeolocationPermissions f38792a;

    @Api
    public interface Callback {
        void invoke(String str, boolean z11, boolean z12);
    }

    private GeolocationPermissions(IGeolocationPermissions iGeolocationPermissions) {
        this.f38792a = iGeolocationPermissions;
    }

    /* renamed from: a */
    private static synchronized GeolocationPermissions m46850a(int i11) throws RuntimeException {
        GeolocationPermissions geolocationPermissions;
        try {
            if (f38791b == null) {
                f38791b = new HashMap<>();
            }
            geolocationPermissions = f38791b.get(Integer.valueOf(i11));
            if (geolocationPermissions == null) {
                geolocationPermissions = new GeolocationPermissions(SDKFactory.m46937d(i11));
                f38791b.put(Integer.valueOf(i11), geolocationPermissions);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return geolocationPermissions;
    }

    public static GeolocationPermissions getInstance() throws RuntimeException {
        return m46850a(SDKFactory.m46940e());
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public void allow(String str) {
        this.f38792a.allow(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public void clear(String str) {
        this.f38792a.clear(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public void clearAll() {
        this.f38792a.clearAll();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        this.f38792a.getAllowed(str, valueCallback);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        this.f38792a.getOrigins(valueCallback);
    }

    public String toString() {
        return "GeolocationPermissions@" + hashCode() + "[" + this.f38792a + "]";
    }

    public static GeolocationPermissions getInstance(WebView webView) throws RuntimeException {
        return m46850a(webView.getCurrentViewCoreType());
    }
}
