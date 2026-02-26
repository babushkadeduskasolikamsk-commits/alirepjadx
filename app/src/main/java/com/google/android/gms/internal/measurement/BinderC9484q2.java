package com.google.android.gms.internal.measurement;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.q2 */
/* loaded from: classes.dex */
public final class BinderC9484q2 extends AbstractBinderC9631z1 {

    /* renamed from: a */
    public final /* synthetic */ Runnable f29271a;

    public BinderC9484q2(C9501r2 c9501r2, Runnable runnable) {
        this.f29271a = runnable;
        Objects.requireNonNull(c9501r2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9213a2
    /* renamed from: e */
    public final void mo34704e() {
        this.f29271a.run();
    }
}
