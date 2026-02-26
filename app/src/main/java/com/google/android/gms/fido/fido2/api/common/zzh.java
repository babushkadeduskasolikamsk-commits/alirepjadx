package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21362w;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = new C21362w();

    /* renamed from: a */
    public final boolean f28504a;

    /* renamed from: b */
    public final byte[] f28505b;

    public zzh(boolean z11, byte[] bArr) {
        this.f28504a = z11;
        this.f28505b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.f28504a == zzhVar.f28504a && Arrays.equals(this.f28505b, zzhVar.f28505b);
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Boolean.valueOf(this.f28504a), this.f28505b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, this.f28504a);
        AbstractC14106a.m49837f(parcel, 2, this.f28505b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
