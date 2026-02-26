package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;

/* renamed from: s00.r */
/* loaded from: classes5.dex */
public final class C21357r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        int iM34121F = 0;
        short sM34125J = 0;
        short sM34125J2 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 2) {
                sM34125J = SafeParcelReader.m34125J(parcel, iM34119D);
            } else if (iM34153w != 3) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                sM34125J2 = SafeParcelReader.m34125J(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new UvmEntry(iM34121F, sM34125J, sM34125J2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new UvmEntry[i11];
    }
}
