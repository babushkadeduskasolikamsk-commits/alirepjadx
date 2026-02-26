package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new C10457g();

    /* renamed from: a */
    public final long f32536a;

    /* renamed from: b */
    public final int f32537b;

    /* renamed from: c */
    public final long f32538c;

    public zzaf(long j11, int i11, long j12) {
        this.f32536a = j11;
        this.f32537b = i11;
        this.f32538c = j12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        long j11 = this.f32536a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, j11);
        AbstractC14106a.m49844m(parcel, 2, this.f32537b);
        AbstractC14106a.m49848q(parcel, 3, this.f32538c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
