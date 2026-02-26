package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.InterfaceC8929b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.C13908l0;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new C13908l0();

    /* renamed from: a */
    public final int f28277a;

    /* renamed from: b */
    public final IBinder f28278b;

    /* renamed from: c */
    public final ConnectionResult f28279c;

    /* renamed from: d */
    public final boolean f28280d;

    /* renamed from: e */
    public final boolean f28281e;

    public zav(int i11, IBinder iBinder, ConnectionResult connectionResult, boolean z11, boolean z12) {
        this.f28277a = i11;
        this.f28278b = iBinder;
        this.f28279c = connectionResult;
        this.f28280d = z11;
        this.f28281e = z12;
    }

    /* renamed from: d0 */
    public final boolean m34157d0() {
        return this.f28281e;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        return this.f28279c.equals(zavVar.f28279c) && AbstractC13904k.m49313a(m34158i(), zavVar.m34158i());
    }

    /* renamed from: i */
    public final InterfaceC8929b m34158i() {
        IBinder iBinder = this.f28278b;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC8929b.a.m34115B2(iBinder);
    }

    /* renamed from: k */
    public final ConnectionResult m34159k() {
        return this.f28279c;
    }

    /* renamed from: t */
    public final boolean m34160t() {
        return this.f28280d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28277a);
        AbstractC14106a.m49843l(parcel, 2, this.f28278b, false);
        AbstractC14106a.m49851t(parcel, 3, this.f28279c, i11, false);
        AbstractC14106a.m49834c(parcel, 4, this.f28280d);
        AbstractC14106a.m49834c(parcel, 5, this.f28281e);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
