package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.l */
/* loaded from: classes5.dex */
public final class C12170l extends AbstractC12179u {

    /* renamed from: a */
    public static C12170l f36626a;

    /* renamed from: e */
    public static synchronized C12170l m43752e() {
        try {
            if (f36626a == null) {
                f36626a = new C12170l();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36626a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
    }

    /* renamed from: d */
    public Long m43753d() {
        return 0L;
    }
}
