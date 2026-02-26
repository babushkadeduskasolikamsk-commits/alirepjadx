package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.j2 */
/* loaded from: classes.dex */
public final class C9365j2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ Bundle f29125e;

    /* renamed from: f */
    public final /* synthetic */ C9502r3 f29126f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9365j2(C9502r3 c9502r3, Bundle bundle) {
        super(c9502r3, true);
        this.f29125e = bundle;
        Objects.requireNonNull(c9502r3);
        this.f29126f = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29126f.m35495k())).setConditionalUserProperty(this.f29125e, this.f29059a);
    }
}
