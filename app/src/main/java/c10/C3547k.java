package c10;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationSettingsStates;

/* renamed from: c10.k */
/* loaded from: classes5.dex */
public final class C3547k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        boolean zM34154x3 = false;
        boolean zM34154x4 = false;
        boolean zM34154x5 = false;
        boolean zM34154x6 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 2:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 3:
                    zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 4:
                    zM34154x4 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x5 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    zM34154x6 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new LocationSettingsStates(zM34154x, zM34154x2, zM34154x3, zM34154x4, zM34154x5, zM34154x6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new LocationSettingsStates[i11];
    }
}
