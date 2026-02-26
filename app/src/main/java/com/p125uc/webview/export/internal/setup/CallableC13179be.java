package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13176bb;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.be */
/* loaded from: classes5.dex */
final class CallableC13179be implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f39264a;

    /* renamed from: b */
    final /* synthetic */ boolean f39265b;

    /* renamed from: c */
    final /* synthetic */ C13176bb.a f39266c;

    public CallableC13179be(C13176bb.a aVar, Context context, boolean z11) {
        this.f39266c = aVar;
        this.f39264a = context;
        this.f39265b = z11;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        Context context = this.f39264a;
        C13176bb.a aVar = this.f39266c;
        boolean zM47100a = C13208g.m47100a(context, aVar.f39295e, aVar.f39296f.mOptions);
        C13176bb.a aVar2 = this.f39266c;
        C13208g.m47097a(aVar2.f39295e, aVar2.f39296f.mOptions, zM47100a, this.f39265b, true);
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
