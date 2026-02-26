package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.measurement.internal.v5 */
/* loaded from: classes5.dex */
public final class C10703v5 {

    /* renamed from: a */
    public final String f32231a;

    /* renamed from: b */
    public final String f32232b;

    /* renamed from: c */
    public final long f32233c;

    /* renamed from: d */
    public final Bundle f32234d;

    public C10703v5(String str, String str2, Bundle bundle, long j11) {
        this.f32231a = str;
        this.f32232b = str2;
        this.f32234d = bundle;
        this.f32233c = j11;
    }

    /* renamed from: a */
    public static C10703v5 m37599a(zzbg zzbgVar) {
        return new C10703v5(zzbgVar.f32552a, zzbgVar.f32554c, zzbgVar.f32553b.m37704Q0(), zzbgVar.f32555d);
    }

    /* renamed from: b */
    public final zzbg m37600b() {
        return new zzbg(this.f32231a, new zzbe(new Bundle(this.f32234d)), this.f32232b, this.f32233c);
    }

    public final String toString() {
        String str = this.f32232b;
        String string = this.f32234d.toString();
        int length = String.valueOf(str).length();
        String str2 = this.f32231a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(string);
        return sb2.toString();
    }
}
