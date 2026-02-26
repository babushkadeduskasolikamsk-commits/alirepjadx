package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.internal.location.d0 */
/* loaded from: classes5.dex */
public final class C9167d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        double dM34156z = 0.0d;
        double dM34156z2 = 0.0d;
        long jM34123H = 0;
        int iM34121F = 0;
        short sM34125J = 0;
        float fM34117B = 0.0f;
        int iM34121F2 = 0;
        int iM34121F3 = -1;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 2:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 3:
                    sM34125J = SafeParcelReader.m34125J(parcel, iM34119D);
                    break;
                case 4:
                    dM34156z = SafeParcelReader.m34156z(parcel, iM34119D);
                    break;
                case 5:
                    dM34156z2 = SafeParcelReader.m34156z(parcel, iM34119D);
                    break;
                case 6:
                    fM34117B = SafeParcelReader.m34117B(parcel, iM34119D);
                    break;
                case 7:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 8:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 9:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzdh(strM34147q, iM34121F, sM34125J, dM34156z, dM34156z2, fM34117B, jM34123H, iM34121F2, iM34121F3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzdh[i11];
    }
}
