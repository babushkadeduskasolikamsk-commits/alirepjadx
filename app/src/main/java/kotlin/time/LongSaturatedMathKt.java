package kotlin.time;

import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\b\u001a\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0014\u001a%\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u001b\u001a\u00020\u001c*\u00020\u0001H\u0080\b¨\u0006\u001d"}, m57991d2 = {"saturatingAdd", "", "value", "unit", "Lkotlin/time/DurationUnit;", "duration", "Lkotlin/time/Duration;", "saturatingAdd-NuflL3o", "(JLkotlin/time/DurationUnit;J)J", "checkInfiniteSumDefined", "durationInUnit", "checkInfiniteSumDefined-PjuGub4", "(JJJ)J", "saturatingAddInHalves", "saturatingAddInHalves-NuflL3o", "infinityOfSign", "(J)J", "saturatingDiff", "valueNs", AerWebViewHeaders.HEADER_KEY_ORIGIN, "(JJLkotlin/time/DurationUnit;)J", "saturatingOriginsDiff", "origin1", "origin2", "saturatingFiniteDiff", "value1", "value2", "isSaturated", "", "kotlin-stdlib"}, m57992k = 2, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nlongSaturatedMath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,81:1\n80#1:82\n80#1:83\n80#1:84\n80#1:85\n80#1:86\n80#1:87\n*S KotlinDebug\n*F\n+ 1 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n14#1:82\n17#1:83\n36#1:84\n46#1:85\n53#1:86\n57#1:87\n*E\n"})
/* loaded from: classes3.dex */
public final class LongSaturatedMathKt {
    /* renamed from: checkInfiniteSumDefined-PjuGub4, reason: not valid java name */
    private static final long m75757checkInfiniteSumDefinedPjuGub4(long j11, long j12, long j13) {
        if (!Duration.m75681isInfiniteimpl(j12) || (j11 ^ j13) >= 0) {
            return j11;
        }
        throw new IllegalArgumentException("Summing infinities of different signs");
    }

    private static final long infinityOfSign(long j11) {
        Duration.Companion companion = Duration.INSTANCE;
        return j11 < 0 ? companion.m75746getNEG_INFINITEUwyO8pc$kotlin_stdlib() : companion.m75745getINFINITEUwyO8pc();
    }

    public static final boolean isSaturated(long j11) {
        return ((j11 - 1) | 1) == LongCompanionObject.MAX_VALUE;
    }

    /* renamed from: saturatingAdd-NuflL3o, reason: not valid java name */
    public static final long m75758saturatingAddNuflL3o(long j11, @NotNull DurationUnit unit, long j12) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        long jM75695toLongimpl = Duration.m75695toLongimpl(j12, unit);
        if (((j11 - 1) | 1) == LongCompanionObject.MAX_VALUE) {
            return m75757checkInfiniteSumDefinedPjuGub4(j11, j12, jM75695toLongimpl);
        }
        if (((jM75695toLongimpl - 1) | 1) == LongCompanionObject.MAX_VALUE) {
            return m75759saturatingAddInHalvesNuflL3o(j11, unit, j12);
        }
        long j13 = j11 + jM75695toLongimpl;
        if (((j11 ^ j13) & (jM75695toLongimpl ^ j13)) >= 0) {
            return j13;
        }
        if (j11 < 0) {
            return Long.MIN_VALUE;
        }
        return LongCompanionObject.MAX_VALUE;
    }

    /* renamed from: saturatingAddInHalves-NuflL3o, reason: not valid java name */
    private static final long m75759saturatingAddInHalvesNuflL3o(long j11, DurationUnit durationUnit, long j12) {
        long jM75659divUwyO8pc = Duration.m75659divUwyO8pc(j12, 2);
        long jM75695toLongimpl = Duration.m75695toLongimpl(jM75659divUwyO8pc, durationUnit);
        return (1 | (jM75695toLongimpl - 1)) == LongCompanionObject.MAX_VALUE ? jM75695toLongimpl : m75758saturatingAddNuflL3o(m75758saturatingAddNuflL3o(j11, durationUnit, jM75659divUwyO8pc), durationUnit, Duration.m75684minusLRDsOJo(j12, jM75659divUwyO8pc));
    }

    public static final long saturatingDiff(long j11, long j12, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (1 | (j12 - 1)) == LongCompanionObject.MAX_VALUE ? Duration.m75700unaryMinusUwyO8pc(infinityOfSign(j12)) : saturatingFiniteDiff(j11, j12, unit);
    }

    private static final long saturatingFiniteDiff(long j11, long j12, DurationUnit durationUnit) {
        long j13 = j11 - j12;
        if (((j13 ^ j11) & (~(j13 ^ j12))) >= 0) {
            return DurationKt.toDuration(j13, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.m75700unaryMinusUwyO8pc(infinityOfSign(j13));
        }
        long jConvertDurationUnit = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, durationUnit2, durationUnit);
        long j14 = (j11 / jConvertDurationUnit) - (j12 / jConvertDurationUnit);
        long j15 = (j11 % jConvertDurationUnit) - (j12 % jConvertDurationUnit);
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m75685plusLRDsOJo(DurationKt.toDuration(j14, durationUnit2), DurationKt.toDuration(j15, durationUnit));
    }

    public static final long saturatingOriginsDiff(long j11, long j12, @NotNull DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return ((j12 - 1) | 1) == LongCompanionObject.MAX_VALUE ? j11 == j12 ? Duration.INSTANCE.m75747getZEROUwyO8pc() : Duration.m75700unaryMinusUwyO8pc(infinityOfSign(j12)) : (1 | (j11 - 1)) == LongCompanionObject.MAX_VALUE ? infinityOfSign(j11) : saturatingFiniteDiff(j11, j12, unit);
    }
}
