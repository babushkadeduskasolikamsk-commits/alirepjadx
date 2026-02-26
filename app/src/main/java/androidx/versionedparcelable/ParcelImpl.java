package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import p288i4.C15304b;
import p288i4.InterfaceC15305c;

@SuppressLint({"BanParcelableUsage"})
@RestrictTo
/* loaded from: classes3.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C2837a();

    /* renamed from: a */
    public final InterfaceC15305c f10273a;

    /* renamed from: androidx.versionedparcelable.ParcelImpl$a */
    public static class C2837a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelImpl createFromParcel(Parcel parcel) {
            return new ParcelImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelImpl[] newArray(int i11) {
            return new ParcelImpl[i11];
        }
    }

    public ParcelImpl(Parcel parcel) {
        this.f10273a = new C15304b(parcel).m13417u();
    }

    /* renamed from: a */
    public InterfaceC15305c m13380a() {
        return this.f10273a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        new C15304b(parcel).m13394L(this.f10273a);
    }
}
