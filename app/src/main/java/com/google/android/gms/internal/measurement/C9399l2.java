package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.l2 */
/* loaded from: classes5.dex */
public final class C9399l2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29152e;

    /* renamed from: f */
    public final /* synthetic */ String f29153f;

    /* renamed from: g */
    public final /* synthetic */ BinderC9500r1 f29154g;

    /* renamed from: h */
    public final /* synthetic */ C9502r3 f29155h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9399l2(C9502r3 c9502r3, String str, String str2, BinderC9500r1 binderC9500r1) {
        super(c9502r3, true);
        this.f29152e = str;
        this.f29153f = str2;
        this.f29154g = binderC9500r1;
        Objects.requireNonNull(c9502r3);
        this.f29155h = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29155h.m35495k())).getConditionalUserProperties(this.f29152e, this.f29153f, this.f29154g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: b */
    public final void mo34742b() {
        this.f29154g.mo35477a(null);
    }
}
