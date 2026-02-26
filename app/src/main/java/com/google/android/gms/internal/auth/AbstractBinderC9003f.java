package com.google.android.gms.internal.auth;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.auth.f */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9003f extends Binder implements IInterface {
    public AbstractBinderC9003f(String str) {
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
        return mo34412u(i11, parcel, parcel2, i12);
    }

    /* renamed from: u */
    public abstract boolean mo34412u(int i11, Parcel parcel, Parcel parcel2, int i12);
}
