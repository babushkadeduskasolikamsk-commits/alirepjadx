package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.internal.auth.g */
/* loaded from: classes5.dex */
public final class C9009g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        int iM34121F = 0;
        String strM34147q = null;
        byte[] bArrM34137g = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w != 3) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzaz(iM34121F, strM34147q, bArrM34137g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzaz[i11];
    }
}
