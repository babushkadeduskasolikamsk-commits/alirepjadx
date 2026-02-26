package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* renamed from: io.appmetrica.analytics.impl.p6 */
/* loaded from: classes6.dex */
public final class C16499p6 extends AbstractC16095Z2 {

    /* renamed from: o */
    public final C16524q6 f48338o;

    /* renamed from: p */
    public final C15923Rm f48339p;

    public C16499p6(Context context, C16035We c16035We, AppMetricaConfig appMetricaConfig, C15990Uh c15990Uh, C15644G9 c15644g9) {
        this(context, c15990Uh, new C16285gh(c16035We, new CounterConfiguration(appMetricaConfig, EnumC15906R5.f46769h), appMetricaConfig.userProfileID), c15644g9, new C16524q6(context), new C15923Rm(), C16647v4.m55487h().m55497j(), new C15900Qm(), new C16209dg(), new C16674w6(), new C16143b0(), new C16232ee(c15644g9));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16095Z2, io.appmetrica.analytics.impl.InterfaceC15744Ka, io.appmetrica.analytics.impl.InterfaceC15816Na
    /* renamed from: a */
    public final void mo53806a(@NonNull C15876Pm c15876Pm) {
        this.f48338o.m55249a(this.f48339p.m54205a(c15876Pm, this.f47166b));
        m54500b(c15876Pm);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16095Z2
    /* renamed from: i */
    public final String mo54446i() {
        return "[CrashReporter]";
    }

    /* renamed from: a */
    public final void m55221a(@NonNull AppMetricaConfig appMetricaConfig) {
        m54501b(appMetricaConfig.errorEnvironment);
    }

    public C16499p6(Context context, C15990Uh c15990Uh, C16285gh c16285gh, C15644G9 c15644g9, C16524q6 c16524q6, C15923Rm c15923Rm, C15936Sb c15936Sb, C15900Qm c15900Qm, C16209dg c16209dg, C16674w6 c16674w6, C16143b0 c16143b0, C16232ee c16232ee) {
        super(context, c15990Uh, c16285gh, c15644g9, c15936Sb, c15900Qm, c16209dg, c16674w6, c16143b0, c16232ee);
        this.f48338o = c16524q6;
        this.f48339p = c15923Rm;
        C16647v4.m55487h().getClass();
    }
}
