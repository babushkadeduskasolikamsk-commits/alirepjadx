package n20;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: n20.a */
/* loaded from: classes5.dex */
public abstract class AbstractC19341a implements IInterface {

    /* renamed from: a */
    public final IBinder f56729a;

    /* renamed from: g */
    public final String f56730g = "com.google.android.play.core.appupdate.protocol.IAppUpdateService";

    public AbstractC19341a(IBinder iBinder, String str) {
        this.f56729a = iBinder;
    }

    /* renamed from: B2 */
    public final void m62058B2(int i11, Parcel parcel) {
        try {
            this.f56729a.transact(i11, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f56729a;
    }

    /* renamed from: u */
    public final Parcel m62059u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f56730g);
        return parcelObtain;
    }
}
