package com.google.android.gms.location;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import c10.AbstractC3536e0;
import c10.AbstractC3551m;
import c10.AbstractC3559q;
import c10.C3568z;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.AbstractC9169e0;
import com.google.android.gms.internal.location.zzd;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import kotlin.jvm.internal.LongCompanionObject;
import n00.AbstractC19285s;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class CurrentLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CurrentLocationRequest> CREATOR = new C3568z();

    /* renamed from: a */
    public final long f31283a;

    /* renamed from: b */
    public final int f31284b;

    /* renamed from: c */
    public final int f31285c;

    /* renamed from: d */
    public final long f31286d;

    /* renamed from: e */
    public final boolean f31287e;

    /* renamed from: f */
    public final int f31288f;

    /* renamed from: g */
    public final String f31289g;

    /* renamed from: h */
    public final WorkSource f31290h;

    /* renamed from: i */
    public final zzd f31291i;

    public CurrentLocationRequest(long j11, int i11, int i12, long j12, boolean z11, int i13, String str, WorkSource workSource, zzd zzdVar) {
        boolean z12 = true;
        if (Build.VERSION.SDK_INT >= 30 && str != null) {
            z12 = false;
        }
        AbstractC13910m.m49324a(z12);
        this.f31283a = j11;
        this.f31284b = i11;
        this.f31285c = i12;
        this.f31286d = j12;
        this.f31287e = z11;
        this.f31288f = i13;
        this.f31289g = str;
        this.f31290h = workSource;
        this.f31291i = zzdVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CurrentLocationRequest)) {
            return false;
        }
        CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) obj;
        return this.f31283a == currentLocationRequest.f31283a && this.f31284b == currentLocationRequest.f31284b && this.f31285c == currentLocationRequest.f31285c && this.f31286d == currentLocationRequest.f31286d && this.f31287e == currentLocationRequest.f31287e && this.f31288f == currentLocationRequest.f31288f && AbstractC13904k.m49313a(this.f31289g, currentLocationRequest.f31289g) && AbstractC13904k.m49313a(this.f31290h, currentLocationRequest.f31290h) && AbstractC13904k.m49313a(this.f31291i, currentLocationRequest.f31291i);
    }

    public int getPriority() {
        return this.f31285c;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Long.valueOf(this.f31283a), Integer.valueOf(this.f31284b), Integer.valueOf(this.f31285c), Long.valueOf(this.f31286d));
    }

    /* renamed from: i */
    public long m36619i() {
        return this.f31286d;
    }

    /* renamed from: k */
    public int m36620k() {
        return this.f31284b;
    }

    /* renamed from: t */
    public long m36621t() {
        return this.f31283a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CurrentLocationRequest[");
        sb2.append(AbstractC3551m.m15524b(this.f31285c));
        if (this.f31283a != LongCompanionObject.MAX_VALUE) {
            sb2.append(", maxAge=");
            AbstractC9169e0.m34668b(this.f31283a, sb2);
        }
        if (this.f31286d != LongCompanionObject.MAX_VALUE) {
            sb2.append(", duration=");
            sb2.append(this.f31286d);
            sb2.append("ms");
        }
        if (this.f31284b != 0) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(AbstractC3536e0.m15513b(this.f31284b));
        }
        if (this.f31287e) {
            sb2.append(", bypass");
        }
        if (this.f31288f != 0) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(AbstractC3559q.m15525a(this.f31288f));
        }
        if (this.f31289g != null) {
            sb2.append(", moduleId=");
            sb2.append(this.f31289g);
        }
        if (!AbstractC19285s.m61950d(this.f31290h)) {
            sb2.append(", workSource=");
            sb2.append(this.f31290h);
        }
        if (this.f31291i != null) {
            sb2.append(", impersonation=");
            sb2.append(this.f31291i);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, m36621t());
        AbstractC14106a.m49844m(parcel, 2, m36620k());
        AbstractC14106a.m49844m(parcel, 3, getPriority());
        AbstractC14106a.m49848q(parcel, 4, m36619i());
        AbstractC14106a.m49834c(parcel, 5, this.f31287e);
        AbstractC14106a.m49851t(parcel, 6, this.f31290h, i11, false);
        AbstractC14106a.m49844m(parcel, 7, this.f31288f);
        AbstractC14106a.m49853v(parcel, 8, this.f31289g, false);
        AbstractC14106a.m49851t(parcel, 9, this.f31291i, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
