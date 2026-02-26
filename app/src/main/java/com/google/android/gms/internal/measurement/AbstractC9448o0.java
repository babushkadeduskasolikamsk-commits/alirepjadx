package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.o0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9448o0 implements IInterface {

    /* renamed from: a */
    public final IBinder f29212a;

    /* renamed from: g */
    public final String f29213g;

    public AbstractC9448o0(IBinder iBinder, String str) {
        this.f29212a = iBinder;
        this.f29213g = str;
    }

    /* renamed from: B2 */
    public final Parcel m35270B2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f29213g);
        return parcelObtain;
    }

    /* renamed from: C2 */
    public final void m35271C2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f29212a.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* renamed from: D2 */
    public final void m35272D2(int i11, Parcel parcel) {
        try {
            this.f29212a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f29212a;
    }

    /* renamed from: u */
    public final Parcel m35273u(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f29212a.transact(i11, parcel, parcelObtain, 0);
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
