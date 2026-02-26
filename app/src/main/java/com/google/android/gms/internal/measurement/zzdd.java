package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = new C9315g2();

    /* renamed from: a */
    public final long f29494a;

    /* renamed from: b */
    public final long f29495b;

    /* renamed from: c */
    public final boolean f29496c;

    /* renamed from: d */
    public final Bundle f29497d;

    /* renamed from: e */
    public final String f29498e;

    public zzdd(long j11, long j12, boolean z11, Bundle bundle, String str) {
        this.f29494a = j11;
        this.f29495b = j12;
        this.f29496c = z11;
        this.f29497d = bundle;
        this.f29498e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        long j11 = this.f29494a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, j11);
        AbstractC14106a.m49848q(parcel, 2, this.f29495b);
        AbstractC14106a.m49834c(parcel, 3, this.f29496c);
        AbstractC14106a.m49836e(parcel, 7, this.f29497d, false);
        AbstractC14106a.m49853v(parcel, 8, this.f29498e, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
