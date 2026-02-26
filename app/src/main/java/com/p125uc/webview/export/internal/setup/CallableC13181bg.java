package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13176bb;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bg */
/* loaded from: classes5.dex */
final class CallableC13181bg implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ Context f39270a;

    /* renamed from: b */
    final /* synthetic */ Integer f39271b;

    /* renamed from: c */
    final /* synthetic */ C13176bb.a f39272c;

    public CallableC13181bg(C13176bb.a aVar, Context context, Integer num) {
        this.f39272c = aVar;
        this.f39270a = context;
        this.f39271b = num;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C13208g.m47101b(this.f39272c.f39295e, this.f39270a, C13194bt.class.getClassLoader(), this.f39271b.intValue());
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
