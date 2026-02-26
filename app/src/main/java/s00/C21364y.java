package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;

/* renamed from: s00.y */
/* loaded from: classes5.dex */
public final class C21364y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        byte[] bArrM34137g = null;
        byte[] bArrM34137g2 = null;
        byte[] bArrM34137g3 = null;
        String[] strArrM34148r = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 2) {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w == 3) {
                bArrM34137g2 = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w == 4) {
                bArrM34137g3 = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w != 5) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strArrM34148r = SafeParcelReader.m34148r(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new AuthenticatorAttestationResponse(bArrM34137g, bArrM34137g2, bArrM34137g3, strArrM34148r);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new AuthenticatorAttestationResponse[i11];
    }
}
