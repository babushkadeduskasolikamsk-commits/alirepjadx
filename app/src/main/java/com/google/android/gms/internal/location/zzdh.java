package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import e00.AbstractC14106a;
import java.util.Locale;

@VisibleForTesting
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzdh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdh> CREATOR = new C9167d0();

    /* renamed from: a */
    public final String f28920a;

    /* renamed from: b */
    public final long f28921b;

    /* renamed from: c */
    public final short f28922c;

    /* renamed from: d */
    public final double f28923d;

    /* renamed from: e */
    public final double f28924e;

    /* renamed from: f */
    public final float f28925f;

    /* renamed from: g */
    public final int f28926g;

    /* renamed from: h */
    public final int f28927h;

    /* renamed from: i */
    public final int f28928i;

    public zzdh(String str, int i11, short s11, double d11, double d12, float f11, long j11, int i12, int i13) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
        }
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("invalid radius: " + f11);
        }
        if (d11 > 90.0d || d11 < -90.0d) {
            throw new IllegalArgumentException("invalid latitude: " + d11);
        }
        if (d12 > 180.0d || d12 < -180.0d) {
            throw new IllegalArgumentException("invalid longitude: " + d12);
        }
        int i14 = i11 & 7;
        if (i14 == 0) {
            throw new IllegalArgumentException("No supported transition specified: " + i11);
        }
        this.f28922c = s11;
        this.f28920a = str;
        this.f28923d = d11;
        this.f28924e = d12;
        this.f28925f = f11;
        this.f28921b = j11;
        this.f28926g = i14;
        this.f28927h = i12;
        this.f28928i = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdh) {
            zzdh zzdhVar = (zzdh) obj;
            if (this.f28925f == zzdhVar.f28925f && this.f28923d == zzdhVar.f28923d && this.f28924e == zzdhVar.f28924e && this.f28922c == zzdhVar.f28922c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f28923d);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f28924e);
        return ((((((((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.f28925f)) * 31) + this.f28922c) * 31) + this.f28926g;
    }

    public final String toString() {
        Locale locale = Locale.US;
        short s11 = this.f28922c;
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", s11 != -1 ? s11 != 1 ? "UNKNOWN" : "CIRCLE" : "INVALID", this.f28920a.replaceAll("\\p{C}", WVUtils.URL_DATA_CHAR), Integer.valueOf(this.f28926g), Double.valueOf(this.f28923d), Double.valueOf(this.f28924e), Float.valueOf(this.f28925f), Integer.valueOf(this.f28927h / 1000), Integer.valueOf(this.f28928i), Long.valueOf(this.f28921b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, this.f28920a, false);
        AbstractC14106a.m49848q(parcel, 2, this.f28921b);
        AbstractC14106a.m49852u(parcel, 3, this.f28922c);
        AbstractC14106a.m49839h(parcel, 4, this.f28923d);
        AbstractC14106a.m49839h(parcel, 5, this.f28924e);
        AbstractC14106a.m49841j(parcel, 6, this.f28925f);
        AbstractC14106a.m49844m(parcel, 7, this.f28926g);
        AbstractC14106a.m49844m(parcel, 8, this.f28927h);
        AbstractC14106a.m49844m(parcel, 9, this.f28928i);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
