package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import b00.InterfaceC3146e;
import b00.InterfaceC3178m;
import c10.AbstractC3532c0;
import com.google.android.gms.common.Feature;
import d00.AbstractC13886e;
import d00.AbstractC13910m;
import d00.C13883d;

/* renamed from: com.google.android.gms.internal.location.o0 */
/* loaded from: classes5.dex */
public final class C9189o0 extends AbstractC13886e {
    public C9189o0(Context context, Looper looper, C13883d c13883d, InterfaceC3146e interfaceC3146e, InterfaceC3178m interfaceC3178m) {
        super(context, looper, 23, c13883d, interfaceC3146e, interfaceC3178m);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: E */
    public final Bundle mo34436E() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", "activity_recognition");
        return bundle;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: X */
    public final boolean mo34343X() {
        return true;
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 11717000;
    }

    /* renamed from: s0 */
    public final void m34679s0(PendingIntent pendingIntent) {
        AbstractC13910m.m49335l(pendingIntent);
        ((InterfaceC9201u0) m49200H()).mo34686F1(pendingIntent);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9201u0 ? (InterfaceC9201u0) iInterfaceQueryLocalInterface : new C9199t0(iBinder);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: z */
    public final Feature[] mo34345z() {
        return AbstractC3532c0.f12219l;
    }
}
