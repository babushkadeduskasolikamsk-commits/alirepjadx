package a00;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.zzp;

/* renamed from: a00.a0 */
/* loaded from: classes5.dex */
public final class C0008a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        IBinder iBinderM34120E = null;
        boolean zM34154x = false;
        boolean zM34154x2 = false;
        boolean zM34154x3 = false;
        boolean zM34154x4 = false;
        boolean zM34154x5 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 2:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 3:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 4:
                    iBinderM34120E = SafeParcelReader.m34120E(parcel, iM34119D);
                    break;
                case 5:
                    zM34154x3 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 6:
                    zM34154x4 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 7:
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
                case 8:
                    zM34154x5 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzp(strM34147q, zM34154x, zM34154x2, iBinderM34120E, zM34154x3, zM34154x4, zM34154x5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzp[i11];
    }
}
