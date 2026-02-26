package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import c10.AbstractBinderC3540g0;
import c10.AbstractBinderC3546j0;
import c10.InterfaceC3542h0;
import c10.InterfaceC3548k0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public final class zzdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdf> CREATOR = new C9165c0();

    /* renamed from: a */
    public final int f28913a;

    /* renamed from: b */
    public final zzdd f28914b;

    /* renamed from: c */
    public final InterfaceC3548k0 f28915c;

    /* renamed from: d */
    public final InterfaceC3542h0 f28916d;

    /* renamed from: e */
    public final PendingIntent f28917e;

    /* renamed from: f */
    public final InterfaceC9197s0 f28918f;

    /* renamed from: g */
    public final String f28919g;

    public zzdf(int i11, zzdd zzddVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        this.f28913a = i11;
        this.f28914b = zzddVar;
        InterfaceC9197s0 c9193q0 = null;
        this.f28915c = iBinder != null ? AbstractBinderC3546j0.m15522B2(iBinder) : null;
        this.f28917e = pendingIntent;
        this.f28916d = iBinder2 != null ? AbstractBinderC3540g0.m15516B2(iBinder2) : null;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            c9193q0 = iInterfaceQueryLocalInterface instanceof InterfaceC9197s0 ? (InterfaceC9197s0) iInterfaceQueryLocalInterface : new C9193q0(iBinder3);
        }
        this.f28918f = c9193q0;
        this.f28919g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28913a);
        AbstractC14106a.m49851t(parcel, 2, this.f28914b, i11, false);
        InterfaceC3548k0 interfaceC3548k0 = this.f28915c;
        AbstractC14106a.m49843l(parcel, 3, interfaceC3548k0 == null ? null : interfaceC3548k0.asBinder(), false);
        AbstractC14106a.m49851t(parcel, 4, this.f28917e, i11, false);
        InterfaceC3542h0 interfaceC3542h0 = this.f28916d;
        AbstractC14106a.m49843l(parcel, 5, interfaceC3542h0 == null ? null : interfaceC3542h0.asBinder(), false);
        InterfaceC9197s0 interfaceC9197s0 = this.f28918f;
        AbstractC14106a.m49843l(parcel, 6, interfaceC9197s0 != null ? interfaceC9197s0.asBinder() : null, false);
        AbstractC14106a.m49853v(parcel, 8, this.f28919g, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
