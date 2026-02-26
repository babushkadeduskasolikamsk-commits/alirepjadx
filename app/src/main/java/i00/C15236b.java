package i00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import java.util.ArrayList;

/* renamed from: i00.b */
/* loaded from: classes5.dex */
public final class C15236b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        String strM34147q = null;
        String strM34147q2 = null;
        boolean zM34154x = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, Feature.CREATOR);
            } else if (iM34153w == 2) {
                zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
            } else if (iM34153w == 3) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ApiFeatureRequest(arrayListM34151u, zM34154x, strM34147q, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ApiFeatureRequest[i11];
    }
}
