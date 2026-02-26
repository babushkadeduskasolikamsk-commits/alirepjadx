package a00;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: a00.l */
/* loaded from: classes5.dex */
public final class C0026l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        PendingIntent pendingIntent = null;
        String strM34147q = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.m34146p(parcel, iM34119D, PendingIntent.CREATOR);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ConnectionResult(iM34121F, iM34121F2, pendingIntent, strM34147q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ConnectionResult[i11];
    }
}
