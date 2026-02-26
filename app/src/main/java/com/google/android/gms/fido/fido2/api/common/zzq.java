package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21339d0;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new C21339d0();

    /* renamed from: a */
    public final long f28506a;

    /* renamed from: b */
    public final byte[] f28507b;

    /* renamed from: c */
    public final byte[] f28508c;

    /* renamed from: d */
    public final byte[] f28509d;

    public zzq(long j11, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f28506a = j11;
        this.f28507b = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28508c = (byte[]) AbstractC13910m.m49335l(bArr2);
        this.f28509d = (byte[]) AbstractC13910m.m49335l(bArr3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        return this.f28506a == zzqVar.f28506a && Arrays.equals(this.f28507b, zzqVar.f28507b) && Arrays.equals(this.f28508c, zzqVar.f28508c) && Arrays.equals(this.f28509d, zzqVar.f28509d);
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Long.valueOf(this.f28506a), this.f28507b, this.f28508c, this.f28509d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, this.f28506a);
        AbstractC14106a.m49837f(parcel, 2, this.f28507b, false);
        AbstractC14106a.m49837f(parcel, 3, this.f28508c, false);
        AbstractC14106a.m49837f(parcel, 4, this.f28509d, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
