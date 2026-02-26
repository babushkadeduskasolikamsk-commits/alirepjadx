package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.auth.a */
/* loaded from: classes5.dex */
public abstract class AbstractC8973a implements IInterface {

    /* renamed from: a */
    public final IBinder f28582a;

    /* renamed from: g */
    public final String f28583g;

    public AbstractC8973a(IBinder iBinder, String str) {
        this.f28582a = iBinder;
        this.f28583g = str;
    }

    /* renamed from: B2 */
    public final Parcel m34358B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f28582a.transact(i11, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e11) {
                parcelObtain.recycle();
                throw e11;
            }
        } finally {
            parcel.recycle();
        }
    }

    /* renamed from: C2 */
    public final void m34359C2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f28582a.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28582a;
    }

    /* renamed from: u */
    public final Parcel m34360u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f28583g);
        return parcelObtain;
    }
}
