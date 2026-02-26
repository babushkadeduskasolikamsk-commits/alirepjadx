package com.google.android.gms.appset;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p478oz.C19992b;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new C19992b();

    /* renamed from: a */
    public final String f27864a;

    /* renamed from: b */
    public final String f27865b;

    public zza(String str, String str2) {
        this.f27864a = str;
        this.f27865b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, this.f27864a, false);
        AbstractC14106a.m49853v(parcel, 2, this.f27865b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
