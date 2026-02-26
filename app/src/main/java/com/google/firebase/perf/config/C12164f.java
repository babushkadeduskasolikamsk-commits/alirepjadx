package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.f */
/* loaded from: classes.dex */
public final class C12164f extends AbstractC12179u {

    /* renamed from: a */
    public static C12164f f36620a;

    /* renamed from: e */
    public static synchronized C12164f m43739e() {
        try {
            if (f36620a == null) {
                f36620a = new C12164f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36620a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.NetworkEventCountBackground";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_rl_network_event_count_bg";
    }

    /* renamed from: d */
    public Long m43740d() {
        return 70L;
    }
}
