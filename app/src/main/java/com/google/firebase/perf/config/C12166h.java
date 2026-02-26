package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.h */
/* loaded from: classes.dex */
public final class C12166h extends AbstractC12179u {

    /* renamed from: a */
    public static C12166h f36622a;

    /* renamed from: f */
    public static synchronized C12166h m43743f() {
        try {
            if (f36622a == null) {
                f36622a = new C12166h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36622a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_vc_network_request_sampling_rate";
    }

    /* renamed from: d */
    public Double m43744d() {
        return Double.valueOf(1.0d);
    }

    /* renamed from: e */
    public Double m43745e() {
        return Double.valueOf(m43744d().doubleValue() / 1000.0d);
    }
}
