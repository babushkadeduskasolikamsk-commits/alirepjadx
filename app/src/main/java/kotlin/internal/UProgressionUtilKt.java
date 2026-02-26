package kotlin.internal;

import kotlin.AbstractC17811b;
import kotlin.AbstractC17812c;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.ULong;

@Metadata(m57990d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, m57991d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class UProgressionUtilKt {
    /* renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m75522differenceModuloWZ9TVnA(int i11, int i12, int i13) {
        int iM58000a = AbstractC17811b.m58000a(i11, i13);
        int iM58000a2 = AbstractC17811b.m58000a(i12, i13);
        int iCompare = Integer.compare(iM58000a ^ Integer.MIN_VALUE, iM58000a2 ^ Integer.MIN_VALUE);
        int iM74412constructorimpl = UInt.m74412constructorimpl(iM58000a - iM58000a2);
        return iCompare >= 0 ? iM74412constructorimpl : UInt.m74412constructorimpl(iM74412constructorimpl + i13);
    }

    /* renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m75523differenceModulosambcqE(long j11, long j12, long j13) {
        long jM58001a = AbstractC17812c.m58001a(j11, j13);
        long jM58001a2 = AbstractC17812c.m58001a(j12, j13);
        int iCompare = Long.compare(jM58001a ^ Long.MIN_VALUE, jM58001a2 ^ Long.MIN_VALUE);
        long jM74491constructorimpl = ULong.m74491constructorimpl(jM58001a - jM58001a2);
        return iCompare >= 0 ? jM74491constructorimpl : ULong.m74491constructorimpl(jM74491constructorimpl + j13);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    /* renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m75524getProgressionLastElement7ftBX0g(long j11, long j12, long j13) {
        if (j13 > 0) {
            return Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) >= 0 ? j12 : ULong.m74491constructorimpl(j12 - m75523differenceModulosambcqE(j12, j11, ULong.m74491constructorimpl(j13)));
        }
        if (j13 < 0) {
            return Long.compare(j11 ^ Long.MIN_VALUE, j12 ^ Long.MIN_VALUE) <= 0 ? j12 : ULong.m74491constructorimpl(j12 + m75523differenceModulosambcqE(j11, j12, ULong.m74491constructorimpl(-j13)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    /* renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m75525getProgressionLastElementNkh28Cs(int i11, int i12, int i13) {
        if (i13 > 0) {
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) < 0) {
                return UInt.m74412constructorimpl(i12 - m75522differenceModuloWZ9TVnA(i12, i11, UInt.m74412constructorimpl(i13)));
            }
        } else {
            if (i13 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compare(i11 ^ Integer.MIN_VALUE, i12 ^ Integer.MIN_VALUE) > 0) {
                return UInt.m74412constructorimpl(i12 + m75522differenceModuloWZ9TVnA(i11, i12, UInt.m74412constructorimpl(-i13)));
            }
        }
        return i12;
    }
}
