package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzao extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzao> CREATOR = new C10553m();

    /* renamed from: a */
    public final Bundle f32550a;

    public zzao(Bundle bundle) {
        this.f32550a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        Bundle bundle = this.f32550a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49836e(parcel, 1, bundle, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
