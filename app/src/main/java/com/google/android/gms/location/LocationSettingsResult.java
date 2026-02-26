package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3545j;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements InterfaceC8914h {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new C3545j();

    /* renamed from: a */
    public final Status f31345a;

    /* renamed from: b */
    public final LocationSettingsStates f31346b;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f31345a = status;
        this.f31346b = locationSettingsStates;
    }

    @Override // com.google.android.gms.common.api.InterfaceC8914h
    public Status getStatus() {
        return this.f31345a;
    }

    /* renamed from: i */
    public LocationSettingsStates m36659i() {
        return this.f31346b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, getStatus(), i11, false);
        AbstractC14106a.m49851t(parcel, 2, m36659i(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
