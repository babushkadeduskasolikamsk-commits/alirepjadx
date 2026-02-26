package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.e3 */
/* loaded from: classes5.dex */
public final class C9282e3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ BinderC9333h3 f29004e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29005f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9282e3(C9502r3 c9502r3, BinderC9333h3 binderC9333h3) {
        super(c9502r3, true);
        this.f29004e = binderC9333h3;
        Objects.requireNonNull(c9502r3);
        this.f29005f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29005f.m35495k())).registerOnMeasurementEventListener(this.f29004e);
    }
}
