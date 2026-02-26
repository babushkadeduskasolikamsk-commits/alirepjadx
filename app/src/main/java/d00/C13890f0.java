package d00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: d00.f0 */
/* loaded from: classes5.dex */
public final class C13890f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        String strM34147q2 = null;
        long jM34123H = 0;
        long jM34123H2 = 0;
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        int iM34121F4 = 0;
        int iM34121F5 = -1;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 3:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 4:
                    jM34123H = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 5:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 6:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 7:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 8:
                    iM34121F4 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 9:
                    iM34121F5 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new MethodInvocation(iM34121F, iM34121F2, iM34121F3, jM34123H, jM34123H2, strM34147q, strM34147q2, iM34121F4, iM34121F5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new MethodInvocation[i11];
    }
}
