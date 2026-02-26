package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.g */
/* loaded from: classes.dex */
public final class C12165g extends AbstractC12179u {

    /* renamed from: a */
    public static C12165g f36621a;

    /* renamed from: e */
    public static synchronized C12165g m43741e() {
        try {
            if (f36621a == null) {
                f36621a = new C12165g();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36621a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.NetworkEventCountForeground";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_rl_network_event_count_fg";
    }

    /* renamed from: d */
    public Long m43742d() {
        return 700L;
    }
}
