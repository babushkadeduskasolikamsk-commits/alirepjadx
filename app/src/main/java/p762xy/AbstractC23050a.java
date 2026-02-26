package p762xy;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: xy.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23050a implements IInterface {

    /* renamed from: a */
    public final IBinder f68428a;

    /* renamed from: g */
    public final String f68429g = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    public AbstractC23050a(IBinder iBinder) {
        this.f68428a = iBinder;
    }

    /* renamed from: B2 */
    public final Parcel m73020B2(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f68428a.transact(1, parcel, parcelObtain, 0);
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
        return this.f68428a;
    }

    /* renamed from: u */
    public final Parcel m73021u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f68429g);
        return parcelObtain;
    }
}
