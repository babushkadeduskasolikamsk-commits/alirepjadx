package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import java.util.ArrayList;

/* renamed from: s00.g */
/* loaded from: classes5.dex */
public final class C21344g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
        byte[] bArrM34137g = null;
        ArrayList arrayListM34151u = null;
        Double dM34116A = null;
        ArrayList arrayListM34151u2 = null;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
        Integer numM34122G = null;
        TokenBinding tokenBinding = null;
        String strM34147q = null;
        AuthenticationExtensions authenticationExtensions = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) SafeParcelReader.m34146p(parcel, iM34119D, PublicKeyCredentialRpEntity.CREATOR);
                    break;
                case 3:
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) SafeParcelReader.m34146p(parcel, iM34119D, PublicKeyCredentialUserEntity.CREATOR);
                    break;
                case 4:
                    bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
                    break;
                case 5:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, PublicKeyCredentialParameters.CREATOR);
                    break;
                case 6:
                    dM34116A = SafeParcelReader.m34116A(parcel, iM34119D);
                    break;
                case 7:
                    arrayListM34151u2 = SafeParcelReader.m34151u(parcel, iM34119D, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 8:
                    authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) SafeParcelReader.m34146p(parcel, iM34119D, AuthenticatorSelectionCriteria.CREATOR);
                    break;
                case 9:
                    numM34122G = SafeParcelReader.m34122G(parcel, iM34119D);
                    break;
                case 10:
                    tokenBinding = (TokenBinding) SafeParcelReader.m34146p(parcel, iM34119D, TokenBinding.CREATOR);
                    break;
                case 11:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 12:
                    authenticationExtensions = (AuthenticationExtensions) SafeParcelReader.m34146p(parcel, iM34119D, AuthenticationExtensions.CREATOR);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArrM34137g, arrayListM34151u, dM34116A, arrayListM34151u2, authenticatorSelectionCriteria, numM34122G, tokenBinding, strM34147q, authenticationExtensions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new PublicKeyCredentialCreationOptions[i11];
    }
}
