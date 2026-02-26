package com.google.android.gms.internal.appset;

import b00.AbstractC3214v;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.appset.zzc;
import com.google.android.gms.common.api.Status;
import i10.C15270j;

/* renamed from: com.google.android.gms.internal.appset.n */
/* loaded from: classes.dex */
public final class BinderC8969n extends AbstractBinderC8960e {

    /* renamed from: a */
    public final /* synthetic */ C15270j f28571a;

    public BinderC8969n(C8970o c8970o, C15270j c15270j) {
        this.f28571a = c15270j;
    }

    @Override // com.google.android.gms.internal.appset.InterfaceC8961f
    /* renamed from: i0 */
    public final void mo34346i0(Status status, zzc zzcVar) {
        AbstractC3214v.m14847b(status, zzcVar != null ? new AppSetIdInfo(zzcVar.m33836k(), zzcVar.m33835i()) : null, this.f28571a);
    }
}
