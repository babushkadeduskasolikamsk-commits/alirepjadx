package com.google.common.cache;

import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;

/* renamed from: com.google.common.cache.d */
/* loaded from: classes5.dex */
public final class C11333d {

    /* renamed from: a */
    public final long f35097a;

    /* renamed from: b */
    public final long f35098b;

    /* renamed from: c */
    public final long f35099c;

    /* renamed from: d */
    public final long f35100d;

    /* renamed from: e */
    public final long f35101e;

    /* renamed from: f */
    public final long f35102f;

    public C11333d(long j11, long j12, long j13, long j14, long j15, long j16) {
        AbstractC11267o.m40603d(j11 >= 0);
        AbstractC11267o.m40603d(j12 >= 0);
        AbstractC11267o.m40603d(j13 >= 0);
        AbstractC11267o.m40603d(j14 >= 0);
        AbstractC11267o.m40603d(j15 >= 0);
        AbstractC11267o.m40603d(j16 >= 0);
        this.f35097a = j11;
        this.f35098b = j12;
        this.f35099c = j13;
        this.f35100d = j14;
        this.f35101e = j15;
        this.f35102f = j16;
    }

    /* renamed from: a */
    public long m40760a() {
        return this.f35102f;
    }

    /* renamed from: b */
    public long m40761b() {
        return this.f35097a;
    }

    /* renamed from: c */
    public long m40762c() {
        return this.f35100d;
    }

    /* renamed from: d */
    public long m40763d() {
        return this.f35099c;
    }

    /* renamed from: e */
    public long m40764e() {
        return this.f35098b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C11333d) {
            C11333d c11333d = (C11333d) obj;
            if (this.f35097a == c11333d.f35097a && this.f35098b == c11333d.f35098b && this.f35099c == c11333d.f35099c && this.f35100d == c11333d.f35100d && this.f35101e == c11333d.f35101e && this.f35102f == c11333d.f35102f) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public long m40765f() {
        return this.f35101e;
    }

    public int hashCode() {
        return AbstractC11264l.m40590b(Long.valueOf(this.f35097a), Long.valueOf(this.f35098b), Long.valueOf(this.f35099c), Long.valueOf(this.f35100d), Long.valueOf(this.f35101e), Long.valueOf(this.f35102f));
    }

    public String toString() {
        return AbstractC11262j.m40576b(this).m40580c("hitCount", this.f35097a).m40580c("missCount", this.f35098b).m40580c("loadSuccessCount", this.f35099c).m40580c("loadExceptionCount", this.f35100d).m40580c("totalLoadTime", this.f35101e).m40580c("evictionCount", this.f35102f).toString();
    }
}
