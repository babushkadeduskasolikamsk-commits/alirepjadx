package com.google.android.gms.internal.measurement;

import android.app.Activity;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.k3 */
/* loaded from: classes5.dex */
public final class C9383k3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Activity f29143e;

    /* renamed from: f */
    public final /* synthetic */ C9485q3 f29144f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9383k3(C9485q3 c9485q3, Activity activity) {
        super(c9485q3.f29272a, true);
        this.f29143e = activity;
        Objects.requireNonNull(c9485q3);
        this.f29144f = c9485q3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29144f.f29272a.m35495k())).onActivityResumedByScionActivityInfo(zzdf.m36251i(this.f29143e), this.f29060b);
    }
}
