package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzbg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbg> CREATOR = new C10410d0();

    /* renamed from: a */
    public final String f32552a;

    /* renamed from: b */
    public final zzbe f32553b;

    /* renamed from: c */
    public final String f32554c;

    /* renamed from: d */
    public final long f32555d;

    public zzbg(zzbg zzbgVar, long j11) {
        AbstractC13910m.m49335l(zzbgVar);
        this.f32552a = zzbgVar.f32552a;
        this.f32553b = zzbgVar.f32553b;
        this.f32554c = zzbgVar.f32554c;
        this.f32555d = j11;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f32553b);
        String str = this.f32554c;
        int length = String.valueOf(str).length();
        String str2 = this.f32552a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C10410d0.m36852a(this, parcel, i11);
    }

    public zzbg(String str, zzbe zzbeVar, String str2, long j11) {
        this.f32552a = str;
        this.f32553b = zzbeVar;
        this.f32554c = str2;
        this.f32555d = j11;
    }
}
