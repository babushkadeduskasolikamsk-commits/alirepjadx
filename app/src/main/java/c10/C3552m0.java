package c10;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.zzac;

/* renamed from: c10.m0 */
/* loaded from: classes5.dex */
public final class C3552m0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        long jM34123H = 0;
        zzac[] zzacVarArr = null;
        int iM34121F = 1000;
        int iM34121F2 = 1;
        int iM34121F3 = 1;
        boolean zM34154x = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 3:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 4:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 5:
                    zzacVarArr = (zzac[]) SafeParcelReader.m34150t(parcel, iM34119D, zzac.CREATOR);
                    break;
                case 6:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new LocationAvailability(iM34121F, iM34121F2, iM34121F3, jM34123H, zzacVarArr, zM34154x);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new LocationAvailability[i11];
    }
}
