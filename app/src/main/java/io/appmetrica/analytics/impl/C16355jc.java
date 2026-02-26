package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* renamed from: io.appmetrica.analytics.impl.jc */
/* loaded from: classes6.dex */
public final class C16355jc extends AbstractC16095Z2 {
    public C16355jc(Context context, C16035We c16035We, ReporterConfig reporterConfig, C15990Uh c15990Uh, C15644G9 c15644g9) {
        this(context, c15990Uh, new C16285gh(c16035We, new CounterConfiguration(reporterConfig), reporterConfig.userProfileID), c15644g9, C16647v4.m55487h().m55497j(), new C15900Qm(), new C16209dg(), new C16674w6(), new C16143b0(), new C16232ee(c15644g9));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16095Z2
    /* renamed from: i */
    public final String mo54446i() {
        return "[ManualReporter]";
    }

    public C16355jc(Context context, C15990Uh c15990Uh, C16285gh c16285gh, C15644G9 c15644g9, C15936Sb c15936Sb, C15900Qm c15900Qm, C16209dg c16209dg, C16674w6 c16674w6, C16143b0 c16143b0, C16232ee c16232ee) {
        super(context, c15990Uh, c16285gh, c15644g9, c15936Sb, c15900Qm, c16209dg, c16674w6, c16143b0, c16232ee);
        C16647v4.m55487h().getClass();
    }
}
