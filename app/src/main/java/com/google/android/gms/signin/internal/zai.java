package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zat;
import e00.AbstractC14106a;
import g10.C14686h;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new C14686h();

    /* renamed from: a */
    public final int f32612a;

    /* renamed from: b */
    public final zat f32613b;

    public zai(int i11, zat zatVar) {
        this.f32612a = i11;
        this.f32613b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f32612a);
        AbstractC14106a.m49851t(parcel, 2, this.f32613b, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
