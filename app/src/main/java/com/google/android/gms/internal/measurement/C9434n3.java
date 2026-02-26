package com.google.android.gms.internal.measurement;

import android.app.Activity;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.n3 */
/* loaded from: classes5.dex */
public final class C9434n3 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Activity f29194e;

    /* renamed from: f */
    public final /* synthetic */ BinderC9500r1 f29195f;

    /* renamed from: g */
    public final /* synthetic */ C9485q3 f29196g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9434n3(C9485q3 c9485q3, Activity activity, BinderC9500r1 binderC9500r1) {
        super(c9485q3.f29272a, true);
        this.f29194e = activity;
        this.f29195f = binderC9500r1;
        Objects.requireNonNull(c9485q3);
        this.f29196g = c9485q3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29196g.f29272a.m35495k())).onActivitySaveInstanceStateByScionActivityInfo(zzdf.m36251i(this.f29194e), this.f29195f, this.f29060b);
    }
}
