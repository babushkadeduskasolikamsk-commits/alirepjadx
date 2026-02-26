package s00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.UvmEntries;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;
import java.util.ArrayList;

/* renamed from: s00.q */
/* loaded from: classes5.dex */
public final class C21356q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            if (SafeParcelReader.m34153w(iM34119D) != 1) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, UvmEntry.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new UvmEntries(arrayListM34151u);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new UvmEntries[i11];
    }
}
