package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21357r;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class UvmEntry extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntry> CREATOR = new C21357r();

    /* renamed from: a */
    public final int f28495a;

    /* renamed from: b */
    public final short f28496b;

    /* renamed from: c */
    public final short f28497c;

    public UvmEntry(int i11, short s11, short s12) {
        this.f28495a = i11;
        this.f28496b = s11;
        this.f28497c = s12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UvmEntry)) {
            return false;
        }
        UvmEntry uvmEntry = (UvmEntry) obj;
        return this.f28495a == uvmEntry.f28495a && this.f28496b == uvmEntry.f28496b && this.f28497c == uvmEntry.f28497c;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f28495a), Short.valueOf(this.f28496b), Short.valueOf(this.f28497c));
    }

    /* renamed from: i */
    public short m34296i() {
        return this.f28496b;
    }

    /* renamed from: k */
    public short m34297k() {
        return this.f28497c;
    }

    /* renamed from: t */
    public int m34298t() {
        return this.f28495a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m34298t());
        AbstractC14106a.m49852u(parcel, 2, m34296i());
        AbstractC14106a.m49852u(parcel, 3, m34297k());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
