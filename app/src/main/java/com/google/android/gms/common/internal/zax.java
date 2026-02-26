package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13911m0;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new C13911m0();

    /* renamed from: a */
    public final int f28282a;

    /* renamed from: b */
    public final int f28283b;

    /* renamed from: c */
    public final int f28284c;

    /* renamed from: d */
    public final Scope[] f28285d;

    public zax(int i11, int i12, int i13, Scope[] scopeArr) {
        this.f28282a = i11;
        this.f28283b = i12;
        this.f28284c = i13;
        this.f28285d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28282a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49844m(parcel, 2, this.f28283b);
        AbstractC14106a.m49844m(parcel, 3, this.f28284c);
        AbstractC14106a.m49856y(parcel, 4, this.f28285d, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
