package com.google.android.gms.internal.location;

import b00.AbstractC3214v;
import c10.InterfaceC3542h0;
import i10.C15270j;

/* renamed from: com.google.android.gms.internal.location.t */
/* loaded from: classes5.dex */
public final class BinderC9198t extends AbstractBinderC9195r0 {

    /* renamed from: a */
    public final /* synthetic */ C15270j f28886a;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC3542h0 f28887g;

    public BinderC9198t(C15270j c15270j, InterfaceC3542h0 interfaceC3542h0) {
        this.f28886a = c15270j;
        this.f28887g = interfaceC3542h0;
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9197s0
    /* renamed from: e */
    public final void mo34684e() {
        this.f28887g.mo15514f();
    }

    @Override // com.google.android.gms.internal.location.InterfaceC9197s0
    /* renamed from: o2 */
    public final void mo34685o2(zzg zzgVar) {
        AbstractC3214v.m14846a(zzgVar.getStatus(), this.f28886a);
    }
}
