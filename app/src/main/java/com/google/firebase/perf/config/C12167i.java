package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.i */
/* loaded from: classes.dex */
public final class C12167i extends AbstractC12179u {

    /* renamed from: a */
    public static C12167i f36623a;

    /* renamed from: e */
    public static synchronized C12167i m43746e() {
        try {
            if (f36623a == null) {
                f36623a = new C12167i();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36623a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.TimeLimitSec";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_rl_time_limit_sec";
    }

    /* renamed from: d */
    public Long m43747d() {
        return 600L;
    }
}
