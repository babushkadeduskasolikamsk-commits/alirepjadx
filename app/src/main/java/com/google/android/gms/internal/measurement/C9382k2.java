package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.k2 */
/* loaded from: classes5.dex */
public final class C9382k2 extends AbstractRunnableC9316g3 {

    /* renamed from: e */
    public final /* synthetic */ String f29139e;

    /* renamed from: f */
    public final /* synthetic */ String f29140f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f29141g;

    /* renamed from: h */
    public final /* synthetic */ C9502r3 f29142h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9382k2(C9502r3 c9502r3, String str, String str2, Bundle bundle) {
        super(c9502r3, true);
        this.f29139e = str;
        this.f29140f = str2;
        this.f29141g = bundle;
        Objects.requireNonNull(c9502r3);
        this.f29142h = c9502r3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC9316g3
    /* renamed from: a */
    public final void mo34741a() {
        ((InterfaceC9551u1) AbstractC13910m.m49335l(this.f29142h.m35495k())).clearConditionalUserProperty(this.f29139e, this.f29140f, this.f29141g);
    }
}
