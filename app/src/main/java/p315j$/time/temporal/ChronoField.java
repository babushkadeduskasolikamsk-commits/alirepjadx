package p315j$.time.temporal;

import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.time.format.C16949C;
import p315j$.time.format.ResolverStyle;

/* loaded from: classes2.dex */
public enum ChronoField implements TemporalField {
    NANO_OF_SECOND("NanoOfSecond", C17011s.m56239f(0, 999999999)),
    NANO_OF_DAY("NanoOfDay", C17011s.m56239f(0, 86399999999999L)),
    MICRO_OF_SECOND("MicroOfSecond", C17011s.m56239f(0, 999999)),
    MICRO_OF_DAY("MicroOfDay", C17011s.m56239f(0, 86399999999L)),
    MILLI_OF_SECOND("MilliOfSecond", C17011s.m56239f(0, 999)),
    MILLI_OF_DAY("MilliOfDay", C17011s.m56239f(0, 86399999)),
    SECOND_OF_MINUTE("SecondOfMinute", C17011s.m56239f(0, 59), 0),
    SECOND_OF_DAY("SecondOfDay", C17011s.m56239f(0, 86399)),
    MINUTE_OF_HOUR("MinuteOfHour", C17011s.m56239f(0, 59), 0),
    MINUTE_OF_DAY("MinuteOfDay", C17011s.m56239f(0, 1439)),
    HOUR_OF_AMPM("HourOfAmPm", C17011s.m56239f(0, 11)),
    CLOCK_HOUR_OF_AMPM("ClockHourOfAmPm", C17011s.m56239f(1, 12)),
    HOUR_OF_DAY("HourOfDay", C17011s.m56239f(0, 23), 0),
    CLOCK_HOUR_OF_DAY("ClockHourOfDay", C17011s.m56239f(1, 24)),
    AMPM_OF_DAY("AmPmOfDay", C17011s.m56239f(0, 1), 0),
    DAY_OF_WEEK("DayOfWeek", C17011s.m56239f(1, 7), 0),
    ALIGNED_DAY_OF_WEEK_IN_MONTH("AlignedDayOfWeekInMonth", C17011s.m56239f(1, 7)),
    ALIGNED_DAY_OF_WEEK_IN_YEAR("AlignedDayOfWeekInYear", C17011s.m56239f(1, 7)),
    DAY_OF_MONTH("DayOfMonth", C17011s.m56240g(1, 28, 31), 0),
    DAY_OF_YEAR("DayOfYear", C17011s.m56240g(1, 365, 366)),
    EPOCH_DAY("EpochDay", C17011s.m56239f(-365243219162L, 365241780471L)),
    ALIGNED_WEEK_OF_MONTH("AlignedWeekOfMonth", C17011s.m56240g(1, 4, 5)),
    ALIGNED_WEEK_OF_YEAR("AlignedWeekOfYear", C17011s.m56239f(1, 53)),
    MONTH_OF_YEAR("MonthOfYear", C17011s.m56239f(1, 12), 0),
    PROLEPTIC_MONTH("ProlepticMonth", C17011s.m56239f(-11999999988L, 11999999999L)),
    YEAR_OF_ERA("YearOfEra", C17011s.m56240g(1, 999999999, 1000000000)),
    YEAR("Year", C17011s.m56239f(-999999999, 999999999), 0),
    ERA("Era", C17011s.m56239f(0, 1), 0),
    INSTANT_SECONDS("InstantSeconds", C17011s.m56239f(Long.MIN_VALUE, LongCompanionObject.MAX_VALUE)),
    OFFSET_SECONDS("OffsetSeconds", C17011s.m56239f(-64800, 64800));


    /* renamed from: a */
    public final String f49625a;

    /* renamed from: b */
    public final C17011s f49626b;

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: j */
    public final /* synthetic */ TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle) {
        return null;
    }

    static {
        EnumC16993a enumC16993a = EnumC16993a.NANOS;
    }

    ChronoField(String str, C17011s c17011s) {
        this.f49625a = str;
        this.f49626b = c17011s;
    }

    ChronoField(String str, C17011s c17011s, int i11) {
        this.f49625a = str;
        this.f49626b = c17011s;
    }

    /* renamed from: D */
    public final void m56222D(long j11) {
        this.f49626b.m56242b(this, j11);
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: m */
    public final C17011s mo56227m() {
        return this.f49626b;
    }

    @Override // p315j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return ordinal() >= DAY_OF_WEEK.ordinal() && ordinal() <= ERA.ordinal();
    }

    /* renamed from: M */
    public final boolean m56223M() {
        return ordinal() < DAY_OF_WEEK.ordinal();
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: h */
    public final boolean mo56224h(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo55985d(this);
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: i */
    public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo55987j(this);
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: w */
    public final long mo56228w(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo55983B(this);
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: B */
    public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
        return interfaceC17004l.mo55996b(this, j11);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f49625a;
    }
}
