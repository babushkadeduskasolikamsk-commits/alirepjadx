package com.google.android.gms.internal.measurement;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.r2 */
/* loaded from: classes5.dex */
public final class C9501r2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Runnable f29294e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29295f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9501r2(C9502r3 c9502r3, Runnable runnable) {
        super(c9502r3, true);
        this.f29294e = runnable;
        Objects.requireNonNull(c9502r3);
        this.f29295f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29295f.m35495k())).retrieveAndUploadBatches(new BinderC9484q2(this, this.f29294e));
    }
}
