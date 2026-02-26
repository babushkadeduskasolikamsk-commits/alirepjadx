package y00;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: y00.b */
/* loaded from: classes.dex */
public abstract class AbstractBinderC23089b extends Binder implements IInterface {
    public AbstractBinderC23089b(String str) {
        attachInterface(this, str);
    }

    /* renamed from: B2 */
    public abstract boolean mo14706B2(int i11, Parcel parcel, Parcel parcel2, int i12);

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i11, parcel, parcel2, i12)) {
            return true;
        }
        return mo14706B2(i11, parcel, parcel2, i12);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
