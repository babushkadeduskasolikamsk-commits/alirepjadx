package y00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: y00.a */
/* loaded from: classes5.dex */
public abstract class AbstractC23088a implements IInterface {

    /* renamed from: a */
    public final IBinder f68465a;

    /* renamed from: g */
    public final String f68466g;

    public AbstractC23088a(IBinder iBinder, String str) {
        this.f68465a = iBinder;
        this.f68466g = str;
    }

    /* renamed from: B2 */
    public final Parcel m73054B2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f68465a.transact(2, parcel, parcelObtain, 0);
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
    public final void m73055C2(int i11, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f68465a.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* renamed from: D2 */
    public final void m73056D2(int i11, Parcel parcel) {
        try {
            this.f68465a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f68465a;
    }

    /* renamed from: u */
    public final Parcel m73057u() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f68466g);
        return parcelObtain;
    }
}
