package com.google.android.gms.internal.appset;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import com.google.android.gms.common.Feature;
import d00.AbstractC13886e;
import d00.C13883d;
import p478oz.AbstractC19994d;

/* renamed from: com.google.android.gms.internal.appset.d */
/* loaded from: classes.dex */
public final class C8959d extends AbstractC13886e {
    public C8959d(Context context, Looper looper, C13883d c13883d, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, 300, c13883d, interfaceC3146e, interfaceC3178m);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.appset.service.START";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: M */
    public final boolean mo34342M() {
        return true;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: X */
    public final boolean mo34343X() {
        return true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 212800000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return iInterfaceQueryLocalInterface instanceof C8962g ? (C8962g) iInterfaceQueryLocalInterface : new C8962g(iBinder);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: z */
    public final Feature[] mo34345z() {
        return AbstractC19994d.f58711b;
    }
}
