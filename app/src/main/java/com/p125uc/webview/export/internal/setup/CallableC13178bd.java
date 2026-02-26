package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13176bb;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bd */
/* loaded from: classes5.dex */
final class CallableC13178bd implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f39262a;

    /* renamed from: b */
    final /* synthetic */ C13176bb.a f39263b;

    public CallableC13178bd(C13176bb.a aVar, Context context) {
        this.f39263b = aVar;
        this.f39262a = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C13208g.m47096a(this.f39263b.f39295e, this.f39262a, C13194bt.class.getClassLoader(), C13176bb.this.mOptions);
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
