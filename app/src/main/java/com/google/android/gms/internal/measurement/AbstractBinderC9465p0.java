package com.google.android.gms.internal.measurement;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.measurement.p0 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC9465p0 extends Binder implements IInterface {
    public AbstractBinderC9465p0(String str) {
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i11, parcel, parcel2, i12)) {
            return true;
        }
        return mo34802u(i11, parcel, parcel2, i12);
    }

    /* renamed from: u */
    public abstract boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12);
}
