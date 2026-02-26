package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.t */
/* loaded from: classes.dex */
public final class C12178t extends AbstractC12179u {

    /* renamed from: a */
    public static C12178t f36634a;

    /* renamed from: f */
    public static synchronized C12178t m43771f() {
        try {
            if (f36634a == null) {
                f36634a = new C12178t();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36634a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_vc_trace_sampling_rate";
    }

    /* renamed from: d */
    public Double m43772d() {
        return Double.valueOf(1.0d);
    }

    /* renamed from: e */
    public Double m43773e() {
        return Double.valueOf(m43772d().doubleValue() / 1000.0d);
    }
}
