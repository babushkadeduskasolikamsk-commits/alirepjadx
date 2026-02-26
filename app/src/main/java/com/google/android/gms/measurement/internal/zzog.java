package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzog extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzog> CREATOR = new C10535kd();

    /* renamed from: a */
    public final String f32556a;

    /* renamed from: b */
    public final long f32557b;

    /* renamed from: c */
    public final int f32558c;

    public zzog(String str, long j11, int i11) {
        this.f32556a = str;
        this.f32557b = j11;
        this.f32558c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f32556a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, str, false);
        AbstractC14106a.m49848q(parcel, 2, this.f32557b);
        AbstractC14106a.m49844m(parcel, 3, this.f32558c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
