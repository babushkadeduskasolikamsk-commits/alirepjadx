package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.p2 */
/* loaded from: classes.dex */
public final class C9467p2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29237e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29238f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9467p2(C9502r3 c9502r3, String str) {
        super(c9502r3, true);
        this.f29237e = str;
        Objects.requireNonNull(c9502r3);
        this.f29238f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29238f.m35495k())).endAdUnitExposure(this.f29237e, this.f29060b);
    }
}
