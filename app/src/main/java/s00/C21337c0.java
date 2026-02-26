package s00;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;

/* renamed from: s00.c0 */
/* loaded from: classes5.dex */
public final class C21337c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = null;
        Uri uri = null;
        byte[] bArrM34137g = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 2) {
                publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) SafeParcelReader.m34146p(parcel, iM34119D, PublicKeyCredentialRequestOptions.CREATOR);
            } else if (iM34153w == 3) {
                uri = (Uri) SafeParcelReader.m34146p(parcel, iM34119D, Uri.CREATOR);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new BrowserPublicKeyCredentialRequestOptions(publicKeyCredentialRequestOptions, uri, bArrM34137g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new BrowserPublicKeyCredentialRequestOptions[i11];
    }
}
