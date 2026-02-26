package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.measurement.internal.pd */
/* loaded from: classes5.dex */
public final class C10615pd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        ArrayList arrayListM34142l = null;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            if (SafeParcelReader.m34153w(iM34119D) != 1) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                arrayListM34142l = SafeParcelReader.m34142l(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new zzon(arrayListM34142l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzon[i11];
    }
}
