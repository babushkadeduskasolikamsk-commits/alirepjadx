package d00;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zav;

/* renamed from: d00.l0 */
/* loaded from: classes5.dex */
public final class C13908l0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        IBinder iBinderM34120E = null;
        ConnectionResult connectionResult = null;
        int iM34121F = 0;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                iBinderM34120E = SafeParcelReader.m34120E(parcel, iM34119D);
            } else if (iM34153w == 3) {
                connectionResult = (ConnectionResult) SafeParcelReader.m34146p(parcel, iM34119D, ConnectionResult.CREATOR);
            } else if (iM34153w == 4) {
                zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
            } else if (iM34153w != 5) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zav(iM34121F, iBinderM34120E, connectionResult, zM34154x, zM34154x2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zav[i11];
    }
}
