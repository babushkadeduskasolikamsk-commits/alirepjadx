package d00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: d00.f1 */
/* loaded from: classes.dex */
public final class C13891f1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrM34141k = null;
        int[] iArrM34141k2 = null;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) SafeParcelReader.m34146p(parcel, iM34119D, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 3:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 4:
                    iArrM34141k = SafeParcelReader.m34141k(parcel, iM34119D);
                    break;
                case 5:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 6:
                    iArrM34141k2 = SafeParcelReader.m34141k(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zM34154x, zM34154x2, iArrM34141k, iM34121F, iArrM34141k2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ConnectionTelemetryConfiguration[i11];
    }
}
