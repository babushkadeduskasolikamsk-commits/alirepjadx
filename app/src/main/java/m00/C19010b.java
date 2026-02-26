package m00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.stats.WakeLockEvent;
import java.util.ArrayList;

/* renamed from: m00.b */
/* loaded from: classes5.dex */
public final class C19010b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String strM34147q = null;
        ArrayList arrayListM34149s = null;
        String strM34147q2 = null;
        String strM34147q3 = null;
        String strM34147q4 = null;
        String strM34147q5 = null;
        long jM34123H = 0;
        long jM34123H2 = 0;
        long jM34123H3 = 0;
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        int iM34121F4 = 0;
        float fM34117B = 0.0f;
        boolean zM34154x = false;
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
                case 7:
                case 9:
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 6:
                    arrayListM34149s = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 8:
                    jM34123H2 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 10:
                    strM34147q3 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 11:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 12:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 13:
                    strM34147q4 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 14:
                    iM34121F4 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 15:
                    fM34117B = SafeParcelReader.m34117B(parcel, iM34119D);
                    break;
                case 16:
                    jM34123H3 = SafeParcelReader.m34123H(parcel, iM34119D);
                    break;
                case 17:
                    strM34147q5 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 18:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new WakeLockEvent(iM34121F, jM34123H, iM34121F2, strM34147q, iM34121F3, arrayListM34149s, strM34147q2, jM34123H2, iM34121F4, strM34147q3, strM34147q4, fM34117B, jM34123H3, strM34147q5, zM34154x);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new WakeLockEvent[i11];
    }
}
