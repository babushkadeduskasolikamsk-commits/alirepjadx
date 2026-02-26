package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzg extends AbstractSafeParcelable implements InterfaceC8914h {

    /* renamed from: a */
    public final Status f28930a;

    /* renamed from: b */
    public static final zzg f28929b = new zzg(Status.f28133f);
    public static final Parcelable.Creator<zzg> CREATOR = new C9191p0();

    public zzg(Status status) {
        this.f28930a = status;
    }

    @Override // com.google.android.gms.common.api.InterfaceC8914h
    public final Status getStatus() {
        return this.f28930a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, this.f28930a, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
