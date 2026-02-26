package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.util.Arrays;
import java.util.List;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new C9187n0();

    /* renamed from: a */
    public final int f28898a;

    /* renamed from: b */
    public final int f28899b;

    /* renamed from: c */
    public final String f28900c;

    /* renamed from: d */
    public final String f28901d;

    /* renamed from: e */
    public final int f28902e;

    /* renamed from: f */
    public final String f28903f;

    /* renamed from: g */
    public final zzd f28904g;

    /* renamed from: h */
    public final List f28905h;

    static {
        Process.myUid();
        Process.myPid();
    }

    public zzd(int i11, int i12, String str, String str2, String str3, int i13, List list, zzd zzdVar) {
        this.f28898a = i11;
        this.f28899b = i12;
        this.f28900c = str;
        this.f28901d = str2;
        this.f28903f = str3;
        this.f28902e = i13;
        this.f28905h = zzds.zzj(list);
        this.f28904g = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzd) {
            zzd zzdVar = (zzd) obj;
            if (this.f28898a == zzdVar.f28898a && this.f28899b == zzdVar.f28899b && this.f28902e == zzdVar.f28902e && this.f28900c.equals(zzdVar.f28900c) && AbstractC9173g0.m34670a(this.f28901d, zzdVar.f28901d) && AbstractC9173g0.m34670a(this.f28903f, zzdVar.f28903f) && AbstractC9173g0.m34670a(this.f28904g, zzdVar.f28904g) && this.f28905h.equals(zzdVar.f28905h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28898a), this.f28900c, this.f28901d, this.f28903f});
    }

    public final String toString() {
        int length = this.f28900c.length() + 18;
        String str = this.f28901d;
        if (str != null) {
            length += str.length();
        }
        StringBuilder sb2 = new StringBuilder(length);
        sb2.append(this.f28898a);
        sb2.append("/");
        sb2.append(this.f28900c);
        if (this.f28901d != null) {
            sb2.append("[");
            if (this.f28901d.startsWith(this.f28900c)) {
                sb2.append((CharSequence) this.f28901d, this.f28900c.length(), this.f28901d.length());
            } else {
                sb2.append(this.f28901d);
            }
            sb2.append("]");
        }
        if (this.f28903f != null) {
            sb2.append("/");
            sb2.append(Integer.toHexString(this.f28903f.hashCode()));
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28898a);
        AbstractC14106a.m49844m(parcel, 2, this.f28899b);
        AbstractC14106a.m49853v(parcel, 3, this.f28900c, false);
        AbstractC14106a.m49853v(parcel, 4, this.f28901d, false);
        AbstractC14106a.m49844m(parcel, 5, this.f28902e);
        AbstractC14106a.m49853v(parcel, 6, this.f28903f, false);
        AbstractC14106a.m49851t(parcel, 7, this.f28904g, i11, false);
        AbstractC14106a.m49857z(parcel, 8, this.f28905h, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
