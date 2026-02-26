package tz;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: tz.a */
/* loaded from: classes5.dex */
public final class C21954a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        String strM34147q = null;
        Account account = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        boolean zM34154x3 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, Scope.CREATOR);
                    break;
                case 2:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 3:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 4:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 5:
                    account = (Account) SafeParcelReader.m34146p(parcel, iM34119D, Account.CREATOR);
                    break;
                case 6:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new AuthorizationRequest(arrayListM34151u, strM34147q, zM34154x, zM34154x2, account, strM34147q2, strM34147q3, zM34154x3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new AuthorizationRequest[i11];
    }
}
