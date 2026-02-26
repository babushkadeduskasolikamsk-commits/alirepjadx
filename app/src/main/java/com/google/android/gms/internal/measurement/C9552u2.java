package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.u2 */
/* loaded from: classes.dex */
public final class C9552u2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ BinderC9500r1 f29337e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29338f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9552u2(C9502r3 c9502r3, BinderC9500r1 binderC9500r1) {
        super(c9502r3, true);
        this.f29337e = binderC9500r1;
        Objects.requireNonNull(c9502r3);
        this.f29338f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29338f.m35495k())).generateEventId(this.f29337e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: b */
    public final void mo34742b() {
        this.f29337e.mo35477a(null);
    }
}
