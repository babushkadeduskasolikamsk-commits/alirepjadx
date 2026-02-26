package v00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: v00.a */
/* loaded from: classes.dex */
public abstract class AbstractC22316a implements IInterface {

    /* renamed from: a */
    public final IBinder f66365a;

    /* renamed from: g */
    public final String f66366g = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    public AbstractC22316a(IBinder iBinder, String str) {
        this.f66365a = iBinder;
    }

    /* renamed from: B2 */
    public final Parcel m71202B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f66365a.transact(i11, parcel, parcelObtain, 0);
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

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f66365a;
    }

    /* renamed from: u */
    public final Parcel m71203u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f66366g);
        return parcelObtain;
    }
}
