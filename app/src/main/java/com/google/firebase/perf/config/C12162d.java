package com.google.firebase.perf.config;

/* renamed from: com.google.firebase.perf.config.d */
/* loaded from: classes5.dex */
public final class C12162d extends AbstractC12179u {

    /* renamed from: a */
    public static C12162d f36618a;

    /* renamed from: e */
    public static synchronized C12162d m43735e() {
        try {
            if (f36618a == null) {
                f36618a = new C12162d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36618a;
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: a */
    public String mo43684a() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: b */
    public String mo43732b() {
        return "experiment_app_start_ttid";
    }

    @Override // com.google.firebase.perf.config.AbstractC12179u
    /* renamed from: c */
    public String mo43685c() {
        return "fpr_experiment_app_start_ttid";
    }

    /* renamed from: d */
    public Boolean m43736d() {
        return Boolean.FALSE;
    }
}
