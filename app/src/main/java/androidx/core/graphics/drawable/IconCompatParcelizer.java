package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo
/* loaded from: classes3.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f6202a = versionedParcel.m13412p(iconCompat.f6202a, 1);
        iconCompat.f6204c = versionedParcel.m13406j(iconCompat.f6204c, 2);
        iconCompat.f6205d = versionedParcel.m13414r(iconCompat.f6205d, 3);
        iconCompat.f6206e = versionedParcel.m13412p(iconCompat.f6206e, 4);
        iconCompat.f6207f = versionedParcel.m13412p(iconCompat.f6207f, 5);
        iconCompat.f6208g = (ColorStateList) versionedParcel.m13414r(iconCompat.f6208g, 6);
        iconCompat.f6210i = versionedParcel.m13416t(iconCompat.f6210i, 7);
        iconCompat.f6211j = versionedParcel.m13416t(iconCompat.f6211j, 8);
        iconCompat.m7037k();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.m13420x(true, true);
        iconCompat.m7038l(versionedParcel.m13402f());
        int i11 = iconCompat.f6202a;
        if (-1 != i11) {
            versionedParcel.m13388F(i11, 1);
        }
        byte[] bArr = iconCompat.f6204c;
        if (bArr != null) {
            versionedParcel.m13384B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f6205d;
        if (parcelable != null) {
            versionedParcel.m13390H(parcelable, 3);
        }
        int i12 = iconCompat.f6206e;
        if (i12 != 0) {
            versionedParcel.m13388F(i12, 4);
        }
        int i13 = iconCompat.f6207f;
        if (i13 != 0) {
            versionedParcel.m13388F(i13, 5);
        }
        ColorStateList colorStateList = iconCompat.f6208g;
        if (colorStateList != null) {
            versionedParcel.m13390H(colorStateList, 6);
        }
        String str = iconCompat.f6210i;
        if (str != null) {
            versionedParcel.m13392J(str, 7);
        }
        String str2 = iconCompat.f6211j;
        if (str2 != null) {
            versionedParcel.m13392J(str2, 8);
        }
    }
}
