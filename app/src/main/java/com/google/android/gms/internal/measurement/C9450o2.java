package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.o2 */
/* loaded from: classes5.dex */
public final class C9450o2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29214e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29215f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9450o2(C9502r3 c9502r3, String str) {
        super(c9502r3, true);
        this.f29214e = str;
        Objects.requireNonNull(c9502r3);
        this.f29215f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29215f.m35495k())).beginAdUnitExposure(this.f29214e, this.f29060b);
    }
}
