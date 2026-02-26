package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.measurement.internal.od */
/* loaded from: classes5.dex */
public final class C10599od implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        byte[] bArrM34137g = null;
        String strM34147q = null;
        Bundle bundleM34136f = null;
        String strM34147q2 = null;
        long jM34123H = 0;
        long jM34123H2 = 0;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 2:
                    bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
                    break;
                case 5:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 6:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzol(jM34123H, bArrM34137g, strM34147q, bundleM34136f, iM34121F, jM34123H2, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzol[i11];
    }
}
