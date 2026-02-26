package x00;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: x00.d */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC22863d extends Binder implements IInterface {
    public AbstractBinderC22863d(String str) {
        attachInterface(this, str);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i11, parcel, parcel2, i12)) {
            return true;
        }
        return mo72502u(i11, parcel, parcel2, i12);
    }

    /* renamed from: u */
    public abstract boolean mo72502u(int i11, Parcel parcel, Parcel parcel2, int i12);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
