package t00;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.RegisteredKey;
import java.util.ArrayList;

/* renamed from: t00.f */
/* loaded from: classes5.dex */
public final class C21663f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        Integer numM34122G = null;
        Double dM34116A = null;
        Uri uri = null;
        ArrayList arrayListM34151u = null;
        ArrayList arrayListM34151u2 = null;
        ChannelIdValue channelIdValue = null;
        String strM34147q = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 2:
                    numM34122G = SafeParcelReader.m34122G(parcel, iM34119D);
                    break;
                case 3:
                    dM34116A = SafeParcelReader.m34116A(parcel, iM34119D);
                    break;
                case 4:
                    uri = (Uri) SafeParcelReader.m34146p(parcel, iM34119D, Uri.CREATOR);
                    break;
                case 5:
                    arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, RegisterRequest.CREATOR);
                    break;
                case 6:
                    arrayListM34151u2 = SafeParcelReader.m34151u(parcel, iM34119D, RegisteredKey.CREATOR);
                    break;
                case 7:
                    channelIdValue = (ChannelIdValue) SafeParcelReader.m34146p(parcel, iM34119D, ChannelIdValue.CREATOR);
                    break;
                case 8:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new RegisterRequestParams(numM34122G, dM34116A, uri, arrayListM34151u, arrayListM34151u2, channelIdValue, strM34147q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new RegisterRequestParams[i11];
    }
}
