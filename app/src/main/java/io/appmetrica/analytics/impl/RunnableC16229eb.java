package io.appmetrica.analytics.impl;

import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.eb */
/* loaded from: classes6.dex */
public final class RunnableC16229eb implements Runnable {

    /* renamed from: a */
    public final WeakReference f47603a;

    /* renamed from: b */
    public final WeakReference f47604b;

    public RunnableC16229eb(Handler handler, AbstractC16095Z2 abstractC16095Z2) {
        this.f47603a = new WeakReference(handler);
        this.f47604b = new WeakReference(abstractC16095Z2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = (Handler) this.f47603a.get();
        AbstractC16095Z2 abstractC16095Z2 = (AbstractC16095Z2) this.f47604b.get();
        if (handler == null || abstractC16095Z2 == null) {
            return;
        }
        boolean zMo54370f = abstractC16095Z2.f47166b.mo54370f();
        if (!zMo54370f) {
            C16408lf c16408lf = abstractC16095Z2.f47167c;
            Set set = AbstractC16577s9.f48544a;
            EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
            C16347j4 c16347j4 = new C16347j4("", "", 3, 0, c16408lf);
            C15990Uh c15990Uh = abstractC16095Z2.f47172h;
            C16285gh c16285gh = abstractC16095Z2.f47166b;
            c15990Uh.getClass();
            c15990Uh.m54322a(C15990Uh.m54321a(c16347j4, c16285gh), c16285gh, 1, null);
        }
        if (zMo54370f) {
            return;
        }
        C16204db.m54707a(handler, abstractC16095Z2, this);
    }
}
