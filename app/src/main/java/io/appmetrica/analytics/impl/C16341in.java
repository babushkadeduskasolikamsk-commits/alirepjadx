package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceConfiguration;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.in */
/* loaded from: classes6.dex */
public final class C16341in implements InterfaceC16664vl {

    /* renamed from: a */
    public final UtilityServiceProvider f47933a;

    public C16341in(@NotNull UtilityServiceProvider utilityServiceProvider) {
        this.f47933a = utilityServiceProvider;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final void mo53935a(@NotNull C16539ql c16539ql) {
        this.f47933a.updateConfiguration(new UtilityServiceConfiguration(c16539ql.f48437v, c16539ql.f48436u));
    }
}
