package c10;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.zzb;

/* renamed from: c10.s */
/* loaded from: classes5.dex */
public final class C3561s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        long jM34123H = 0;
        long jM34123H2 = 0;
        WorkSource workSource = null;
        String strM34147q = null;
        int[] iArrM34141k = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 2:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 3:
                    workSource = (WorkSource) SafeParcelReader.m34146p(parcel, iM34119D, WorkSource.CREATOR);
                    break;
                case 4:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    iArrM34141k = SafeParcelReader.m34141k(parcel, iM34119D);
                    break;
                case 6:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 9:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzb(jM34123H, zM34154x, workSource, strM34147q, iArrM34141k, zM34154x2, strM34147q2, jM34123H2, strM34147q3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzb[i11];
    }
}
