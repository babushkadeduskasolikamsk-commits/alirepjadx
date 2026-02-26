package oa0;

/* renamed from: oa0.c */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19617c {
    /* renamed from: a */
    public static /* synthetic */ long m62637a(long j11, long j12) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j12);
        if (iNumberOfLeadingZeros > 65) {
            return j11 * j12;
        }
        if (iNumberOfLeadingZeros >= 64) {
            if ((j11 >= 0) | (j12 != Long.MIN_VALUE)) {
                long j13 = j11 * j12;
                if (j11 == 0 || j13 / j11 == j12) {
                    return j13;
                }
            }
        }
        throw new ArithmeticException();
    }
}
