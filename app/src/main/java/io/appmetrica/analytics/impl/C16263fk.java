package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.fk */
/* loaded from: classes6.dex */
public final class C16263fk implements InterfaceC16467o {

    /* renamed from: a */
    public final /* synthetic */ C16288gk f47683a;

    public C16263fk(C16288gk c16288gk) {
        this.f47683a = c16288gk;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16467o
    /* renamed from: a */
    public final void mo53879a(Activity activity, EnumC16442n enumC16442n) {
        C16573s5 c16573s5 = this.f47683a.f47776b;
        c16573s5.f48523b.execute(new RunnableC16548r5(c16573s5, new C16238ek(this, activity)));
    }
}
