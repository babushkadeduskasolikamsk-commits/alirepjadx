package com.google.android.gms.appset;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p478oz.C19993c;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new C19993c();

    /* renamed from: a */
    public final String f27866a;

    /* renamed from: b */
    public final int f27867b;

    public zzc(String str, int i11) {
        this.f27866a = str;
        this.f27867b = i11;
    }

    /* renamed from: i */
    public final int m33835i() {
        return this.f27867b;
    }

    /* renamed from: k */
    public final String m33836k() {
        return this.f27866a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, this.f27866a, false);
        AbstractC14106a.m49844m(parcel, 2, this.f27867b);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
