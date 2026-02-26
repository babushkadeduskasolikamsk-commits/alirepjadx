package com.google.common.math;

import com.google.common.primitives.Doubles;
import java.util.Iterator;

/* renamed from: com.google.common.math.f */
/* loaded from: classes5.dex */
public final class C11684f {

    /* renamed from: a */
    public long f35643a = 0;

    /* renamed from: b */
    public double f35644b = 0.0d;

    /* renamed from: c */
    public double f35645c = 0.0d;

    /* renamed from: d */
    public double f35646d = Double.NaN;

    /* renamed from: e */
    public double f35647e = Double.NaN;

    /* renamed from: g */
    public static double m41637g(double d11, double d12) {
        if (Doubles.m41667f(d11)) {
            return d12;
        }
        if (Doubles.m41667f(d12) || d11 == d12) {
            return d11;
        }
        return Double.NaN;
    }

    /* renamed from: a */
    public void m41638a(double d11) {
        long j11 = this.f35643a;
        if (j11 == 0) {
            this.f35643a = 1L;
            this.f35644b = d11;
            this.f35646d = d11;
            this.f35647e = d11;
            if (Doubles.m41667f(d11)) {
                return;
            }
            this.f35645c = Double.NaN;
            return;
        }
        this.f35643a = j11 + 1;
        if (Doubles.m41667f(d11) && Doubles.m41667f(this.f35644b)) {
            double d12 = this.f35644b;
            double d13 = d11 - d12;
            double d14 = d12 + (d13 / this.f35643a);
            this.f35644b = d14;
            this.f35645c += d13 * (d11 - d14);
        } else {
            this.f35644b = m41637g(this.f35644b, d11);
            this.f35645c = Double.NaN;
        }
        this.f35646d = Math.min(this.f35646d, d11);
        this.f35647e = Math.max(this.f35647e, d11);
    }

    /* renamed from: b */
    public void m41639b(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m41638a(((Number) it.next()).doubleValue());
        }
    }

    /* renamed from: c */
    public void m41640c(Iterator it) {
        while (it.hasNext()) {
            m41638a(((Number) it.next()).doubleValue());
        }
    }

    /* renamed from: d */
    public void m41641d(double... dArr) {
        for (double d11 : dArr) {
            m41638a(d11);
        }
    }

    /* renamed from: e */
    public void m41642e(int... iArr) {
        for (int i11 : iArr) {
            m41638a(i11);
        }
    }

    /* renamed from: f */
    public void m41643f(long... jArr) {
        for (long j11 : jArr) {
            m41638a(j11);
        }
    }

    /* renamed from: h */
    public Stats m41644h() {
        return new Stats(this.f35643a, this.f35644b, this.f35645c, this.f35646d, this.f35647e);
    }
}
