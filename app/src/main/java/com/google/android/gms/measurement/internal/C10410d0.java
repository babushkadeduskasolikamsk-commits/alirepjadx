package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import e00.AbstractC14106a;

/* renamed from: com.google.android.gms.measurement.internal.d0 */
/* loaded from: classes.dex */
public final class C10410d0 implements Parcelable.Creator {
    /* renamed from: a */
    public static void m36852a(zzbg zzbgVar, Parcel parcel, int i11) {
        String str = zzbgVar.f32552a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, str, false);
        AbstractC14106a.m49851t(parcel, 3, zzbgVar.f32553b, i11, false);
        AbstractC14106a.m49853v(parcel, 4, zzbgVar.f32554c, false);
        AbstractC14106a.m49848q(parcel, 5, zzbgVar.f32555d);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        long jM34123H = 0;
        String strM34147q = null;
        zzbe zzbeVar = null;
        String strM34147q2 = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 2) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w == 3) {
                zzbeVar = (zzbe) SafeParcelReader.m34146p(parcel, iM34119D, zzbe.CREATOR);
            } else if (iM34153w == 4) {
                strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w != 5) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzbg(strM34147q, zzbeVar, strM34147q2, jM34123H);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzbg[i11];
    }
}
