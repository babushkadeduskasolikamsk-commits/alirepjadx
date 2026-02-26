package w00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: w00.a */
/* loaded from: classes5.dex */
public abstract class AbstractC22610a implements IInterface {

    /* renamed from: a */
    public final IBinder f67233a;

    /* renamed from: g */
    public final String f67234g;

    public AbstractC22610a(IBinder iBinder, String str) {
        this.f67233a = iBinder;
        this.f67234g = str;
    }

    /* renamed from: B2 */
    public final void m72006B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f67233a.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f67233a;
    }

    /* renamed from: u */
    public final Parcel m72007u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f67234g);
        return parcelObtain;
    }
}
