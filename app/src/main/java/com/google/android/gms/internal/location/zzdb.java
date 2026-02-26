package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import c10.InterfaceC3542h0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzdb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdb> CREATOR = new C9161a0();

    /* renamed from: a */
    public final int f28906a;

    /* renamed from: b */
    public final IBinder f28907b;

    /* renamed from: c */
    public final IBinder f28908c;

    /* renamed from: d */
    public final PendingIntent f28909d;

    /* renamed from: e */
    public final String f28910e;

    /* renamed from: f */
    public final String f28911f;

    public zzdb(int i11, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str, String str2) {
        this.f28906a = i11;
        this.f28907b = iBinder;
        this.f28908c = iBinder2;
        this.f28909d = pendingIntent;
        this.f28910e = Build.VERSION.SDK_INT >= 30 ? null : str;
        this.f28911f = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.os.IBinder, c10.h0] */
    /* renamed from: i */
    public static zzdb m34698i(IInterface iInterface, InterfaceC3542h0 interfaceC3542h0, String str, String str2) {
        if (iInterface == null) {
            iInterface = null;
        }
        return new zzdb(2, iInterface, interfaceC3542h0, null, null, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28906a);
        AbstractC14106a.m49843l(parcel, 2, this.f28907b, false);
        AbstractC14106a.m49843l(parcel, 3, this.f28908c, false);
        AbstractC14106a.m49851t(parcel, 4, this.f28909d, i11, false);
        AbstractC14106a.m49853v(parcel, 5, this.f28910e, false);
        AbstractC14106a.m49853v(parcel, 6, this.f28911f, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
