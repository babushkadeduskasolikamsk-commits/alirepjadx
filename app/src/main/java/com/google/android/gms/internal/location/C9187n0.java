package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.List;

/* renamed from: com.google.android.gms.internal.location.n0 */
/* loaded from: classes5.dex */
public final class C9187n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        List listZzk = zzds.zzk();
        String strM34147q = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        zzd zzdVar = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                    zzdVar = (zzd) SafeParcelReader.m34146p(parcel, iM34119D, zzd.CREATOR);
                    break;
                case 8:
                    listZzk = SafeParcelReader.m34151u(parcel, iM34119D, Feature.CREATOR);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzd(iM34121F, iM34121F2, strM34147q, strM34147q2, strM34147q3, iM34121F3, listZzk, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzd[i11];
    }
}
