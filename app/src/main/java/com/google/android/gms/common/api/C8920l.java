package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.api.l */
/* loaded from: classes5.dex */
public final class C8920l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        boolean zM34154x = true;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 3) {
                iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ComplianceOptions(iM34121F, iM34121F2, iM34121F3, zM34154x);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ComplianceOptions[i11];
    }
}
