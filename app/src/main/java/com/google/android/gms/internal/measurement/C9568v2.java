package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.v2 */
/* loaded from: classes.dex */
public final class C9568v2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ BinderC9500r1 f29351e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29352f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9568v2(C9502r3 c9502r3, BinderC9500r1 binderC9500r1) {
        super(c9502r3, true);
        this.f29351e = binderC9500r1;
        Objects.requireNonNull(c9502r3);
        this.f29352f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29352f.m35495k())).getCurrentScreenName(this.f29351e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: b */
    public final void mo34742b() {
        this.f29351e.mo35477a(null);
    }
}
