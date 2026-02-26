package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.c */
/* loaded from: classes.dex */
public final class C12161c extends AbstractC12179u {

    /* renamed from: a */
    public static C12161c f36617a;

    /* renamed from: d */
    public static synchronized C12161c m43734d() {
        try {
            if (f36617a == null) {
                f36617a = new C12161c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36617a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "isEnabled";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "firebase_performance_collection_enabled";
    }
}
