package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.e */
/* loaded from: classes.dex */
public final class C12163e extends AbstractC12179u {

    /* renamed from: a */
    public static C12163e f36619a;

    /* renamed from: e */
    public static synchronized C12163e m43737e() {
        try {
            if (f36619a == null) {
                f36619a = new C12163e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36619a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.FragmentSamplingRate";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "fragment_sampling_percentage";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_vc_fragment_sampling_rate";
    }

    /* renamed from: d */
    public Double m43738d() {
        return Double.valueOf(0.0d);
    }
}
