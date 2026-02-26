package u00;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.identity.intents.UserAddressRequest;
import com.google.android.gms.identity.intents.model.CountrySpecification;
import java.util.ArrayList;

/* renamed from: u00.a */
/* loaded from: classes5.dex */
public final class C21968a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            if (SafeParcelReader.m34153w(iM34119D) != 2) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, CountrySpecification.CREATOR);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new UserAddressRequest(arrayListM34151u);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new UserAddressRequest[i11];
    }
}
