package x00;

import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: x00.e */
/* loaded from: classes5.dex */
public abstract class AbstractC22864e {

    /* renamed from: a */
    public static final ClassLoader f67786a = AbstractC22864e.class.getClassLoader();

    /* renamed from: a */
    public static Parcelable m72503a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* renamed from: b */
    public static void m72504b(Parcel parcel, IInterface iInterface) {
        if (iInterface == null) {
            parcel.writeStrongBinder(null);
        } else {
            parcel.writeStrongBinder(iInterface.asBinder());
        }
    }
}
