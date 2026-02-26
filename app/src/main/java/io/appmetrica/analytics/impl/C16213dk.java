package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.dk */
/* loaded from: classes6.dex */
public final class C16213dk implements InterfaceC16467o {

    /* renamed from: a */
    public final /* synthetic */ C16288gk f47547a;

    public C16213dk(C16288gk c16288gk) {
        this.f47547a = c16288gk;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16467o
    /* renamed from: a */
    public final void mo53879a(Activity activity, EnumC16442n enumC16442n) {
        C16573s5 c16573s5 = this.f47547a.f47776b;
        c16573s5.f48523b.execute(new RunnableC16548r5(c16573s5, new C16188ck(this, activity)));
    }
}
