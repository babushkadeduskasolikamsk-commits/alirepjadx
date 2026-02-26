package p594rz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: rz.b */
/* loaded from: classes5.dex */
public final class C21320b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34149s = null;
        ArrayList arrayListM34149s2 = null;
        ArrayList arrayListM34149s3 = null;
        ArrayList arrayListM34149s4 = null;
        ArrayList arrayListM34149s5 = null;
        int iM34121F = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    arrayListM34149s = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 3:
                    arrayListM34149s2 = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 4:
                    arrayListM34149s3 = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 5:
                    arrayListM34149s4 = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                case 6:
                    arrayListM34149s5 = SafeParcelReader.m34149s(parcel, iM34119D);
                    break;
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzs(iM34121F, arrayListM34149s, arrayListM34149s2, arrayListM34149s3, arrayListM34149s4, arrayListM34149s5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzs[i11];
    }
}
