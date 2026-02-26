package tz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: tz.e */
/* loaded from: classes5.dex */
public final class C21958e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        String strM34147q4 = null;
        boolean zM34154x = false;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 2:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q4 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new GetSignInIntentRequest(strM34147q, strM34147q2, strM34147q3, strM34147q4, zM34154x, iM34121F);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new GetSignInIntentRequest[i11];
    }
}
