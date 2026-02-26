package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: com.google.android.gms.internal.location.a0 */
/* loaded from: classes5.dex */
public final class C9161a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        IBinder iBinderM34120E = null;
        IBinder iBinderM34120E2 = null;
        PendingIntent pendingIntent = null;
        String strM34147q = null;
        String strM34147q2 = null;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    iBinderM34120E = SafeParcelReader.m34120E(parcel, iM34119D);
                    break;
                case 3:
                    iBinderM34120E2 = SafeParcelReader.m34120E(parcel, iM34119D);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.m34146p(parcel, iM34119D, PendingIntent.CREATOR);
                    break;
                case 5:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzdb(iM34121F, iBinderM34120E, iBinderM34120E2, pendingIntent, strM34147q, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzdb[i11];
    }
}
