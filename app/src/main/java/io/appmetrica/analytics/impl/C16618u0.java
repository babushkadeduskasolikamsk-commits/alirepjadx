package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.u0 */
/* loaded from: classes6.dex */
public final class C16618u0 {
    /* renamed from: a */
    public static ResultReceiverC15541C6 m55458a(Handler handler, C16593t0 c16593t0) {
        return new ResultReceiverC15541C6(handler, c16593t0);
    }

    /* renamed from: a */
    public static C16035We m55462a(Context context, ResultReceiverC15541C6 resultReceiverC15541C6) {
        return new C16035We(context, resultReceiverC15541C6);
    }

    /* renamed from: a */
    public static C15990Uh m55461a(C16035We c16035We, Context context, ICommonExecutor iCommonExecutor) {
        C16318i0 c16318i0 = new C16318i0(context, iCommonExecutor, C16647v4.m55487h().m55492d());
        return new C15990Uh(c16318i0, new C15923Rm(new C16154bb()), new C16025W4(c16035We), new C16587sj(context, c16318i0));
    }

    /* renamed from: a */
    public static C16065Xk m55463a(Context context, C15990Uh c15990Uh, C16557re c16557re, Handler handler) {
        return new C16065Xk(c15990Uh, new C16264fl(context, c16557re), handler);
    }

    /* renamed from: a */
    public static C15700If m55459a(C15990Uh c15990Uh, C16557re c16557re, Handler handler) {
        return new C15700If(c15990Uh, c16557re, handler, c16557re.m55352r());
    }

    /* renamed from: a */
    public static C15702Ih m55460a(Context context, C16035We c16035We, C15990Uh c15990Uh, Handler handler, C16065Xk c16065Xk) {
        return new C15702Ih(context, c16035We, c15990Uh, handler, c16065Xk);
    }
}
