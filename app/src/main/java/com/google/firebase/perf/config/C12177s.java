package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.s */
/* loaded from: classes.dex */
public final class C12177s extends AbstractC12179u {

    /* renamed from: a */
    public static C12177s f36633a;

    /* renamed from: e */
    public static synchronized C12177s m43769e() {
        try {
            if (f36633a == null) {
                f36633a = new C12177s();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36633a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.TraceEventCountForeground";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_rl_trace_event_count_fg";
    }

    /* renamed from: d */
    public Long m43770d() {
        return 300L;
    }
}
