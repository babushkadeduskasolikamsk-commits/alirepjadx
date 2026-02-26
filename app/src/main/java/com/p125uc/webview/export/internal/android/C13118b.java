package com.p125uc.webview.export.internal.android;

import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions;
import java.util.Set;

/* renamed from: com.uc.webview.export.internal.android.b */
/* loaded from: classes5.dex */
public final class C13118b implements IGeolocationPermissions {

    /* renamed from: a */
    private GeolocationPermissions f39021a = GeolocationPermissions.getInstance();

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public final void allow(String str) {
        this.f39021a.allow(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public final void clear(String str) {
        this.f39021a.clear(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public final void clearAll() {
        this.f39021a.clearAll();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public final void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        this.f39021a.getAllowed(str, valueCallback);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IGeolocationPermissions
    public final void getOrigins(ValueCallback<Set<String>> valueCallback) {
        this.f39021a.getOrigins(valueCallback);
    }
}
