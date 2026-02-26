package p762xy;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: xy.c */
/* loaded from: classes3.dex */
public abstract class AbstractC23052c {
    static {
        AbstractC23052c.class.getClassLoader();
    }

    /* renamed from: a */
    public static Parcelable m73022a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* renamed from: b */
    public static void m73023b(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
