package com.google.android.gms.internal.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.common.a */
/* loaded from: classes.dex */
public abstract class AbstractC9114a implements IInterface {

    /* renamed from: a */
    public final IBinder f28790a;

    /* renamed from: g */
    public final String f28791g;

    public AbstractC9114a(IBinder iBinder, String str) {
        this.f28790a = iBinder;
        this.f28791g = str;
    }

    /* renamed from: B2 */
    public final Parcel m34617B2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f28791g);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28790a;
    }

    /* renamed from: u */
    public final Parcel m34618u(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f28790a.transact(i11, parcel, parcelObtain, 0);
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
}
