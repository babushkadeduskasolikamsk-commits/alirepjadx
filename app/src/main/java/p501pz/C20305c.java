package p501pz;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: pz.c */
/* loaded from: classes5.dex */
public final class C20305c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        int iM34121F = 0;
        String strM34147q = null;
        Account account = null;
        int iM34121F2 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 3) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                account = (Account) SafeParcelReader.m34146p(parcel, iM34119D, Account.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new AccountChangeEventsRequest(iM34121F, iM34121F2, strM34147q, account);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new AccountChangeEventsRequest[i11];
    }
}
