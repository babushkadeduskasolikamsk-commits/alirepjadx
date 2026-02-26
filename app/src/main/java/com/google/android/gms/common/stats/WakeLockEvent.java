package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.util.List;
import m00.C19010b;

@KeepForSdk
@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new C19010b();

    /* renamed from: a */
    public final int f28347a;

    /* renamed from: b */
    public final long f28348b;

    /* renamed from: c */
    public final int f28349c;

    /* renamed from: d */
    public final String f28350d;

    /* renamed from: e */
    public final String f28351e;

    /* renamed from: f */
    public final String f28352f;

    /* renamed from: g */
    public final int f28353g;

    /* renamed from: h */
    public final List f28354h;

    /* renamed from: i */
    public final String f28355i;

    /* renamed from: j */
    public final long f28356j;

    /* renamed from: k */
    public final int f28357k;

    /* renamed from: l */
    public final String f28358l;

    /* renamed from: m */
    public final float f28359m;

    /* renamed from: n */
    public final long f28360n;

    /* renamed from: o */
    public final boolean f28361o;

    public WakeLockEvent(int i11, long j11, int i12, String str, int i13, List list, String str2, long j12, int i14, String str3, String str4, float f11, long j13, String str5, boolean z11) {
        this.f28347a = i11;
        this.f28348b = j11;
        this.f28349c = i12;
        this.f28350d = str;
        this.f28351e = str3;
        this.f28352f = str5;
        this.f28353g = i13;
        this.f28354h = list;
        this.f28355i = str2;
        this.f28356j = j12;
        this.f28357k = i14;
        this.f28358l = str4;
        this.f28359m = f11;
        this.f28360n = j13;
        this.f28361o = z11;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: i */
    public final long mo34198i() {
        return this.f28348b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: k */
    public final int mo34199k() {
        return this.f28349c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    /* renamed from: t */
    public final String mo34200t() {
        List list = this.f28354h;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i11 = this.f28357k;
        String str = this.f28351e;
        String str2 = this.f28358l;
        float f11 = this.f28359m;
        String str3 = this.f28352f;
        int i12 = this.f28353g;
        String str4 = this.f28350d;
        boolean z11 = this.f28361o;
        int length = String.valueOf(str4).length() + 2 + String.valueOf(i12).length() + 1 + String.valueOf(strJoin).length() + 1 + String.valueOf(i11).length();
        if (str == null) {
            str = "";
        }
        int length2 = length + 1 + str.length() + 1;
        if (str2 == null) {
            str2 = "";
        }
        int length3 = length2 + str2.length() + 1 + String.valueOf(f11).length() + 1;
        String str5 = str3 != null ? str3 : "";
        StringBuilder sb2 = new StringBuilder(length3 + str5.length() + 1 + String.valueOf(z11).length());
        sb2.append("\t");
        sb2.append(str4);
        sb2.append("\t");
        sb2.append(i12);
        sb2.append("\t");
        sb2.append(strJoin);
        sb2.append("\t");
        sb2.append(i11);
        sb2.append("\t");
        sb2.append(str);
        sb2.append("\t");
        sb2.append(str2);
        sb2.append("\t");
        sb2.append(f11);
        sb2.append("\t");
        sb2.append(str5);
        sb2.append("\t");
        sb2.append(z11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28347a);
        AbstractC14106a.m49848q(parcel, 2, this.f28348b);
        AbstractC14106a.m49853v(parcel, 4, this.f28350d, false);
        AbstractC14106a.m49844m(parcel, 5, this.f28353g);
        AbstractC14106a.m49855x(parcel, 6, this.f28354h, false);
        AbstractC14106a.m49848q(parcel, 8, this.f28356j);
        AbstractC14106a.m49853v(parcel, 10, this.f28351e, false);
        AbstractC14106a.m49844m(parcel, 11, this.f28349c);
        AbstractC14106a.m49853v(parcel, 12, this.f28355i, false);
        AbstractC14106a.m49853v(parcel, 13, this.f28358l, false);
        AbstractC14106a.m49844m(parcel, 14, this.f28357k);
        AbstractC14106a.m49841j(parcel, 15, this.f28359m);
        AbstractC14106a.m49848q(parcel, 16, this.f28360n);
        AbstractC14106a.m49853v(parcel, 17, this.f28352f, false);
        AbstractC14106a.m49834c(parcel, 18, this.f28361o);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
