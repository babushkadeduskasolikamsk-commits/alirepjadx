package com.google.android.gms.internal.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.common.j */
/* loaded from: classes.dex */
public abstract class AbstractBinderC9123j extends Binder implements IInterface {
    public AbstractBinderC9123j(String str) {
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
        return mo34625u(i11, parcel, parcel2, i12);
    }

    /* renamed from: u */
    public boolean mo34625u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        return false;
    }
}
