package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.internal.measurement.g2 */
/* loaded from: classes5.dex */
public final class C9315g2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        Bundle bundleM34136f = null;
        String strM34147q = null;
        long jM34123H = 0;
        long jM34123H2 = 0;
        boolean zM34154x = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
            } else if (iM34153w == 2) {
                jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
            } else if (iM34153w == 3) {
                zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
            } else if (iM34153w == 7) {
                bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
            } else if (iM34153w != 8) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzdd(jM34123H, jM34123H2, zM34154x, bundleM34136f, strM34147q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzdd[i11];
    }
}
