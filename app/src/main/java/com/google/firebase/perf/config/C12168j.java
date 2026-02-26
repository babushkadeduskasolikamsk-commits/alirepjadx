package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.j */
/* loaded from: classes.dex */
public final class C12168j extends AbstractC12179u {

    /* renamed from: a */
    public static C12168j f36624a;

    /* renamed from: e */
    public static synchronized C12168j m43748e() {
        try {
            if (f36624a == null) {
                f36624a = new C12168j();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36624a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.SdkDisabledVersions";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_disabled_android_versions";
    }

    /* renamed from: d */
    public String m43749d() {
        return "";
    }
}
