package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.vg */
/* loaded from: classes6.dex */
public final class C16659vg {

    /* renamed from: a */
    public final Context f48782a;

    /* renamed from: b */
    public final ICommonExecutor f48783b;

    /* renamed from: c */
    public final C16622u4 f48784c;

    /* renamed from: d */
    public final C15982U9 f48785d;

    public C16659vg(Context context, C16622u4 c16622u4, IHandlerExecutor iHandlerExecutor, C15982U9 c15982u9) {
        this.f48782a = context;
        this.f48783b = iHandlerExecutor;
        this.f48784c = c16622u4;
        this.f48785d = c15982u9;
    }

    /* renamed from: a */
    public final void m55526a(C16668w0 c16668w0, Consumer consumer, Function function) {
        ICommonExecutor iCommonExecutor = this.f48783b;
        C15982U9 c15982u9 = this.f48785d;
        String str = c16668w0.f48801d;
        c15982u9.getClass();
        iCommonExecutor.execute(new RunnableC16533qf(new File(str), new C16306hd(new C16331id(c16668w0.f48798a, c16668w0.f48799b), new C16281gd()), consumer, new C16634ug(this, c16668w0.f48803f, function)));
    }
}
