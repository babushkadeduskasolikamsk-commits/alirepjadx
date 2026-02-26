package com.p125uc.webview.export.internal.setup;

import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13182bh;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bp */
/* loaded from: classes5.dex */
final class CallableC13190bp implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ C13182bh.a f39284a;

    public CallableC13190bp(C13182bh.a aVar) {
        this.f39284a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C13182bh.a aVar = this.f39284a;
        C13194bt c13194bt = aVar.f39295e;
        C13208g.m47101b(c13194bt, C13153af.f39139a, c13194bt.mSdkShellClassLoader, aVar.f39273a);
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
