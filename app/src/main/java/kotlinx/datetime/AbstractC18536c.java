package kotlinx.datetime;

import oa0.AbstractC19620f;

/* renamed from: kotlinx.datetime.c */
/* loaded from: classes6.dex */
public abstract class AbstractC18536c {
    /* renamed from: a */
    public static final DateTimePeriod m59551a(int i11, int i12, int i13, int i14, int i15, int i16, long j11) {
        return m59552b(m59553c(i11, i12), i13, m59554d(i14, i15, i16, j11));
    }

    /* renamed from: b */
    public static final DateTimePeriod m59552b(int i11, int i12, long j11) {
        return j11 != 0 ? new C18535b(i11, i12, j11) : new DatePeriod(i11, i12);
    }

    /* renamed from: c */
    public static final int m59553c(int i11, int i12) {
        long j11 = (i11 * 12) + i12;
        if (-2147483648L <= j11 && j11 <= 2147483647L) {
            return (int) j11;
        }
        throw new IllegalArgumentException("The total number of months in " + i11 + " years and " + i12 + " months overflows an Int");
    }

    /* renamed from: d */
    public static final long m59554d(int i11, int i12, int i13, long j11) {
        long j12 = 60;
        long j13 = ((i11 * j12) + i12) * j12;
        long j14 = kotlin.time.InstantKt.NANOS_PER_SECOND;
        try {
            return AbstractC19620f.m62644c(j13 + (j11 / j14) + i13, 1000000000L, j11 % j14);
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("The total number of nanoseconds in " + i11 + " hours, " + i12 + " minutes, " + i13 + " seconds, and " + j11 + " nanoseconds overflows a Long");
        }
    }
}
