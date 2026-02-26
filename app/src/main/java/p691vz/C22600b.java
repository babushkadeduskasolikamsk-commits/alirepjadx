package p691vz;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: vz.b */
/* loaded from: classes5.dex */
public final class C22600b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        byte[] bArrM34137g = null;
        Bundle bundleM34136f = null;
        long jM34123H = 0;
        int iM34121F = 0;
        int iM34121F2 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
            } else if (iM34153w == 2) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 3) {
                jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
            } else if (iM34153w == 4) {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w == 5) {
                bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
            } else if (iM34153w != 1000) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ProxyRequest(iM34121F, strM34147q, iM34121F2, jM34123H, bArrM34137g, bundleM34136f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ProxyRequest[i11];
    }
}
