package p726wz;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: wz.d */
/* loaded from: classes5.dex */
public final class C22848d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        String strM34147q4 = null;
        Uri uri = null;
        String strM34147q5 = null;
        String strM34147q6 = null;
        ArrayList arrayListM34151u = null;
        String strM34147q7 = null;
        String strM34147q8 = null;
        long jM34123H = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    strM34147q4 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.m34146p(parcel, iM34119D, Uri.CREATOR);
                    break;
                case 7:
                    strM34147q5 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 9:
                    strM34147q6 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 10:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, Scope.CREATOR);
                    break;
                case 11:
                    strM34147q7 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 12:
                    strM34147q8 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new GoogleSignInAccount(strM34147q, strM34147q2, strM34147q3, strM34147q4, uri, strM34147q5, jM34123H, strM34147q6, arrayListM34151u, strM34147q7, strM34147q8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new GoogleSignInAccount[i11];
    }
}
