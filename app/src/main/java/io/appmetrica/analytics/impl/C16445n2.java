package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.n2 */
/* loaded from: classes6.dex */
public final class C16445n2 implements InterfaceC16449n6 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16449n6
    @NotNull
    /* renamed from: a */
    public final InterfaceC16728ya mo53689a(@NotNull Context context, @NotNull AppMetricaConfig appMetricaConfig, @NotNull InterfaceC15792Ma interfaceC15792Ma) {
        return new C16210dh(new C15889Qb(interfaceC15792Ma, appMetricaConfig), C16420m2.f48125a, appMetricaConfig.crashTransformer, new C15644G9(context));
    }
}
