package com.google.android.gms.common;

import a00.C0008a0;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import q00.BinderC20341b;
import q00.InterfaceC20340a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new C0008a0();

    /* renamed from: a */
    public final String f28362a;

    /* renamed from: b */
    public final boolean f28363b;

    /* renamed from: c */
    public final boolean f28364c;

    /* renamed from: d */
    public final Context f28365d;

    /* renamed from: e */
    public final boolean f28366e;

    /* renamed from: f */
    public final boolean f28367f;

    /* renamed from: g */
    public final boolean f28368g;

    public zzp(String str, boolean z11, boolean z12, IBinder iBinder, boolean z13, boolean z14, boolean z15) {
        this.f28362a = str;
        this.f28363b = z11;
        this.f28364c = z12;
        this.f28365d = (Context) BinderC20341b.m65072C2(InterfaceC20340a.a.m65071B2(iBinder));
        this.f28366e = z13;
        this.f28367f = z14;
        this.f28368g = z15;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, q00.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f28362a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, str, false);
        AbstractC14106a.m49834c(parcel, 2, this.f28363b);
        AbstractC14106a.m49834c(parcel, 3, this.f28364c);
        AbstractC14106a.m49843l(parcel, 4, BinderC20341b.m65073D2(this.f28365d), false);
        AbstractC14106a.m49834c(parcel, 5, this.f28366e);
        AbstractC14106a.m49834c(parcel, 6, this.f28367f);
        AbstractC14106a.m49834c(parcel, 8, this.f28368g);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
