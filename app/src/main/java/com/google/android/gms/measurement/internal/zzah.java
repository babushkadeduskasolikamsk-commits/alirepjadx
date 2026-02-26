package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new C10473h();

    /* renamed from: a */
    public String f32539a;

    /* renamed from: b */
    public String f32540b;

    /* renamed from: c */
    public zzpk f32541c;

    /* renamed from: d */
    public long f32542d;

    /* renamed from: e */
    public boolean f32543e;

    /* renamed from: f */
    public String f32544f;

    /* renamed from: g */
    public final zzbg f32545g;

    /* renamed from: h */
    public long f32546h;

    /* renamed from: i */
    public zzbg f32547i;

    /* renamed from: j */
    public final long f32548j;

    /* renamed from: k */
    public final zzbg f32549k;

    public zzah(zzah zzahVar) {
        AbstractC13910m.m49335l(zzahVar);
        this.f32539a = zzahVar.f32539a;
        this.f32540b = zzahVar.f32540b;
        this.f32541c = zzahVar.f32541c;
        this.f32542d = zzahVar.f32542d;
        this.f32543e = zzahVar.f32543e;
        this.f32544f = zzahVar.f32544f;
        this.f32545g = zzahVar.f32545g;
        this.f32546h = zzahVar.f32546h;
        this.f32547i = zzahVar.f32547i;
        this.f32548j = zzahVar.f32548j;
        this.f32549k = zzahVar.f32549k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, this.f32539a, false);
        AbstractC14106a.m49853v(parcel, 3, this.f32540b, false);
        AbstractC14106a.m49851t(parcel, 4, this.f32541c, i11, false);
        AbstractC14106a.m49848q(parcel, 5, this.f32542d);
        AbstractC14106a.m49834c(parcel, 6, this.f32543e);
        AbstractC14106a.m49853v(parcel, 7, this.f32544f, false);
        AbstractC14106a.m49851t(parcel, 8, this.f32545g, i11, false);
        AbstractC14106a.m49848q(parcel, 9, this.f32546h);
        AbstractC14106a.m49851t(parcel, 10, this.f32547i, i11, false);
        AbstractC14106a.m49848q(parcel, 11, this.f32548j);
        AbstractC14106a.m49851t(parcel, 12, this.f32549k, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzah(String str, String str2, zzpk zzpkVar, long j11, boolean z11, String str3, zzbg zzbgVar, long j12, zzbg zzbgVar2, long j13, zzbg zzbgVar3) {
        this.f32539a = str;
        this.f32540b = str2;
        this.f32541c = zzpkVar;
        this.f32542d = j11;
        this.f32543e = z11;
        this.f32544f = str3;
        this.f32545g = zzbgVar;
        this.f32546h = j12;
        this.f32547i = zzbgVar2;
        this.f32548j = j13;
        this.f32549k = zzbgVar3;
    }
}
