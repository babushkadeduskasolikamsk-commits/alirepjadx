package p691vz;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: vz.c */
/* loaded from: classes5.dex */
public final class C22601c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        PendingIntent pendingIntent = null;
        Bundle bundleM34136f = null;
        byte[] bArrM34137g = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                pendingIntent = (PendingIntent) SafeParcelReader.m34146p(parcel, iM34119D, PendingIntent.CREATOR);
            } else if (iM34153w == 3) {
                iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 4) {
                bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
            } else if (iM34153w == 5) {
                bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
            } else if (iM34153w != 1000) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ProxyResponse(iM34121F, iM34121F2, pendingIntent, iM34121F3, bundleM34136f, bArrM34137g);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ProxyResponse[i11];
    }
}
