package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.ak */
/* loaded from: classes5.dex */
final class C13158ak implements ValueCallback {

    /* renamed from: a */
    final /* synthetic */ C13157aj f39179a;

    public C13158ak(C13157aj c13157aj) {
        this.f39179a = c13157aj;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Object obj) {
        Log.m47241d(C13157aj.f39170d, ".startCallback MCE(" + this.f39179a.f39176g.exists() + "," + this.f39179a.f39175f.exists() + "," + this.f39179a.f39177h.exists() + ")");
        C13157aj.m47035d(this.f39179a);
        C13157aj.m47036e(this.f39179a);
    }
}
