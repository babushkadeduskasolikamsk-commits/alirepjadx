package p594rz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzu;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* renamed from: rz.c */
/* loaded from: classes5.dex */
public final class C21321c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        HashSet hashSet = new HashSet();
        zzw zzwVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        int i11 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                int iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                hashSet.add(1);
                i11 = iM34121F;
            } else if (iM34153w == 2) {
                zzw zzwVar2 = (zzw) SafeParcelReader.m34146p(parcel, iM34119D, zzw.CREATOR);
                hashSet.add(2);
                zzwVar = zzwVar2;
            } else if (iM34153w == 3) {
                String strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                hashSet.add(3);
                str = strM34147q;
            } else if (iM34153w == 4) {
                String strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                hashSet.add(4);
                str2 = strM34147q2;
            } else if (iM34153w != 5) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                String strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                hashSet.add(5);
                str3 = strM34147q3;
            }
        }
        if (parcel.dataPosition() == iM34128M) {
            return new zzu(hashSet, i11, zzwVar, str, str2, str3);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iM34128M, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzu[i11];
    }
}
