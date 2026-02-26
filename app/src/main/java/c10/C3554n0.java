package c10;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.LocationRequest;

/* renamed from: c10.n0 */
/* loaded from: classes5.dex */
public final class C3554n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        WorkSource workSource = new WorkSource();
        long jM34123H = 3600000;
        long jM34123H2 = 600000;
        long jM34123H3 = 0;
        long jM34123H4 = Long.MAX_VALUE;
        long jM34123H5 = Long.MAX_VALUE;
        long jM34123H6 = -1;
        String strM34147q = null;
        zzd zzdVar = null;
        int iM34121F = 102;
        int iM34121F2 = Integer.MAX_VALUE;
        float fM34117B = 0.0f;
        boolean zM34154x = false;
        int iM34121F3 = 0;
        int iM34121F4 = 0;
        boolean zM34154x2 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 3:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 4:
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
                case 5:
                    jM34123H4 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 6:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 7:
                    fM34117B = SafeParcelReader.m34117B(parcel, iM34119D);
                    break;
                case 8:
                    jM34123H3 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 9:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 10:
                    jM34123H5 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 11:
                    jM34123H6 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 12:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 13:
                    iM34121F4 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 14:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 15:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 16:
                    workSource = (WorkSource) SafeParcelReader.m34146p(parcel, iM34119D, WorkSource.CREATOR);
                    break;
                case 17:
                    zzdVar = (zzd) SafeParcelReader.m34146p(parcel, iM34119D, zzd.CREATOR);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new LocationRequest(iM34121F, jM34123H, jM34123H2, jM34123H3, jM34123H4, jM34123H5, iM34121F2, fM34117B, zM34154x, jM34123H6, iM34121F3, iM34121F4, strM34147q, zM34154x2, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new LocationRequest[i11];
    }
}
