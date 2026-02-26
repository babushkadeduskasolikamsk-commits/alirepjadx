package com.google.android.gms.common;

import a00.AbstractC0022h0;
import a00.AbstractC0028n;
import a00.C0010b0;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new C0010b0();

    /* renamed from: a */
    public final boolean f28369a;

    /* renamed from: b */
    public final String f28370b;

    /* renamed from: c */
    public final int f28371c;

    /* renamed from: d */
    public final int f28372d;

    /* renamed from: e */
    public final long f28373e;

    public zzr(boolean z11, String str, int i11, int i12, long j11) {
        this.f28369a = z11;
        this.f28370b = str;
        this.f28371c = AbstractC0022h0.m72a(i11) - 1;
        this.f28372d = AbstractC0028n.m76a(i12) - 1;
        this.f28373e = j11;
    }

    /* renamed from: d0 */
    public final int m34201d0() {
        return AbstractC0028n.m76a(this.f28372d);
    }

    /* renamed from: i */
    public final String m34202i() {
        return this.f28370b;
    }

    /* renamed from: k */
    public final long m34203k() {
        return this.f28373e;
    }

    /* renamed from: t */
    public final int m34204t() {
        return AbstractC0022h0.m72a(this.f28371c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, this.f28369a);
        AbstractC14106a.m49853v(parcel, 2, this.f28370b, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28371c);
        AbstractC14106a.m49844m(parcel, 4, this.f28372d);
        AbstractC14106a.m49848q(parcel, 5, this.f28373e);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public final boolean zza() {
        return this.f28369a;
    }
}
