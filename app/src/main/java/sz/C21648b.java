package sz;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.IdToken;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: sz.b */
/* loaded from: classes5.dex */
public final class C21648b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        Uri uri = null;
        ArrayList arrayListM34151u = null;
        String strM34147q3 = null;
        String strM34147q4 = null;
        String strM34147q5 = null;
        String strM34147q6 = null;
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
                    uri = (Uri) SafeParcelReader.m34146p(parcel, iM34119D, Uri.CREATOR);
                    break;
                case 4:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, IdToken.CREATOR);
                    break;
                case 5:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q4 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                case 8:
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
                case 9:
                    strM34147q5 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 10:
                    strM34147q6 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new Credential(strM34147q, strM34147q2, uri, arrayListM34151u, strM34147q3, strM34147q4, strM34147q5, strM34147q6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new Credential[i11];
    }
}
