package sz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: sz.e */
/* loaded from: classes5.dex */
public final class C21651e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        CredentialPickerConfig credentialPickerConfig = null;
        String[] strArrM34148r = null;
        String strM34147q = null;
        String strM34147q2 = null;
        int iM34121F = 0;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        boolean zM34154x3 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w != 1000) {
                switch (iM34153w) {
                    case 1:
                        credentialPickerConfig = (CredentialPickerConfig) SafeParcelReader.m34146p(parcel, iM34119D, CredentialPickerConfig.CREATOR);
                        break;
                    case 2:
                        zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 3:
                        zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 4:
                        strArrM34148r = SafeParcelReader.m34148r(parcel, iM34119D);
                        break;
                    case 5:
                        zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 6:
                        strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                        break;
                    case 7:
                        strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                        break;
                    default:
                        SafeParcelReader.m34127L(parcel, iM34119D);
                        break;
                }
            } else {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new HintRequest(iM34121F, credentialPickerConfig, zM34154x, zM34154x2, strArrM34148r, zM34154x3, strM34147q, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new HintRequest[i11];
    }
}
