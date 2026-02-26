package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.common.api.k */
/* loaded from: classes.dex */
public final class C8919k implements Parcelable.Creator {
    /* renamed from: a */
    public static final ApiMetadata m34092a(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ComplianceOptions complianceOptions = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            if (SafeParcelReader.m34153w(iM34119D) != 1) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                complianceOptions = (ComplianceOptions) SafeParcelReader.m34146p(parcel, iM34119D, ComplianceOptions.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ApiMetadata(complianceOptions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return m34092a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ApiMetadata[i11];
    }
}
