package p726wz;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: wz.f */
/* loaded from: classes5.dex */
public final class C22850f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        Account account = null;
        String strM34147q = null;
        String strM34147q2 = null;
        ArrayList arrayListM34151u2 = null;
        String strM34147q3 = null;
        int iM34121F = 0;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        boolean zM34154x3 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.m34146p(parcel, iM34119D, Account.CREATOR);
                    break;
                case 4:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 9:
                    arrayListM34151u2 = SafeParcelReader.m34151u(parcel, iM34119D, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new GoogleSignInOptions(iM34121F, arrayListM34151u, account, zM34154x, zM34154x2, zM34154x3, strM34147q, strM34147q2, arrayListM34151u2, strM34147q3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new GoogleSignInOptions[i11];
    }
}
