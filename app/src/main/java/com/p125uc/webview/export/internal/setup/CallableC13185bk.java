package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13182bh;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bk */
/* loaded from: classes5.dex */
final class CallableC13185bk implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ C13182bh.a f39279a;

    public CallableC13185bk(C13182bh.a aVar) {
        this.f39279a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        Context context = C13153af.f39139a;
        C13182bh.a aVar = this.f39279a;
        boolean zM47100a = C13208g.m47100a(context, aVar.f39295e, aVar.f39296f.mOptions);
        C13182bh.a aVar2 = this.f39279a;
        C13208g.m47097a(aVar2.f39295e, aVar2.f39296f.mOptions, zM47100a, aVar2.f39274b, false);
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
