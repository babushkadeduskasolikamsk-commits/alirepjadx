package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Lc */
/* loaded from: classes6.dex */
public final class C15770Lc implements ModuleServiceLifecycleController {

    /* renamed from: a */
    public final C15902R1 f46450a;

    public C15770Lc(@NotNull C15902R1 c15902r1) {
        this.f46450a = c15902r1;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController
    public final void registerObserver(@NotNull ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        C15902R1 c15902r1 = this.f46450a;
        c15902r1.f46757b.put(new C15722Jc(moduleServiceLifecycleObserver), new C15783M1(c15902r1));
        C15902R1 c15902r12 = this.f46450a;
        c15902r12.f46758c.put(new C15746Kc(moduleServiceLifecycleObserver), new C15831O1(c15902r12));
    }
}
