package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import e00.AbstractC14106a;

/* renamed from: com.google.android.gms.measurement.internal.me */
/* loaded from: classes5.dex */
public final class C10568me implements Parcelable.Creator {
    /* renamed from: a */
    public static void m37259a(zzpk zzpkVar, Parcel parcel, int i11) {
        int i12 = zzpkVar.f32568a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, zzpkVar.f32569b, false);
        AbstractC14106a.m49848q(parcel, 3, zzpkVar.f32570c);
        AbstractC14106a.m49849r(parcel, 4, zzpkVar.f32571d, false);
        AbstractC14106a.m49842k(parcel, 5, null, false);
        AbstractC14106a.m49853v(parcel, 6, zzpkVar.f32572e, false);
        AbstractC14106a.m49853v(parcel, 7, zzpkVar.f32573f, false);
        AbstractC14106a.m49840i(parcel, 8, zzpkVar.f32574g, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        Long lM34124I = null;
        Float fM34118C = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        Double dM34116A = null;
        long jM34123H = 0;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 4:
                    lM34124I = SafeParcelReader.m34124I(parcel, iM34119D);
                    break;
                case 5:
                    fM34118C = SafeParcelReader.m34118C(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    dM34116A = SafeParcelReader.m34116A(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzpk(iM34121F, strM34147q, jM34123H, lM34124I, fM34118C, strM34147q2, strM34147q3, dM34116A);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzpk[i11];
    }
}
