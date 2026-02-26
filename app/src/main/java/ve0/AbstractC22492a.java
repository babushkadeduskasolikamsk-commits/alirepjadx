package ve0;

import kotlin.time.Duration;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;

/* renamed from: ve0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22492a {
    /* renamed from: a */
    public static TimeMark m71779a() {
        return m71780b(TimeSource.Monotonic.ValueTimeMark.m75769boximpl(TimeSource.Monotonic.INSTANCE.m75768markNowz9LOYto()));
    }

    /* renamed from: c */
    public static final long m71781c(TimeMark timeMark) {
        return Duration.m75667getInWholeMillisecondsimpl(timeMark.mo75646elapsedNowUwyO8pc());
    }

    /* renamed from: b */
    public static TimeMark m71780b(TimeMark timeMark) {
        return timeMark;
    }
}
