package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzol extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzol> CREATOR = new C10599od();

    /* renamed from: a */
    public final long f32559a;

    /* renamed from: b */
    public byte[] f32560b;

    /* renamed from: c */
    public final String f32561c;

    /* renamed from: d */
    public final Bundle f32562d;

    /* renamed from: e */
    public final int f32563e;

    /* renamed from: f */
    public final long f32564f;

    /* renamed from: g */
    public String f32565g;

    public zzol(long j11, byte[] bArr, String str, Bundle bundle, int i11, long j12, String str2) {
        this.f32559a = j11;
        this.f32560b = bArr;
        this.f32561c = str;
        this.f32562d = bundle;
        this.f32563e = i11;
        this.f32564f = j12;
        this.f32565g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        long j11 = this.f32559a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, j11);
        AbstractC14106a.m49837f(parcel, 2, this.f32560b, false);
        AbstractC14106a.m49853v(parcel, 3, this.f32561c, false);
        AbstractC14106a.m49836e(parcel, 4, this.f32562d, false);
        AbstractC14106a.m49844m(parcel, 5, this.f32563e);
        AbstractC14106a.m49848q(parcel, 6, this.f32564f);
        AbstractC14106a.m49853v(parcel, 7, this.f32565g, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
