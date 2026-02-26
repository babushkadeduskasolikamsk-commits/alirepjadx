package com.google.android.gms.internal.location;

import b00.AbstractC3214v;
import b00.InterfaceC3154g;
import com.google.android.gms.common.api.Status;
import i10.C15270j;

/* renamed from: com.google.android.gms.internal.location.r */
/* loaded from: classes5.dex */
public final class BinderC9194r extends InterfaceC3154g.a {

    /* renamed from: a */
    public final /* synthetic */ Object f28882a;

    /* renamed from: g */
    public final /* synthetic */ C15270j f28883g;

    public BinderC9194r(C9209z c9209z, Object obj, C15270j c15270j) {
        this.f28882a = obj;
        this.f28883g = c15270j;
    }

    @Override // b00.InterfaceC3154g
    /* renamed from: l1 */
    public final void mo14705l1(Status status) {
        AbstractC3214v.m14847b(status, this.f28882a, this.f28883g);
    }
}
