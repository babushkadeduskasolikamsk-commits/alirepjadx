package p501pz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.AccountChangeEvent;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: pz.b */
/* loaded from: classes5.dex */
public final class C20304b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        long jM34123H = 0;
        String strM34147q = null;
        String strM34147q2 = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 3:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 4:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 5:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new AccountChangeEvent(iM34121F, jM34123H, strM34147q, iM34121F2, iM34121F3, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new AccountChangeEvent[i11];
    }
}
