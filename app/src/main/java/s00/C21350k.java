package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import java.util.ArrayList;

/* renamed from: s00.k */
/* loaded from: classes5.dex */
public final class C21350k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        byte[] bArrM34137g = null;
        Double dM34116A = null;
        String strM34147q = null;
        ArrayList arrayListM34151u = null;
        Integer numM34122G = null;
        TokenBinding tokenBinding = null;
        String strM34147q2 = null;
        AuthenticationExtensions authenticationExtensions = null;
        Long lM34124I = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
                    break;
                case 3:
                    dM34116A = SafeParcelReader.m34116A(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    numM34122G = SafeParcelReader.m34122G(parcel, iM34119D);
                    break;
                case 7:
                    tokenBinding = (TokenBinding) SafeParcelReader.m34146p(parcel, iM34119D, TokenBinding.CREATOR);
                    break;
                case 8:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 9:
                    authenticationExtensions = (AuthenticationExtensions) SafeParcelReader.m34146p(parcel, iM34119D, AuthenticationExtensions.CREATOR);
                    break;
                case 10:
                    lM34124I = SafeParcelReader.m34124I(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new PublicKeyCredentialRequestOptions(bArrM34137g, dM34116A, strM34147q, arrayListM34151u, numM34122G, tokenBinding, strM34147q2, authenticationExtensions, lM34124I);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new PublicKeyCredentialRequestOptions[i11];
    }
}
