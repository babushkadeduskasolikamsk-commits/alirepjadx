package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.Pc */
/* loaded from: classes6.dex */
public final class C15866Pc extends SafeRunnable {

    /* renamed from: a */
    public final /* synthetic */ C15913Rc f46662a;

    /* renamed from: b */
    public final /* synthetic */ ModuleEvent f46663b;

    public C15866Pc(C15913Rc c15913Rc, ModuleEvent moduleEvent) {
        this.f46662a = c15913Rc;
        this.f46663b = moduleEvent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f46662a.f46781b.getClass();
        C16543r0 c16543r0 = C16543r0.f48449f;
        Intrinsics.checkNotNull(c16543r0);
        C16080Yb c16080YbMo55421h = c16543r0.m55300i().mo55421h();
        Intrinsics.checkNotNull(c16080YbMo55421h);
        c16080YbMo55421h.f47137a.reportEvent(this.f46663b);
    }
}
