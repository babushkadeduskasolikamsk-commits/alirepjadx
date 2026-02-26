package p594rz;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* renamed from: rz.d */
/* loaded from: classes5.dex */
public final class C21322d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        HashSet hashSet = new HashSet();
        String str = null;
        byte[] bArr = null;
        PendingIntent pendingIntent = null;
        DeviceMetaData deviceMetaData = null;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    int iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    hashSet.add(1);
                    i11 = iM34121F;
                    break;
                case 2:
                    String strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    hashSet.add(2);
                    str = strM34147q;
                    break;
                case 3:
                    int iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    hashSet.add(3);
                    i12 = iM34121F2;
                    break;
                case 4:
                    byte[] bArrM34137g = SafeParcelReader.m34137g(parcel, iM34119D);
                    hashSet.add(4);
                    bArr = bArrM34137g;
                    break;
                case 5:
                    PendingIntent pendingIntent2 = (PendingIntent) SafeParcelReader.m34146p(parcel, iM34119D, PendingIntent.CREATOR);
                    hashSet.add(5);
                    pendingIntent = pendingIntent2;
                    break;
                case 6:
                    DeviceMetaData deviceMetaData2 = (DeviceMetaData) SafeParcelReader.m34146p(parcel, iM34119D, DeviceMetaData.CREATOR);
                    hashSet.add(6);
                    deviceMetaData = deviceMetaData2;
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        if (parcel.dataPosition() == iM34128M) {
            return new zzw(hashSet, i11, str, i12, bArr, pendingIntent, deviceMetaData);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iM34128M, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzw[i11];
    }
}
