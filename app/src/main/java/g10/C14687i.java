package g10;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;

/* renamed from: g10.i */
/* loaded from: classes5.dex */
public final class C14687i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ConnectionResult connectionResult = null;
        zav zavVar = null;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                connectionResult = (ConnectionResult) SafeParcelReader.m34146p(parcel, iM34119D, ConnectionResult.CREATOR);
            } else if (iM34153w != 3) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                zavVar = (zav) SafeParcelReader.m34146p(parcel, iM34119D, zav.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zak(iM34121F, connectionResult, zavVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zak[i11];
    }
}
