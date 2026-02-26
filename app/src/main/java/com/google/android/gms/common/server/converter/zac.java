package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import k00.C17628c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new C17628c();

    /* renamed from: a */
    public final int f28317a;

    /* renamed from: b */
    public final String f28318b;

    /* renamed from: c */
    public final int f28319c;

    public zac(int i11, String str, int i12) {
        this.f28317a = i11;
        this.f28318b = str;
        this.f28319c = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28317a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, this.f28318b, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28319c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zac(String str, int i11) {
        this.f28317a = 1;
        this.f28318b = str;
        this.f28319c = i11;
    }
}
