package com.google.android.gms.internal.measurement;

import android.app.Activity;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.o3 */
/* loaded from: classes5.dex */
public final class C9451o3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Activity f29216e;

    /* renamed from: f */
    public final /* synthetic */ C9485q3 f29217f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9451o3(C9485q3 c9485q3, Activity activity) {
        super(c9485q3.f29272a, true);
        this.f29216e = activity;
        Objects.requireNonNull(c9485q3);
        this.f29217f = c9485q3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29217f.f29272a.m35495k())).onActivityDestroyedByScionActivityInfo(zzdf.m36251i(this.f29216e), this.f29060b);
    }
}
