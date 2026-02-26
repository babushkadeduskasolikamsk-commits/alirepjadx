package oa0;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import kotlin.time.DurationKt;
import kotlin.time.InstantKt;

/* renamed from: oa0.f */
/* loaded from: classes6.dex */
public abstract class AbstractC19620f {

    /* renamed from: a */
    public static final int[] f57544a = {1, 10, 100, 1000, 10000, SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED, DurationKt.NANOS_IN_MILLIS, 10000000, 100000000, InstantKt.NANOS_PER_SECOND};

    /* renamed from: a */
    public static final int m62642a(long j11) {
        if (j11 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j11 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j11;
    }

    /* renamed from: b */
    public static final int[] m62643b() {
        return f57544a;
    }

    /* renamed from: c */
    public static final long m62644c(long j11, long j12, long j13) {
        if (j11 > 0 && j13 < 0) {
            j11--;
            j13 += j12;
        } else if (j11 < 0 && j13 > 0) {
            j11++;
            j13 -= j12;
        }
        return AbstractC19619e.m62639a(AbstractC19619e.m62641c(j11, j12), j13);
    }
}
