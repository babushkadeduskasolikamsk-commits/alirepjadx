package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.measurement.internal.h */
/* loaded from: classes5.dex */
public final class C10473h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        zzpk zzpkVar = null;
        String strM34147q3 = null;
        zzbg zzbgVar = null;
        zzbg zzbgVar2 = null;
        zzbg zzbgVar3 = null;
        long jM34123H = 0;
        long jM34123H2 = 0;
        long jM34123H3 = 0;
        boolean zM34154x = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    zzpkVar = (zzpk) SafeParcelReader.m34146p(parcel, iM34119D, zzpk.CREATOR);
                    break;
                case 5:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 6:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    zzbgVar = (zzbg) SafeParcelReader.m34146p(parcel, iM34119D, zzbg.CREATOR);
                    break;
                case 9:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 10:
                    zzbgVar2 = (zzbg) SafeParcelReader.m34146p(parcel, iM34119D, zzbg.CREATOR);
                    break;
                case 11:
                    jM34123H3 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 12:
                    zzbgVar3 = (zzbg) SafeParcelReader.m34146p(parcel, iM34119D, zzbg.CREATOR);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzah(strM34147q, strM34147q2, zzpkVar, jM34123H, zM34154x, strM34147q3, zzbgVar, jM34123H2, zzbgVar2, jM34123H3, zzbgVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzah[i11];
    }
}
