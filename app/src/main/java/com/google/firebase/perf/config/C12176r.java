package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.r */
/* loaded from: classes.dex */
public final class C12176r extends AbstractC12179u {

    /* renamed from: a */
    public static C12176r f36632a;

    /* renamed from: e */
    public static synchronized C12176r m43767e() {
        try {
            if (f36632a == null) {
                f36632a = new C12176r();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36632a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.TraceEventCountBackground";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_rl_trace_event_count_bg";
    }

    /* renamed from: d */
    public Long m43768d() {
        return 30L;
    }
}
