package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzpk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpk> CREATOR = new C10568me();

    /* renamed from: a */
    public final int f32568a;

    /* renamed from: b */
    public final String f32569b;

    /* renamed from: c */
    public final long f32570c;

    /* renamed from: d */
    public final Long f32571d;

    /* renamed from: e */
    public final String f32572e;

    /* renamed from: f */
    public final String f32573f;

    /* renamed from: g */
    public final Double f32574g;

    public zzpk(int i11, String str, long j11, Long l11, Float f11, String str2, String str3, Double d11) {
        this.f32568a = i11;
        this.f32569b = str;
        this.f32570c = j11;
        this.f32571d = l11;
        this.f32574g = i11 == 1 ? f11 != null ? Double.valueOf(f11.doubleValue()) : null : d11;
        this.f32572e = str2;
        this.f32573f = str3;
    }

    /* renamed from: i */
    public final Object m37712i() {
        Long l11 = this.f32571d;
        if (l11 != null) {
            return l11;
        }
        Double d11 = this.f32574g;
        if (d11 != null) {
            return d11;
        }
        String str = this.f32572e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C10568me.m37259a(this, parcel, i11);
    }

    public zzpk(C10584ne c10584ne) {
        this(c10584ne.f31994c, c10584ne.f31995d, c10584ne.f31996e, c10584ne.f31993b);
    }

    public zzpk(String str, long j11, Object obj, String str2) {
        AbstractC13910m.m49329f(str);
        this.f32568a = 2;
        this.f32569b = str;
        this.f32570c = j11;
        this.f32573f = str2;
        if (obj == null) {
            this.f32571d = null;
            this.f32574g = null;
            this.f32572e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f32571d = (Long) obj;
            this.f32574g = null;
            this.f32572e = null;
        } else if (obj instanceof String) {
            this.f32571d = null;
            this.f32574g = null;
            this.f32572e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f32571d = null;
                this.f32574g = (Double) obj;
                this.f32572e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
