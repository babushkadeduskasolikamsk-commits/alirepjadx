package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new C10648re();

    /* renamed from: A */
    public final long f32575A;

    /* renamed from: B */
    public final String f32576B;

    /* renamed from: C */
    public final String f32577C;

    /* renamed from: D */
    public final long f32578D;

    /* renamed from: E */
    public final int f32579E;

    /* renamed from: a */
    public final String f32580a;

    /* renamed from: b */
    public final String f32581b;

    /* renamed from: c */
    public final String f32582c;

    /* renamed from: d */
    public final String f32583d;

    /* renamed from: e */
    public final long f32584e;

    /* renamed from: f */
    public final long f32585f;

    /* renamed from: g */
    public final String f32586g;

    /* renamed from: h */
    public final boolean f32587h;

    /* renamed from: i */
    public final boolean f32588i;

    /* renamed from: j */
    public final long f32589j;

    /* renamed from: k */
    public final String f32590k;

    /* renamed from: l */
    public final long f32591l;

    /* renamed from: m */
    public final int f32592m;

    /* renamed from: n */
    public final boolean f32593n;

    /* renamed from: o */
    public final boolean f32594o;

    /* renamed from: p */
    public final Boolean f32595p;

    /* renamed from: q */
    public final long f32596q;

    /* renamed from: r */
    public final List f32597r;

    /* renamed from: s */
    public final String f32598s;

    /* renamed from: t */
    public final String f32599t;

    /* renamed from: u */
    public final String f32600u;

    /* renamed from: v */
    public final boolean f32601v;

    /* renamed from: w */
    public final long f32602w;

    /* renamed from: x */
    public final int f32603x;

    /* renamed from: y */
    public final String f32604y;

    /* renamed from: z */
    public final int f32605z;

    public zzr(String str, String str2, String str3, long j11, String str4, long j12, long j13, String str5, boolean z11, boolean z12, String str6, long j14, int i11, boolean z13, boolean z14, Boolean bool, long j15, List list, String str7, String str8, String str9, boolean z15, long j16, int i12, String str10, int i13, long j17, String str11, String str12, long j18, int i14) {
        AbstractC13910m.m49329f(str);
        this.f32580a = str;
        this.f32581b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f32582c = str3;
        this.f32589j = j11;
        this.f32583d = str4;
        this.f32584e = j12;
        this.f32585f = j13;
        this.f32586g = str5;
        this.f32587h = z11;
        this.f32588i = z12;
        this.f32590k = str6;
        this.f32591l = j14;
        this.f32592m = i11;
        this.f32593n = z13;
        this.f32594o = z14;
        this.f32595p = bool;
        this.f32596q = j15;
        this.f32597r = list;
        this.f32598s = str7;
        this.f32599t = str8;
        this.f32600u = str9;
        this.f32601v = z15;
        this.f32602w = j16;
        this.f32603x = i12;
        this.f32604y = str10;
        this.f32605z = i13;
        this.f32575A = j17;
        this.f32576B = str11;
        this.f32577C = str12;
        this.f32578D = j18;
        this.f32579E = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f32580a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, str, false);
        AbstractC14106a.m49853v(parcel, 3, this.f32581b, false);
        AbstractC14106a.m49853v(parcel, 4, this.f32582c, false);
        AbstractC14106a.m49853v(parcel, 5, this.f32583d, false);
        AbstractC14106a.m49848q(parcel, 6, this.f32584e);
        AbstractC14106a.m49848q(parcel, 7, this.f32585f);
        AbstractC14106a.m49853v(parcel, 8, this.f32586g, false);
        AbstractC14106a.m49834c(parcel, 9, this.f32587h);
        AbstractC14106a.m49834c(parcel, 10, this.f32588i);
        AbstractC14106a.m49848q(parcel, 11, this.f32589j);
        AbstractC14106a.m49853v(parcel, 12, this.f32590k, false);
        AbstractC14106a.m49848q(parcel, 14, this.f32591l);
        AbstractC14106a.m49844m(parcel, 15, this.f32592m);
        AbstractC14106a.m49834c(parcel, 16, this.f32593n);
        AbstractC14106a.m49834c(parcel, 18, this.f32594o);
        AbstractC14106a.m49835d(parcel, 21, this.f32595p, false);
        AbstractC14106a.m49848q(parcel, 22, this.f32596q);
        AbstractC14106a.m49855x(parcel, 23, this.f32597r, false);
        AbstractC14106a.m49853v(parcel, 25, this.f32598s, false);
        AbstractC14106a.m49853v(parcel, 26, this.f32599t, false);
        AbstractC14106a.m49853v(parcel, 27, this.f32600u, false);
        AbstractC14106a.m49834c(parcel, 28, this.f32601v);
        AbstractC14106a.m49848q(parcel, 29, this.f32602w);
        AbstractC14106a.m49844m(parcel, 30, this.f32603x);
        AbstractC14106a.m49853v(parcel, 31, this.f32604y, false);
        AbstractC14106a.m49844m(parcel, 32, this.f32605z);
        AbstractC14106a.m49848q(parcel, 34, this.f32575A);
        AbstractC14106a.m49853v(parcel, 35, this.f32576B, false);
        AbstractC14106a.m49853v(parcel, 36, this.f32577C, false);
        AbstractC14106a.m49848q(parcel, 37, this.f32578D);
        AbstractC14106a.m49844m(parcel, 38, this.f32579E);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzr(String str, String str2, String str3, String str4, long j11, long j12, String str5, boolean z11, boolean z12, long j13, String str6, long j14, int i11, boolean z13, boolean z14, Boolean bool, long j15, List list, String str7, String str8, String str9, boolean z15, long j16, int i12, String str10, int i13, long j17, String str11, String str12, long j18, int i14) {
        this.f32580a = str;
        this.f32581b = str2;
        this.f32582c = str3;
        this.f32589j = j13;
        this.f32583d = str4;
        this.f32584e = j11;
        this.f32585f = j12;
        this.f32586g = str5;
        this.f32587h = z11;
        this.f32588i = z12;
        this.f32590k = str6;
        this.f32591l = j14;
        this.f32592m = i11;
        this.f32593n = z13;
        this.f32594o = z14;
        this.f32595p = bool;
        this.f32596q = j15;
        this.f32597r = list;
        this.f32598s = str7;
        this.f32599t = str8;
        this.f32600u = str9;
        this.f32601v = z15;
        this.f32602w = j16;
        this.f32603x = i12;
        this.f32604y = str10;
        this.f32605z = i13;
        this.f32575A = j17;
        this.f32576B = str11;
        this.f32577C = str12;
        this.f32578D = j18;
        this.f32579E = i14;
    }
}
