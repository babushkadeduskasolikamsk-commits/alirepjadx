package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.common.AbstractBinderC9123j;

/* renamed from: com.google.android.gms.common.internal.b */
/* loaded from: classes.dex */
public interface InterfaceC8929b extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.b$a */
    /* loaded from: classes5.dex */
    public static abstract class a extends AbstractBinderC9123j implements InterfaceC8929b {
        /* renamed from: B2 */
        public static InterfaceC8929b m34115B2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC8929b ? (InterfaceC8929b) iInterfaceQueryLocalInterface : new C8930c(iBinder);
        }
    }

    Account zzb();
}
