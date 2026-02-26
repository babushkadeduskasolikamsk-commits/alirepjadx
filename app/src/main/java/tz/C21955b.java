package tz;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: tz.b */
/* loaded from: classes5.dex */
public final class C21955b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        ArrayList arrayListM34149s = null;
        GoogleSignInAccount googleSignInAccount = null;
        PendingIntent pendingIntent = null;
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
                    arrayListM34149s = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 5:
                    googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.m34146p(parcel, iM34119D, GoogleSignInAccount.CREATOR);
                    break;
                case 6:
                    pendingIntent = (PendingIntent) SafeParcelReader.m34146p(parcel, iM34119D, PendingIntent.CREATOR);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new AuthorizationResult(strM34147q, strM34147q2, strM34147q3, arrayListM34149s, googleSignInAccount, pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new AuthorizationResult[i11];
    }
}
