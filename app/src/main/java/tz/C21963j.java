package tz;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;

/* renamed from: tz.j */
/* loaded from: classes5.dex */
public final class C21963j implements Parcelable.Creator {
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
        String strM34147q7 = null;
        PublicKeyCredential publicKeyCredential = null;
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
                    uri = (Uri) SafeParcelReader.m34146p(parcel, iM34119D, Uri.CREATOR);
                    break;
                case 6:
                    strM34147q5 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q6 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    strM34147q7 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 9:
                    publicKeyCredential = (PublicKeyCredential) SafeParcelReader.m34146p(parcel, iM34119D, PublicKeyCredential.CREATOR);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new SignInCredential(strM34147q, strM34147q2, strM34147q3, strM34147q4, uri, strM34147q5, strM34147q6, strM34147q7, publicKeyCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new SignInCredential[i11];
    }
}
