package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* renamed from: io.appmetrica.analytics.impl.Ub */
/* loaded from: classes6.dex */
public final class C15984Ub implements InterfaceC16192d {

    /* renamed from: a */
    public final /* synthetic */ ICommonExecutor f46925a;

    /* renamed from: b */
    public final /* synthetic */ C16529qb f46926b;

    /* renamed from: c */
    public final /* synthetic */ C16019Vm f46927c;

    /* renamed from: d */
    public final /* synthetic */ C16019Vm f46928d;

    /* renamed from: e */
    public final /* synthetic */ C16056Xb f46929e;

    public C15984Ub(C16056Xb c16056Xb, ICommonExecutor iCommonExecutor, C16529qb c16529qb, C16019Vm c16019Vm, C16019Vm c16019Vm2) {
        this.f46929e = c16056Xb;
        this.f46925a = iCommonExecutor;
        this.f46926b = c16529qb;
        this.f46927c = c16019Vm;
        this.f46928d = c16019Vm2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16192d
    public final void onAppNotResponding() {
        StackTraceElement[] stackTrace;
        C15557Cm c15557Cm = this.f46929e.f47088s;
        Thread threadM55621a = ((C16765zm) c15557Cm.f45974a).m55621a();
        try {
            stackTrace = threadM55621a.getStackTrace();
        } catch (SecurityException unused) {
            stackTrace = null;
        }
        this.f46925a.execute(new RunnableC15960Tb(this, new C16020W((C16715xm) c15557Cm.f45975b.apply(threadM55621a, stackTrace), c15557Cm.m53722a(threadM55621a, null), ((C15936Sb) c15557Cm.f45976c).m54231c())));
    }
}
