package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.k */
/* loaded from: classes.dex */
public final class C12169k extends AbstractC12179u {

    /* renamed from: a */
    public static C12169k f36625a;

    /* renamed from: e */
    public static synchronized C12169k m43750e() {
        try {
            if (f36625a == null) {
                f36625a = new C12169k();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36625a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_enabled";
    }

    /* renamed from: d */
    public Boolean m43751d() {
        return Boolean.TRUE;
    }
}
