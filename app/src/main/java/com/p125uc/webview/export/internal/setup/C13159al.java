package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.al */
/* loaded from: classes5.dex */
final class C13159al implements ValueCallback {

    /* renamed from: a */
    final /* synthetic */ C13157aj f39180a;

    public C13159al(C13157aj c13157aj) {
        this.f39180a = c13157aj;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Object obj) {
        Log.m47241d(C13157aj.f39170d, ".dieCallback MCE(" + this.f39180a.f39176g.exists() + "," + this.f39180a.f39175f.exists() + "," + this.f39180a.f39177h.exists() + ")");
        this.f39180a.m47039a();
        this.f39180a.f39174e.clear();
    }
}
