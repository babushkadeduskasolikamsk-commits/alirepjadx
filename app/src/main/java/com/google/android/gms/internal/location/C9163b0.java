package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.location.b0 */
/* loaded from: classes5.dex */
public final class C9163b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayListM34151u = null;
        String strM34147q = null;
        String strM34147q2 = null;
        long jM34123H = Long.MAX_VALUE;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        boolean zM34154x3 = false;
        boolean zM34154x4 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                locationRequest = (LocationRequest) SafeParcelReader.m34146p(parcel, iM34119D, LocationRequest.CREATOR);
            } else if (iM34153w != 5) {
                switch (iM34153w) {
                    case 8:
                        zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 9:
                        zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 10:
                        strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                        break;
                    case 11:
                        zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 12:
                        zM34154x4 = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 13:
                        strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                        break;
                    case 14:
                        jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                        break;
                    default:
                        SafeParcelReader.m34127L(parcel, iM34119D);
                        break;
                }
            } else {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, ClientIdentity.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzdd(locationRequest, arrayListM34151u, zM34154x, zM34154x2, strM34147q, zM34154x3, zM34154x4, strM34147q2, jM34123H);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzdd[i11];
    }
}
