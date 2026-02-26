package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import com.google.android.gms.common.Feature;
import d00.AbstractC13886e;
import d00.C13883d;
import p501pz.AbstractC20308f;

/* renamed from: com.google.android.gms.internal.auth.c4 */
/* loaded from: classes5.dex */
public final class C8990c4 extends AbstractC13886e {
    public C8990c4(Context context, Looper looper, C13883d c13883d, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, 224, c13883d, interfaceC3146e, interfaceC3178m);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.auth.account.authapi.START";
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
    /* renamed from: e */
    public final void mo34025e(String str) {
        "GoogleAuthServiceClientImpl disconnected with reason: ".concat(String.valueOf(str));
        super.mo34025e(str);
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 17895000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        return iInterfaceQueryLocalInterface instanceof C9008f4 ? (C9008f4) iInterfaceQueryLocalInterface : new C9008f4(iBinder);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: z */
    public final Feature[] mo34345z() {
        return new Feature[]{AbstractC20308f.f59767j, AbstractC20308f.f59766i, AbstractC20308f.f59758a};
    }
}
