package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ICrashTransformer;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Bi */
/* loaded from: classes6.dex */
public final class C15528Bi implements InterfaceC16449n6 {
    @Override // io.appmetrica.analytics.impl.InterfaceC16449n6
    @NotNull
    /* renamed from: a */
    public final InterfaceC16728ya mo53689a(@NotNull Context context, @NotNull AppMetricaConfig appMetricaConfig, @NotNull InterfaceC15792Ma interfaceC15792Ma) {
        return new C16210dh(new C16019Vm(interfaceC15792Ma, "20799a27-fa80-4b36-b2db-0f8141f24180"), C15503Ai.f45884a, (ICrashTransformer) null, new C15644G9(context));
    }
}
