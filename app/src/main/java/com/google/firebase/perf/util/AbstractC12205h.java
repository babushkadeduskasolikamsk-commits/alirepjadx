package com.google.firebase.perf.util;

import com.google.firebase.perf.metrics.Trace;
import w40.C22673a;
import x40.AbstractC22912f;

/* renamed from: com.google.firebase.perf.util.h */
/* loaded from: classes.dex */
public abstract class AbstractC12205h {

    /* renamed from: a */
    public static final C22673a f36713a = C22673a.m72213e();

    /* renamed from: a */
    public static Trace m43884a(Trace trace, AbstractC22912f.a aVar) {
        if (aVar.m72570d() > 0) {
            trace.putMetric(Constants$CounterNames.FRAMES_TOTAL.toString(), aVar.m72570d());
        }
        if (aVar.m72569c() > 0) {
            trace.putMetric(Constants$CounterNames.FRAMES_SLOW.toString(), aVar.m72569c());
        }
        if (aVar.m72568b() > 0) {
            trace.putMetric(Constants$CounterNames.FRAMES_FROZEN.toString(), aVar.m72568b());
        }
        f36713a.m72214a("Screen trace: " + trace.getName() + " _fr_tot:" + aVar.m72570d() + " _fr_slo:" + aVar.m72569c() + " _fr_fzn:" + aVar.m72568b());
        return trace;
    }
}
