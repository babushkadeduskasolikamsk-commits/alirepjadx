package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzbw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbw> CREATOR = new C9039l();

    /* renamed from: a */
    public final int f28788a;

    /* renamed from: b */
    public String f28789b;

    public zzbw() {
        this.f28788a = 1;
    }

    /* renamed from: i */
    public final zzbw m34616i(String str) {
        this.f28789b = str;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28788a);
        AbstractC14106a.m49853v(parcel, 2, this.f28789b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzbw(int i11, String str) {
        this.f28788a = i11;
        this.f28789b = str;
    }
}
