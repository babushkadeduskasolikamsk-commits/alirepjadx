package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.u */
/* loaded from: classes.dex */
public final class RunnableC10681u implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC10514j8 f32185a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC10697v f32186b;

    public RunnableC10681u(AbstractC10697v abstractC10697v, InterfaceC10514j8 interfaceC10514j8) {
        this.f32185a = interfaceC10514j8;
        Objects.requireNonNull(abstractC10697v);
        this.f32186b = abstractC10697v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC10514j8 interfaceC10514j8 = this.f32185a;
        interfaceC10514j8.mo36889c();
        if (C10441f.m36931a()) {
            interfaceC10514j8.mo36888b().m36705t(this);
            return;
        }
        AbstractC10697v abstractC10697v = this.f32186b;
        boolean zM37595c = abstractC10697v.m37595c();
        abstractC10697v.m37597e(0L);
        if (zM37595c) {
            abstractC10697v.mo36848a();
        }
    }
}
