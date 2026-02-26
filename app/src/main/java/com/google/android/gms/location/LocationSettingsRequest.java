package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3558p0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new C3558p0();

    /* renamed from: a */
    public final List f31342a;

    /* renamed from: b */
    public final boolean f31343b;

    /* renamed from: c */
    public final boolean f31344c;

    public LocationSettingsRequest(List list, boolean z11, boolean z12) {
        this.f31342a = list;
        this.f31343b = z11;
        this.f31344c = z12;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, Collections.unmodifiableList(this.f31342a), false);
        AbstractC14106a.m49834c(parcel, 2, this.f31343b);
        AbstractC14106a.m49834c(parcel, 3, this.f31344c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
