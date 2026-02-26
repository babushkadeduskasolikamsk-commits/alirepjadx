package com.google.android.gms.internal.mlkit_common;

/* renamed from: com.google.android.gms.internal.mlkit_common.p3 */
/* loaded from: classes5.dex */
public final class C9870p3 {

    /* renamed from: a */
    public final C9810l f30085a = zzao.zzg();

    /* renamed from: b */
    public Boolean f30086b;

    public /* synthetic */ C9870p3(AbstractC9855o2 abstractC9855o2) {
    }

    /* renamed from: a */
    public final C9870p3 m36375a() {
        AbstractC9690d.m36305d(this.f30086b == null, "A SourcePolicy can only set internal() or external() once.");
        this.f30086b = Boolean.FALSE;
        return this;
    }

    /* renamed from: b */
    public final C9870p3 m36376b() {
        AbstractC9690d.m36305d(this.f30086b == null, "A SourcePolicy can only set internal() or external() once.");
        this.f30086b = Boolean.TRUE;
        return this;
    }

    /* renamed from: c */
    public final C9900r5 m36377c() {
        if (this.f30086b == null) {
            throw new NullPointerException("Must call internal() or external() when building a SourcePolicy.");
        }
        return new C9900r5(this.f30086b.booleanValue(), false, this.f30085a.m36355e(), null);
    }
}
