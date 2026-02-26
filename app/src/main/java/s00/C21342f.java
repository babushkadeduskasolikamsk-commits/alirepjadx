package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.zzai;

/* renamed from: s00.f */
/* loaded from: classes5.dex */
public final class C21342f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        byte[][] bArrM34138h = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            if (SafeParcelReader.m34153w(iM34119D) != 1) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                bArrM34138h = SafeParcelReader.m34138h(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzai(bArrM34138h);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzai[i11];
    }
}
