package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.p */
/* loaded from: classes5.dex */
public final class C12174p extends AbstractC12179u {

    /* renamed from: a */
    public static C12174p f36630a;

    /* renamed from: f */
    public static synchronized C12174p m43761f() {
        try {
            if (f36630a == null) {
                f36630a = new C12174p();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36630a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "sessions_memory_capture_frequency_fg_ms";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_session_gauge_memory_capture_frequency_fg_ms";
    }

    /* renamed from: d */
    public Long m43762d() {
        return 100L;
    }

    /* renamed from: e */
    public Long m43763e() {
        return Long.valueOf(m43762d().longValue() * 3);
    }
}
