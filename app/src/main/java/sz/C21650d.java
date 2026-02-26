package sz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.CredentialRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: sz.d */
/* loaded from: classes5.dex */
public final class C21650d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String[] strArrM34148r = null;
        CredentialPickerConfig credentialPickerConfig = null;
        CredentialPickerConfig credentialPickerConfig2 = null;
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
                        zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 2:
                        strArrM34148r = SafeParcelReader.m34148r(parcel, iM34119D);
                        break;
                    case 3:
                        credentialPickerConfig = (CredentialPickerConfig) SafeParcelReader.m34146p(parcel, iM34119D, CredentialPickerConfig.CREATOR);
                        break;
                    case 4:
                        credentialPickerConfig2 = (CredentialPickerConfig) SafeParcelReader.m34146p(parcel, iM34119D, CredentialPickerConfig.CREATOR);
                        break;
                    case 5:
                        zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                        break;
                    case 6:
                        strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                        break;
                    case 7:
                        strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                        break;
                    case 8:
                        zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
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
        return new CredentialRequest(iM34121F, zM34154x, strArrM34148r, credentialPickerConfig, credentialPickerConfig2, zM34154x2, strM34147q, strM34147q2, zM34154x3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new CredentialRequest[i11];
    }
}
