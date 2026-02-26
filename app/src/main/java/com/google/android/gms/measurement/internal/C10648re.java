package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.ArrayList;
import p764y.C23082f;

/* renamed from: com.google.android.gms.measurement.internal.re */
/* loaded from: classes.dex */
public final class C10648re implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        long jM34123H = 0;
        long jM34123H2 = 0;
        long jM34123H3 = 0;
        long jM34123H4 = 0;
        long jM34123H5 = 0;
        long jM34123H6 = 0;
        long jM34123H7 = 0;
        String strM34147q = "";
        String strM34147q2 = strM34147q;
        String strM34147q3 = strM34147q2;
        String strM34147q4 = strM34147q3;
        String strM34147q5 = null;
        String strM34147q6 = null;
        String strM34147q7 = null;
        String strM34147q8 = null;
        String strM34147q9 = null;
        String strM34147q10 = null;
        Boolean boolM34155y = null;
        ArrayList arrayListM34149s = null;
        String strM34147q11 = null;
        String strM34147q12 = null;
        long jM34123H8 = -2147483648L;
        boolean zM34154x = true;
        boolean zM34154x2 = false;
        int iM34121F = 0;
        boolean zM34154x3 = true;
        boolean zM34154x4 = false;
        boolean zM34154x5 = false;
        int iM34121F2 = 100;
        int iM34121F3 = 0;
        int iM34121F4 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    strM34147q5 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q6 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q7 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    strM34147q8 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 6:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 7:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 8:
                    strM34147q9 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 9:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 10:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 11:
                    jM34123H8 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 12:
                    strM34147q10 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 13:
                case 17:
                case 19:
                case 20:
                case 24:
                case 33:
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
                case 14:
                    jM34123H3 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 15:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 16:
                    zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 18:
                    zM34154x4 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 21:
                    boolM34155y = SafeParcelReader.m34155y(parcel, iM34119D);
                    break;
                case 22:
                    jM34123H4 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 23:
                    arrayListM34149s = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 25:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 26:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case C16177c9.f47433J /* 27 */:
                    strM34147q11 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 28:
                    zM34154x5 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case C16177c9.f47434K /* 29 */:
                    jM34123H5 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 31:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 32:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 34:
                    jM34123H6 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case C16177c9.f47435L /* 35 */:
                    strM34147q12 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 36:
                    strM34147q4 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 37:
                    jM34123H7 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case C16177c9.f47436M /* 38 */:
                    iM34121F4 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzr(strM34147q5, strM34147q6, strM34147q7, strM34147q8, jM34123H, jM34123H2, strM34147q9, zM34154x, zM34154x2, jM34123H8, strM34147q10, jM34123H3, iM34121F, zM34154x3, zM34154x4, boolM34155y, jM34123H4, arrayListM34149s, strM34147q, strM34147q2, strM34147q11, zM34154x5, jM34123H5, iM34121F2, strM34147q3, iM34121F3, jM34123H6, strM34147q12, strM34147q4, jM34123H7, iM34121F4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzr[i11];
    }
}
