package c10;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.SleepClassifyEvent;

/* renamed from: c10.n */
/* loaded from: classes5.dex */
public final class C3553n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        int iM34121F4 = 0;
        int iM34121F5 = 0;
        int iM34121F6 = 0;
        int iM34121F7 = 0;
        boolean zM34154x = false;
        int iM34121F8 = 0;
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
                    iM34121F4 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 5:
                    iM34121F5 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 6:
                    iM34121F6 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 7:
                    iM34121F7 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 8:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 9:
                    iM34121F8 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new SleepClassifyEvent(iM34121F, iM34121F2, iM34121F3, iM34121F4, iM34121F5, iM34121F6, iM34121F7, zM34154x, iM34121F8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new SleepClassifyEvent[i11];
    }
}
