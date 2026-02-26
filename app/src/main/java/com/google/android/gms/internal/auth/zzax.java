package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzax> CREATOR = new C8997e();

    /* renamed from: a */
    public final int f28780a = 1;

    /* renamed from: b */
    public final String f28781b;

    public zzax(int i11, String str) {
        this.f28781b = (String) AbstractC13910m.m49335l(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28780a);
        AbstractC14106a.m49853v(parcel, 2, this.f28781b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
