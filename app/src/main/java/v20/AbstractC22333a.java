package v20;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: v20.a */
/* loaded from: classes5.dex */
public abstract class AbstractC22333a implements IInterface {

    /* renamed from: a */
    public final IBinder f66376a;

    /* renamed from: g */
    public final String f66377g = "com.google.android.play.core.integrity.protocol.IIntegrityService";

    public AbstractC22333a(IBinder iBinder, String str) {
        this.f66376a = iBinder;
    }

    /* renamed from: B2 */
    public final void m71236B2(int i11, Parcel parcel) {
        try {
            this.f66376a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f66376a;
    }

    /* renamed from: u */
    public final Parcel m71237u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f66377g);
        return parcelObtain;
    }
}
