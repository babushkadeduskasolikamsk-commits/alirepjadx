package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.q */
/* loaded from: classes.dex */
public final class C12175q extends AbstractC12179u {

    /* renamed from: a */
    public static C12175q f36631a;

    /* renamed from: f */
    public static synchronized C12175q m43764f() {
        try {
            if (f36631a == null) {
                f36631a = new C12175q();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36631a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SessionSamplingRate";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "sessions_sampling_percentage";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_vc_session_sampling_rate";
    }

    /* renamed from: d */
    public Double m43765d() {
        return Double.valueOf(0.01d);
    }

    /* renamed from: e */
    public Double m43766e() {
        return Double.valueOf(m43765d().doubleValue() / 1000.0d);
    }
}
