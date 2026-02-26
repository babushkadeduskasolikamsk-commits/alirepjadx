package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.o */
/* loaded from: classes5.dex */
public final class C12173o extends AbstractC12179u {

    /* renamed from: a */
    public static C12173o f36629a;

    /* renamed from: e */
    public static synchronized C12173o m43759e() {
        try {
            if (f36629a == null) {
                f36629a = new C12173o();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36629a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "sessions_memory_capture_frequency_bg_ms";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_session_gauge_memory_capture_frequency_bg_ms";
    }

    /* renamed from: d */
    public Long m43760d() {
        return 0L;
    }
}
