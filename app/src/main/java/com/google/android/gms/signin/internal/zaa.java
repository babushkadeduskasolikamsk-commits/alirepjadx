package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import g10.C14680b;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zaa extends AbstractSafeParcelable implements InterfaceC8914h {
    public static final Parcelable.Creator<zaa> CREATOR = new C14680b();

    /* renamed from: a */
    public final int f32607a;

    /* renamed from: b */
    public int f32608b;

    /* renamed from: c */
    public Intent f32609c;

    public zaa() {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.InterfaceC8914h
    public final Status getStatus() {
        return this.f32608b == 0 ? Status.f28133f : Status.f28137j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f32607a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49844m(parcel, 2, this.f32608b);
        AbstractC14106a.m49851t(parcel, 3, this.f32609c, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zaa(int i11, int i12, Intent intent) {
        this.f32607a = i11;
        this.f32608b = i12;
        this.f32609c = intent;
    }
}
