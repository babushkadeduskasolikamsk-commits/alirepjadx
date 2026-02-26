package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.auth.g1 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9011g1 extends AbstractBinderC9003f implements InterfaceC9106y1 {
    /* renamed from: B2 */
    public static InterfaceC9106y1 m34423B2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9106y1 ? (InterfaceC9106y1) iInterfaceQueryLocalInterface : new C9045m0(iBinder);
    }
}
