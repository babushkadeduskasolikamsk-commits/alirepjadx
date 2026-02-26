package p501pz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.AccountChangeEvent;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: pz.d */
/* loaded from: classes5.dex */
public final class C20306d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        int iM34121F = 0;
        ArrayList arrayListM34151u = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w != 2) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, AccountChangeEvent.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new AccountChangeEventsResponse(iM34121F, arrayListM34151u);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new AccountChangeEventsResponse[i11];
    }
}
