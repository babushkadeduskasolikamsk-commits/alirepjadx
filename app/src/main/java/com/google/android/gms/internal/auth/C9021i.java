package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import d00.AbstractC13886e;
import d00.C13883d;
import p537qz.AbstractC20559b;
import p537qz.AbstractC20560c;

/* renamed from: com.google.android.gms.internal.auth.i */
/* loaded from: classes5.dex */
public final class C9021i extends AbstractC13886e {

    /* renamed from: K */
    public final Bundle f28643K;

    public C9021i(Context context, Looper looper, C13883d c13883d, AbstractC20560c abstractC20560c, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, 16, c13883d, interfaceC3146e, interfaceC3178m);
        this.f28643K = new Bundle();
    }

    @Override // d00.AbstractC13880c
    /* renamed from: E */
    public final Bundle mo34436E() {
        return this.f28643K;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: X */
    public final boolean mo34343X() {
        return true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: k */
    public final boolean mo34030k() {
        C13883d c13883dM49271o0 = m49271o0();
        return (TextUtils.isEmpty(c13883dM49271o0.m49251b()) || c13883dM49271o0.m49254e(AbstractC20559b.f60556a).isEmpty()) ? false : true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 12451000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof C9027j ? (C9027j) iInterfaceQueryLocalInterface : new C9027j(iBinder);
    }
}
