package com.p125uc.webview.export.internal.android;

import android.net.Uri;
import android.webkit.ValueCallback;

/* renamed from: com.uc.webview.export.internal.android.k */
/* loaded from: classes5.dex */
final class C13127k implements ValueCallback<Uri[]> {

    /* renamed from: a */
    final /* synthetic */ ValueCallback f39031a;

    /* renamed from: b */
    final /* synthetic */ C13125i f39032b;

    public C13127k(C13125i c13125i, ValueCallback valueCallback) {
        this.f39032b = c13125i;
        this.f39031a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final /* bridge */ /* synthetic */ void onReceiveValue(Uri[] uriArr) {
        Uri[] uriArr2 = uriArr;
        this.f39031a.onReceiveValue(uriArr2 == null ? null : uriArr2[0]);
    }
}
