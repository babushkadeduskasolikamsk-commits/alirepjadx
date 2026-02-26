package d00;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.zat;

/* renamed from: d00.k0 */
/* loaded from: classes5.dex */
public final class C13905k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                account = (Account) SafeParcelReader.m34146p(parcel, iM34119D, Account.CREATOR);
            } else if (iM34153w == 3) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.m34146p(parcel, iM34119D, GoogleSignInAccount.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zat(iM34121F, account, iM34121F2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zat[i11];
    }
}
