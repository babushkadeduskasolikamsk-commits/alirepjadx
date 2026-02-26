package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.measurement.s0 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9516s0 extends AbstractBinderC9465p0 implements InterfaceC9533t0 {
    /* renamed from: B2 */
    public static InterfaceC9533t0 m35539B2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9533t0 ? (InterfaceC9533t0) iInterfaceQueryLocalInterface : new C9499r0(iBinder);
    }
}
