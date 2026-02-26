package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.appset.a */
/* loaded from: classes.dex */
public abstract class AbstractC8956a implements IInterface {

    /* renamed from: a */
    public final IBinder f28559a;

    /* renamed from: g */
    public final String f28560g = "com.google.android.gms.appset.internal.IAppSetService";

    public AbstractC8956a(IBinder iBinder, String str) {
        this.f28559a = iBinder;
    }

    /* renamed from: B2 */
    public final void m34334B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f28559a.transact(1, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28559a;
    }

    /* renamed from: u */
    public final Parcel m34335u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f28560g);
        return parcelObtain;
    }
}
