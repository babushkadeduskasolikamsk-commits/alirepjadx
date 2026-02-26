package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzaz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new C9009g();

    /* renamed from: a */
    public final int f28782a = 1;

    /* renamed from: b */
    public final String f28783b;

    /* renamed from: c */
    public final byte[] f28784c;

    public zzaz(int i11, String str, byte[] bArr) {
        this.f28783b = (String) AbstractC13910m.m49335l(str);
        this.f28784c = (byte[]) AbstractC13910m.m49335l(bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28782a);
        AbstractC14106a.m49853v(parcel, 2, this.f28783b, false);
        AbstractC14106a.m49837f(parcel, 3, this.f28784c, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
