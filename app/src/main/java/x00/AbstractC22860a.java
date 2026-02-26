package x00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: x00.a */
/* loaded from: classes5.dex */
public abstract class AbstractC22860a implements IInterface {

    /* renamed from: a */
    public final IBinder f67779a;

    /* renamed from: g */
    public final String f67780g = "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";

    public AbstractC22860a(IBinder iBinder, String str) {
        this.f67779a = iBinder;
    }

    /* renamed from: B2 */
    public final void m72500B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f67779a.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f67779a;
    }

    /* renamed from: u */
    public final Parcel m72501u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f67780g);
        return parcelObtain;
    }
}
