package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.business.C13082a;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.business.setup.t */
/* loaded from: classes5.dex */
final class C13102t implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ C13098p f38952a;

    public C13102t(C13098p c13098p) {
        this.f38952a = c13098p;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        Log.m47241d(C13098p.f38942a, "exception " + abstractC13213l2);
        this.f38952a.f38944b.m46862a(C13082a.c.f38893h);
        C13098p.m46906a(this.f38952a, abstractC13213l2);
    }
}
