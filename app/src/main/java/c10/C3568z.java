package c10;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.CurrentLocationRequest;

/* renamed from: c10.z */
/* loaded from: classes5.dex */
public final class C3568z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        WorkSource workSource = new WorkSource();
        long jM34123H = Long.MAX_VALUE;
        long jM34123H2 = Long.MAX_VALUE;
        String strM34147q = null;
        zzd zzdVar = null;
        int iM34121F = 0;
        int iM34121F2 = 102;
        boolean zM34154x = false;
        int iM34121F3 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 2:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 3:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 4:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    workSource = (WorkSource) SafeParcelReader.m34146p(parcel, iM34119D, WorkSource.CREATOR);
                    break;
                case 7:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 8:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 9:
                    zzdVar = (zzd) SafeParcelReader.m34146p(parcel, iM34119D, zzd.CREATOR);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new CurrentLocationRequest(jM34123H, iM34121F, iM34121F2, jM34123H2, zM34154x, iM34121F3, strM34147q, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new CurrentLocationRequest[i11];
    }
}
