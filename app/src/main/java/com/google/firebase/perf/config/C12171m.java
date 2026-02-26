package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.m */
/* loaded from: classes5.dex */
public final class C12171m extends AbstractC12179u {

    /* renamed from: a */
    public static C12171m f36627a;

    /* renamed from: f */
    public static synchronized C12171m m43754f() {
        try {
            if (f36627a == null) {
                f36627a = new C12171m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36627a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "sessions_cpu_capture_frequency_fg_ms";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_session_gauge_cpu_capture_frequency_fg_ms";
    }

    /* renamed from: d */
    public Long m43755d() {
        return 100L;
    }

    /* renamed from: e */
    public Long m43756e() {
        return Long.valueOf(m43755d().longValue() * 3);
    }
}
