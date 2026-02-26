package c10;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.ActivityTransitionEvent;
import com.google.android.gms.location.ActivityTransitionResult;
import java.util.ArrayList;

/* renamed from: c10.y */
/* loaded from: classes5.dex */
public final class C3567y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34151u = null;
        Bundle bundleM34136f = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, ActivityTransitionEvent.CREATOR);
            } else if (iM34153w != 2) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new ActivityTransitionResult(arrayListM34151u, bundleM34136f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ActivityTransitionResult[i11];
    }
}
