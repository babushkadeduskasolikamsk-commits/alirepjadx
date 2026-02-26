package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import java.util.ArrayList;

/* renamed from: s00.i */
/* loaded from: classes5.dex */
public final class C21348i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        byte[] bArrM34137g = null;
        ArrayList arrayListM34151u = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 2) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w == 3) {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, Transport.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new PublicKeyCredentialDescriptor(strM34147q, bArrM34137g, arrayListM34151u);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new PublicKeyCredentialDescriptor[i11];
    }
}
