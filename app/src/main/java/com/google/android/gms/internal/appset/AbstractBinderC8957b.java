package com.google.android.gms.internal.appset;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.appset.b */
/* loaded from: classes.dex */
public abstract class AbstractBinderC8957b extends Binder implements IInterface {
    public AbstractBinderC8957b(String str) {
        attachInterface(this, "com.google.android.gms.appset.internal.IAppSetIdCallback");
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
        return mo34336u(i11, parcel, parcel2, i12);
    }

    /* renamed from: u */
    public abstract boolean mo34336u(int i11, Parcel parcel, Parcel parcel2, int i12);
}
