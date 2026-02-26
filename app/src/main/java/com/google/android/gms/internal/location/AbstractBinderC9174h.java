package com.google.android.gms.internal.location;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.location.h */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9174h extends Binder implements IInterface {
    public AbstractBinderC9174h(String str) {
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i11, parcel, parcel2, i12)) {
            return true;
        }
        return mo15517u(i11, parcel, parcel2, i12);
    }

    /* renamed from: u */
    public abstract boolean mo15517u(int i11, Parcel parcel, Parcel parcel2, int i12);
}
