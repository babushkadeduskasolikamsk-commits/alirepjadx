package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21342f;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new C21342f();

    /* renamed from: a */
    public final byte[][] f28501a;

    public zzai(byte[][] bArr) {
        AbstractC13910m.m49324a(bArr != null);
        AbstractC13910m.m49324a(1 == ((bArr.length & 1) ^ 1));
        int i11 = 0;
        while (i11 < bArr.length) {
            AbstractC13910m.m49324a(i11 == 0 || bArr[i11] != null);
            int i12 = i11 + 1;
            AbstractC13910m.m49324a(bArr[i12] != null);
            int length = bArr[i12].length;
            AbstractC13910m.m49324a(length == 32 || length == 64);
            i11 += 2;
        }
        this.f28501a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzai) {
            return Arrays.deepEquals(this.f28501a, ((zzai) obj).f28501a);
        }
        return false;
    }

    public final int hashCode() {
        int iM49314b = 0;
        for (byte[] bArr : this.f28501a) {
            iM49314b ^= AbstractC13904k.m49314b(bArr);
        }
        return iM49314b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49838g(parcel, 1, this.f28501a, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
