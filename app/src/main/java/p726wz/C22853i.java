package p726wz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: wz.i */
/* loaded from: classes5.dex */
public final class C22853i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strM34147q2 = "";
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 4) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w == 7) {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.m34146p(parcel, iM34119D, GoogleSignInAccount.CREATOR);
            } else if (iM34153w != 8) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new SignInAccount(strM34147q, googleSignInAccount, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new SignInAccount[i11];
    }
}
