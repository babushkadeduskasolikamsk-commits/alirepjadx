package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;

/* renamed from: s00.m */
/* loaded from: classes5.dex */
public final class C21352m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        byte[] bArrM34137g = null;
        String strM34147q = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 2) {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w == 3) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w == 4) {
                strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w != 5) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new PublicKeyCredentialUserEntity(bArrM34137g, strM34147q, strM34147q2, strM34147q3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new PublicKeyCredentialUserEntity[i11];
    }
}
