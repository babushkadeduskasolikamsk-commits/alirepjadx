package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails;

/* renamed from: s00.h0 */
/* loaded from: classes5.dex */
public final class C21347h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        byte[] bArrM34137g = null;
        byte[] bArrM34137g2 = null;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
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
                    bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
                    break;
                case 4:
                    bArrM34137g2 = SafeParcelReader.m34137g(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new FidoCredentialDetails(strM34147q, strM34147q2, bArrM34137g, bArrM34137g2, zM34154x, zM34154x2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new FidoCredentialDetails[i11];
    }
}
