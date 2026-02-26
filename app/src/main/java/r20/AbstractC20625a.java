package r20;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: r20.a */
/* loaded from: classes5.dex */
public abstract class AbstractC20625a implements IInterface {

    /* renamed from: a */
    public final IBinder f60752a;

    /* renamed from: g */
    public final String f60753g = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    public AbstractC20625a(IBinder iBinder, String str) {
        this.f60752a = iBinder;
    }

    /* renamed from: B2 */
    public final void m66012B2(int i11, Parcel parcel) {
        try {
            this.f60752a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f60752a;
    }

    /* renamed from: u */
    public final Parcel m66013u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f60753g);
        return parcelObtain;
    }
}
