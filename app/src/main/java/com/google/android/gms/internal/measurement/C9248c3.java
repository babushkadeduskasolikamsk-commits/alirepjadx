package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.c3 */
/* loaded from: classes5.dex */
public final class C9248c3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ BinderC9500r1 f28960e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f28961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9248c3(C9502r3 c9502r3, BinderC9500r1 binderC9500r1) {
        super(c9502r3, true);
        this.f28960e = binderC9500r1;
        Objects.requireNonNull(c9502r3);
        this.f28961f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f28961f.m35495k())).getAppInstanceId(this.f28960e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: b */
    public final void mo34742b() {
        this.f28960e.mo35477a(null);
    }
}
