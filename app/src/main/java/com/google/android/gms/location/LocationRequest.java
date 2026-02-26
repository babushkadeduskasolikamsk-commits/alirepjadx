package com.google.android.gms.location;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import c10.AbstractC3536e0;
import c10.AbstractC3551m;
import c10.AbstractC3559q;
import c10.C3554n0;
import com.google.android.gms.common.internal.ReflectedParcelable;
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
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new C3554n0();

    /* renamed from: a */
    public int f31310a;

    /* renamed from: b */
    public long f31311b;

    /* renamed from: c */
    public long f31312c;

    /* renamed from: d */
    public long f31313d;

    /* renamed from: e */
    public long f31314e;

    /* renamed from: f */
    public int f31315f;

    /* renamed from: g */
    public float f31316g;

    /* renamed from: h */
    public boolean f31317h;

    /* renamed from: i */
    public long f31318i;

    /* renamed from: j */
    public final int f31319j;

    /* renamed from: k */
    public final int f31320k;

    /* renamed from: l */
    public final String f31321l;

    /* renamed from: m */
    public final boolean f31322m;

    /* renamed from: n */
    public final WorkSource f31323n;

    /* renamed from: o */
    public final zzd f31324o;

    /* renamed from: com.google.android.gms.location.LocationRequest$a */
    public static final class C10360a {

        /* renamed from: a */
        public int f31325a;

        /* renamed from: b */
        public long f31326b;

        /* renamed from: c */
        public long f31327c;

        /* renamed from: d */
        public long f31328d;

        /* renamed from: e */
        public long f31329e;

        /* renamed from: f */
        public int f31330f;

        /* renamed from: g */
        public float f31331g;

        /* renamed from: h */
        public boolean f31332h;

        /* renamed from: i */
        public long f31333i;

        /* renamed from: j */
        public int f31334j;

        /* renamed from: k */
        public int f31335k;

        /* renamed from: l */
        public String f31336l;

        /* renamed from: m */
        public boolean f31337m;

        /* renamed from: n */
        public WorkSource f31338n;

        /* renamed from: o */
        public zzd f31339o;

        public C10360a(LocationRequest locationRequest) {
            this.f31325a = locationRequest.getPriority();
            this.f31326b = locationRequest.m36634d0();
            this.f31327c = locationRequest.m36630B1();
            this.f31328d = locationRequest.m36631Q0();
            this.f31329e = locationRequest.m36641k();
            this.f31330f = locationRequest.m36632Y0();
            this.f31331g = locationRequest.m36647u1();
            this.f31332h = locationRequest.m36636f2();
            this.f31333i = locationRequest.m36648x0();
            this.f31334j = locationRequest.m36646t();
            this.f31335k = locationRequest.m36640j2();
            this.f31336l = locationRequest.m36644m2();
            this.f31337m = locationRequest.m36645n2();
            this.f31338n = locationRequest.m36642k2();
            this.f31339o = locationRequest.m36643l2();
        }

        /* renamed from: a */
        public LocationRequest m36649a() {
            int i11 = this.f31325a;
            long j11 = this.f31326b;
            long jMin = this.f31327c;
            if (jMin == -1) {
                jMin = j11;
            } else if (i11 != 105) {
                jMin = Math.min(jMin, j11);
            }
            long jMax = Math.max(this.f31328d, this.f31326b);
            long j12 = this.f31329e;
            int i12 = this.f31330f;
            float f11 = this.f31331g;
            boolean z11 = this.f31332h;
            long j13 = this.f31333i;
            if (j13 == -1) {
                j13 = this.f31326b;
            }
            return new LocationRequest(i11, j11, jMin, jMax, LongCompanionObject.MAX_VALUE, j12, i12, f11, z11, j13, this.f31334j, this.f31335k, this.f31336l, this.f31337m, new WorkSource(this.f31338n), this.f31339o);
        }

        /* renamed from: b */
        public C10360a m36650b(int i11) {
            AbstractC3536e0.m15512a(i11);
            this.f31334j = i11;
            return this;
        }

        /* renamed from: c */
        public C10360a m36651c(long j11) {
            boolean z11 = true;
            if (j11 != -1 && j11 < 0) {
                z11 = false;
            }
            AbstractC13910m.m49325b(z11, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.f31333i = j11;
            return this;
        }

        /* renamed from: d */
        public C10360a m36652d(boolean z11) {
            this.f31332h = z11;
            return this;
        }

        /* renamed from: e */
        public final C10360a m36653e(boolean z11) {
            this.f31337m = z11;
            return this;
        }

        /* renamed from: f */
        public final C10360a m36654f(String str) {
            if (Build.VERSION.SDK_INT < 30) {
                this.f31336l = str;
            }
            return this;
        }

        /* renamed from: g */
        public final C10360a m36655g(int i11) {
            int i12;
            boolean z11;
            if (i11 == 0 || i11 == 1) {
                i12 = i11;
            } else {
                i12 = 2;
                if (i11 != 2) {
                    i12 = i11;
                    z11 = false;
                    AbstractC13910m.m49326c(z11, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i11));
                    this.f31335k = i12;
                    return this;
                }
                i11 = 2;
            }
            z11 = true;
            AbstractC13910m.m49326c(z11, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i11));
            this.f31335k = i12;
            return this;
        }

        /* renamed from: h */
        public final C10360a m36656h(WorkSource workSource) {
            this.f31338n = workSource;
            return this;
        }
    }

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
    }

    /* renamed from: i */
    public static LocationRequest m36628i() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
    }

    /* renamed from: o2 */
    public static String m36629o2(long j11) {
        return j11 == LongCompanionObject.MAX_VALUE ? "∞" : AbstractC9169e0.m34667a(j11);
    }

    /* renamed from: B1 */
    public long m36630B1() {
        return this.f31312c;
    }

    /* renamed from: Q0 */
    public long m36631Q0() {
        return this.f31313d;
    }

    /* renamed from: Y0 */
    public int m36632Y0() {
        return this.f31315f;
    }

    /* renamed from: Y1 */
    public boolean m36633Y1() {
        long j11 = this.f31313d;
        return j11 > 0 && (j11 >> 1) >= this.f31311b;
    }

    /* renamed from: d0 */
    public long m36634d0() {
        return this.f31311b;
    }

    /* renamed from: e2 */
    public boolean m36635e2() {
        return this.f31310a == 105;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f31310a == locationRequest.f31310a && ((m36635e2() || this.f31311b == locationRequest.f31311b) && this.f31312c == locationRequest.f31312c && m36633Y1() == locationRequest.m36633Y1() && ((!m36633Y1() || this.f31313d == locationRequest.f31313d) && this.f31314e == locationRequest.f31314e && this.f31315f == locationRequest.f31315f && this.f31316g == locationRequest.f31316g && this.f31317h == locationRequest.f31317h && this.f31319j == locationRequest.f31319j && this.f31320k == locationRequest.f31320k && this.f31322m == locationRequest.f31322m && this.f31323n.equals(locationRequest.f31323n) && AbstractC13904k.m49313a(this.f31321l, locationRequest.f31321l) && AbstractC13904k.m49313a(this.f31324o, locationRequest.f31324o)))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f2 */
    public boolean m36636f2() {
        return this.f31317h;
    }

    /* renamed from: g2 */
    public LocationRequest m36637g2(long j11) {
        AbstractC13910m.m49325b(j11 >= 0, "intervalMillis must be greater than or equal to 0");
        long j12 = this.f31312c;
        long j13 = this.f31311b;
        if (j12 == j13 / 6) {
            this.f31312c = j11 / 6;
        }
        if (this.f31318i == j13) {
            this.f31318i = j11;
        }
        this.f31311b = j11;
        return this;
    }

    public int getPriority() {
        return this.f31310a;
    }

    /* renamed from: h2 */
    public LocationRequest m36638h2(int i11) {
        AbstractC3551m.m15523a(i11);
        this.f31310a = i11;
        return this;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31310a), Long.valueOf(this.f31311b), Long.valueOf(this.f31312c), this.f31323n);
    }

    /* renamed from: i2 */
    public LocationRequest m36639i2(float f11) {
        if (f11 >= 0.0f) {
            this.f31316g = f11;
            return this;
        }
        throw new IllegalArgumentException("invalid displacement: " + f11);
    }

    /* renamed from: j2 */
    public final int m36640j2() {
        return this.f31320k;
    }

    /* renamed from: k */
    public long m36641k() {
        return this.f31314e;
    }

    /* renamed from: k2 */
    public final WorkSource m36642k2() {
        return this.f31323n;
    }

    /* renamed from: l2 */
    public final zzd m36643l2() {
        return this.f31324o;
    }

    /* renamed from: m2 */
    public final String m36644m2() {
        return this.f31321l;
    }

    /* renamed from: n2 */
    public final boolean m36645n2() {
        return this.f31322m;
    }

    /* renamed from: t */
    public int m36646t() {
        return this.f31319j;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        if (m36635e2()) {
            sb2.append(AbstractC3551m.m15524b(this.f31310a));
        } else {
            sb2.append("@");
            if (m36633Y1()) {
                AbstractC9169e0.m34668b(this.f31311b, sb2);
                sb2.append("/");
                AbstractC9169e0.m34668b(this.f31313d, sb2);
            } else {
                AbstractC9169e0.m34668b(this.f31311b, sb2);
            }
            sb2.append(" ");
            sb2.append(AbstractC3551m.m15524b(this.f31310a));
        }
        if (m36635e2() || this.f31312c != this.f31311b) {
            sb2.append(", minUpdateInterval=");
            sb2.append(m36629o2(this.f31312c));
        }
        if (this.f31316g > 0.0d) {
            sb2.append(", minUpdateDistance=");
            sb2.append(this.f31316g);
        }
        if (!m36635e2() ? this.f31318i != this.f31311b : this.f31318i != LongCompanionObject.MAX_VALUE) {
            sb2.append(", maxUpdateAge=");
            sb2.append(m36629o2(this.f31318i));
        }
        if (this.f31314e != LongCompanionObject.MAX_VALUE) {
            sb2.append(", duration=");
            AbstractC9169e0.m34668b(this.f31314e, sb2);
        }
        if (this.f31315f != Integer.MAX_VALUE) {
            sb2.append(", maxUpdates=");
            sb2.append(this.f31315f);
        }
        if (this.f31320k != 0) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(AbstractC3559q.m15525a(this.f31320k));
        }
        if (this.f31319j != 0) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(AbstractC3536e0.m15513b(this.f31319j));
        }
        if (this.f31317h) {
            sb2.append(", waitForAccurateLocation");
        }
        if (this.f31322m) {
            sb2.append(", bypass");
        }
        if (this.f31321l != null) {
            sb2.append(", moduleId=");
            sb2.append(this.f31321l);
        }
        if (!AbstractC19285s.m61950d(this.f31323n)) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(this.f31323n);
        }
        if (this.f31324o != null) {
            sb2.append(", impersonation=");
            sb2.append(this.f31324o);
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* renamed from: u1 */
    public float m36647u1() {
        return this.f31316g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, getPriority());
        AbstractC14106a.m49848q(parcel, 2, m36634d0());
        AbstractC14106a.m49848q(parcel, 3, m36630B1());
        AbstractC14106a.m49844m(parcel, 6, m36632Y0());
        AbstractC14106a.m49841j(parcel, 7, m36647u1());
        AbstractC14106a.m49848q(parcel, 8, m36631Q0());
        AbstractC14106a.m49834c(parcel, 9, m36636f2());
        AbstractC14106a.m49848q(parcel, 10, m36641k());
        AbstractC14106a.m49848q(parcel, 11, m36648x0());
        AbstractC14106a.m49844m(parcel, 12, m36646t());
        AbstractC14106a.m49844m(parcel, 13, this.f31320k);
        AbstractC14106a.m49853v(parcel, 14, this.f31321l, false);
        AbstractC14106a.m49834c(parcel, 15, this.f31322m);
        AbstractC14106a.m49851t(parcel, 16, this.f31323n, i11, false);
        AbstractC14106a.m49851t(parcel, 17, this.f31324o, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public long m36648x0() {
        return this.f31318i;
    }

    public LocationRequest(int i11, long j11, long j12, long j13, long j14, long j15, int i12, float f11, boolean z11, long j16, int i13, int i14, String str, boolean z12, WorkSource workSource, zzd zzdVar) {
        this.f31310a = i11;
        this.f31311b = j11;
        this.f31312c = j12;
        this.f31313d = j13;
        this.f31314e = j14 == LongCompanionObject.MAX_VALUE ? j15 : Math.min(Math.max(1L, j14 - SystemClock.elapsedRealtime()), j15);
        this.f31315f = i12;
        this.f31316g = f11;
        this.f31317h = z11;
        this.f31318i = j16 != -1 ? j16 : j11;
        this.f31319j = i13;
        this.f31320k = i14;
        this.f31321l = str;
        this.f31322m = z12;
        this.f31323n = workSource;
        this.f31324o = zzdVar;
    }
}
