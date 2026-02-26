package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes5.dex */
public final class zzb implements Parcelable.Creator<UserAddress> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ UserAddress createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        String strM34147q4 = null;
        String strM34147q5 = null;
        String strM34147q6 = null;
        String strM34147q7 = null;
        String strM34147q8 = null;
        String strM34147q9 = null;
        String strM34147q10 = null;
        String strM34147q11 = null;
        String strM34147q12 = null;
        String strM34147q13 = null;
        String strM34147q14 = null;
        boolean zM34154x = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    strM34147q4 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q5 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q6 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    strM34147q7 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 9:
                    strM34147q8 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 10:
                    strM34147q9 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 11:
                    strM34147q10 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 12:
                    strM34147q11 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 13:
                    strM34147q12 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 14:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 15:
                    strM34147q13 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 16:
                    strM34147q14 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new UserAddress(strM34147q, strM34147q2, strM34147q3, strM34147q4, strM34147q5, strM34147q6, strM34147q7, strM34147q8, strM34147q9, strM34147q10, strM34147q11, strM34147q12, zM34154x, strM34147q13, strM34147q14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ UserAddress[] newArray(int i11) {
        return new UserAddress[i11];
    }
}
