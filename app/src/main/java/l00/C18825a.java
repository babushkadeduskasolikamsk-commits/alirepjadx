package l00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zan;
import java.util.ArrayList;

/* renamed from: l00.a */
/* loaded from: classes5.dex */
public final class C18825a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        String strM34147q = null;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, zal.CREATOR);
            } else if (iM34153w != 3) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zan(iM34121F, arrayListM34151u, strM34147q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zan[i11];
    }
}
