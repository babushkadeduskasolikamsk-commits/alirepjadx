package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.auth.api.identity.d */
/* loaded from: classes5.dex */
public final class C8901d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        byte[] bArrM34137g = null;
        String strM34147q = null;
        boolean zM34154x = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
            } else if (iM34153w == 2) {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w != 3) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new BeginSignInRequest.PasskeysRequestOptions(zM34154x, bArrM34137g, strM34147q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new BeginSignInRequest.PasskeysRequestOptions[i11];
    }
}
