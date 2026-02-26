package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zav;
import e00.AbstractC14106a;
import g10.C14687i;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new C14687i();

    /* renamed from: a */
    public final int f32614a;

    /* renamed from: b */
    public final ConnectionResult f32615b;

    /* renamed from: c */
    public final zav f32616c;

    public zak(int i11, ConnectionResult connectionResult, zav zavVar) {
        this.f32614a = i11;
        this.f32615b = connectionResult;
        this.f32616c = zavVar;
    }

    /* renamed from: i */
    public final ConnectionResult m37714i() {
        return this.f32615b;
    }

    /* renamed from: k */
    public final zav m37715k() {
        return this.f32616c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f32614a);
        AbstractC14106a.m49851t(parcel, 2, this.f32615b, i11, false);
        AbstractC14106a.m49851t(parcel, 3, this.f32616c, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
