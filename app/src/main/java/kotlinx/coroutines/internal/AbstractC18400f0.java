package kotlinx.coroutines.internal;

import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;

/* renamed from: kotlinx.coroutines.internal.f0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC18400f0 {
    /* renamed from: a */
    public static final int m59010a(String str, int i11, int i12, int i13) {
        return (int) AbstractC18396d0.m59000c(str, i11, i12, i13);
    }

    /* renamed from: b */
    public static final long m59011b(String str, long j11, long j12, long j13) {
        String strM59001d = AbstractC18396d0.m59001d(str);
        if (strM59001d == null) {
            return j11;
        }
        Long longOrNull = StringsKt.toLongOrNull(strM59001d);
        if (longOrNull == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM59001d + '\'').toString());
        }
        long jLongValue = longOrNull.longValue();
        if (j12 <= jLongValue && jLongValue <= j13) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j12 + ".." + j13 + ", but is '" + jLongValue + '\'').toString());
    }

    /* renamed from: c */
    public static final String m59012c(String str, String str2) {
        String strM59001d = AbstractC18396d0.m59001d(str);
        return strM59001d == null ? str2 : strM59001d;
    }

    /* renamed from: d */
    public static final boolean m59013d(String str, boolean z11) {
        String strM59001d = AbstractC18396d0.m59001d(str);
        return strM59001d != null ? Boolean.parseBoolean(strM59001d) : z11;
    }

    /* renamed from: e */
    public static /* synthetic */ int m59014e(String str, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            i12 = 1;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return AbstractC18396d0.m58999b(str, i11, i12, i13);
    }

    /* renamed from: f */
    public static /* synthetic */ long m59015f(String str, long j11, long j12, long j13, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j12 = 1;
        }
        long j14 = j12;
        if ((i11 & 8) != 0) {
            j13 = LongCompanionObject.MAX_VALUE;
        }
        return AbstractC18396d0.m59000c(str, j11, j14, j13);
    }
}
