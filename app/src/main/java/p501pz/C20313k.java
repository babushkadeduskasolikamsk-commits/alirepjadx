package p501pz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: pz.k */
/* loaded from: classes5.dex */
public final class C20313k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        Long lM34124I = null;
        ArrayList arrayListM34149s = null;
        String strM34147q2 = null;
        int iM34121F = 0;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    lM34124I = SafeParcelReader.m34124I(parcel, iM34119D);
                    break;
                case 4:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    arrayListM34149s = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new TokenData(iM34121F, strM34147q, lM34124I, zM34154x, zM34154x2, arrayListM34149s, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new TokenData[i11];
    }
}
