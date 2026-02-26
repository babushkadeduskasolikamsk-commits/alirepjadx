package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.location.a */
/* loaded from: classes5.dex */
public abstract class AbstractC9160a implements IInterface {

    /* renamed from: a */
    public final IBinder f28859a;

    /* renamed from: g */
    public final String f28860g;

    public AbstractC9160a(IBinder iBinder, String str) {
        this.f28859a = iBinder;
        this.f28860g = str;
    }

    /* renamed from: B2 */
    public final void m34665B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f28859a.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28859a;
    }

    /* renamed from: u */
    public final Parcel m34666u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f28860g);
        return parcelObtain;
    }
}
