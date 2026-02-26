package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21361v;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new C21361v();

    /* renamed from: a */
    public final byte[] f28502a;

    /* renamed from: b */
    public final byte[] f28503b;

    public zzf(byte[] bArr, byte[] bArr2) {
        this.f28502a = bArr;
        this.f28503b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzf)) {
            return false;
        }
        zzf zzfVar = (zzf) obj;
        return Arrays.equals(this.f28502a, zzfVar.f28502a) && Arrays.equals(this.f28503b, zzfVar.f28503b);
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f28502a, this.f28503b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 1, this.f28502a, false);
        AbstractC14106a.m49837f(parcel, 2, this.f28503b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
