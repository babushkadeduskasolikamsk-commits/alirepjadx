package kotlin;

/* renamed from: kotlin.c */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC17812c {
    /* renamed from: a */
    public static /* synthetic */ long m58001a(long j11, long j12) {
        if (j12 < 0) {
            return (j11 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j12) ? j11 : j11 - j12;
        }
        if (j11 >= 0) {
            return j11 % j12;
        }
        long j13 = j11 - ((((j11 >>> 1) / j12) << 1) * j12);
        if ((j13 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j12)) {
            j12 = 0;
        }
        return j13 - j12;
    }
}
