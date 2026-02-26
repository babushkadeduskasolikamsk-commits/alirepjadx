package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.b */
/* loaded from: classes.dex */
public final class C12160b extends AbstractC12179u {

    /* renamed from: a */
    public static C12160b f36616a;

    /* renamed from: e */
    public static synchronized C12160b m43731e() {
        try {
            if (f36616a == null) {
                f36616a = new C12160b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36616a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "firebase_performance_collection_deactivated";
    }

    /* renamed from: d */
    public Boolean m43733d() {
        return Boolean.FALSE;
    }
}
