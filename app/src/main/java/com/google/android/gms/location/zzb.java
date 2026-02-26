package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import c10.C3561s;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@ShowFirstParty
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new C3561s();

    /* renamed from: a */
    public final long f31377a;

    /* renamed from: b */
    public final boolean f31378b;

    /* renamed from: c */
    public final WorkSource f31379c;

    /* renamed from: d */
    public final String f31380d;

    /* renamed from: e */
    public final int[] f31381e;

    /* renamed from: f */
    public final boolean f31382f;

    /* renamed from: g */
    public final String f31383g;

    /* renamed from: h */
    public final long f31384h;

    /* renamed from: i */
    public String f31385i;

    public zzb(long j11, boolean z11, WorkSource workSource, String str, int[] iArr, boolean z12, String str2, long j12, String str3) {
        this.f31377a = j11;
        this.f31378b = z11;
        this.f31379c = workSource;
        this.f31380d = str;
        this.f31381e = iArr;
        this.f31382f = z12;
        this.f31383g = str2;
        this.f31384h = j12;
        this.f31385i = str3;
    }

    /* renamed from: i */
    public final zzb m36673i(String str) {
        this.f31385i = str;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, this.f31377a);
        AbstractC14106a.m49834c(parcel, 2, this.f31378b);
        AbstractC14106a.m49851t(parcel, 3, this.f31379c, i11, false);
        AbstractC14106a.m49853v(parcel, 4, this.f31380d, false);
        AbstractC14106a.m49845n(parcel, 5, this.f31381e, false);
        AbstractC14106a.m49834c(parcel, 6, this.f31382f);
        AbstractC14106a.m49853v(parcel, 7, this.f31383g, false);
        AbstractC14106a.m49848q(parcel, 8, this.f31384h);
        AbstractC14106a.m49853v(parcel, 9, this.f31385i, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
