package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import com.google.android.gms.common.internal.InterfaceC8929b;

/* renamed from: com.google.android.gms.common.internal.a */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC8928a extends InterfaceC8929b.a {
    /* renamed from: C2 */
    public static Account m34114C2(InterfaceC8929b interfaceC8929b) {
        if (interfaceC8929b != null) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return interfaceC8929b.zzb();
            } catch (RemoteException unused) {
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return null;
    }
}
