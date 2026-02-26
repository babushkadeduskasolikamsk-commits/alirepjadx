package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.measurement.internal.g */
/* loaded from: classes.dex */
public final class C10457g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        long jM34123H = 0;
        long jM34123H2 = 0;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
            } else if (iM34153w == 2) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w != 3) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzaf(jM34123H, iM34121F, jM34123H2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzaf[i11];
    }
}
