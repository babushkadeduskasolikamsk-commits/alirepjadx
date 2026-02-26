package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13176bb;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bf */
/* loaded from: classes5.dex */
final class CallableC13180bf implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f39267a;

    /* renamed from: b */
    final /* synthetic */ Integer f39268b;

    /* renamed from: c */
    final /* synthetic */ C13176bb.a f39269c;

    public CallableC13180bf(C13176bb.a aVar, Context context, Integer num) {
        this.f39269c = aVar;
        this.f39267a = context;
        this.f39268b = num;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C13208g.m47095a(this.f39269c.f39295e, this.f39267a, C13194bt.class.getClassLoader(), this.f39268b.intValue());
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
