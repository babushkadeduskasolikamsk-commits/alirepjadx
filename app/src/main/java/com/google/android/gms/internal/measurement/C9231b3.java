package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.b3 */
/* loaded from: classes.dex */
public final class C9231b3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f28942e;

    /* renamed from: f */
    public final /* synthetic */ BinderC9500r1 f28943f;

    /* renamed from: g */
    public final /* synthetic */ C9502r3 f28944g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9231b3(C9502r3 c9502r3, String str, BinderC9500r1 binderC9500r1) {
        super(c9502r3, true);
        this.f28942e = str;
        this.f28943f = binderC9500r1;
        Objects.requireNonNull(c9502r3);
        this.f28944g = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f28944g.m35495k())).getMaxUserProperties(this.f28942e, this.f28943f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: b */
    public final void mo34742b() {
        this.f28943f.mo35477a(null);
    }
}
