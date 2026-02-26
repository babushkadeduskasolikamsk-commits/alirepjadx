package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.n */
/* loaded from: classes.dex */
public final class C12172n extends AbstractC12179u {

    /* renamed from: a */
    public static C12172n f36628a;

    /* renamed from: e */
    public static synchronized C12172n m43757e() {
        try {
            if (f36628a == null) {
                f36628a = new C12172n();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36628a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SessionsMaxDurationMinutes";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "sessions_max_length_minutes";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_session_max_duration_min";
    }

    /* renamed from: d */
    public Long m43758d() {
        return 240L;
    }
}
