package p315j$.time.temporal;

import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.DateTimeException;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.format.C16949C;
import p315j$.time.format.ResolverStyle;

/* renamed from: j$.time.temporal.j */
/* loaded from: classes2.dex */
public enum EnumC17002j implements TemporalField {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* renamed from: a */
    public final transient String f49639a;

    /* renamed from: b */
    public final transient C17011s f49640b;

    /* renamed from: c */
    public final transient long f49641c;

    @Override // p315j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }

    static {
        EnumC16993a enumC16993a = EnumC16993a.NANOS;
    }

    EnumC17002j(String str, long j11) {
        this.f49639a = str;
        this.f49640b = C17011s.m56239f((-365243219162L) + j11, 365241780471L + j11);
        this.f49641c = j11;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: B */
    public final InterfaceC17004l mo56221B(InterfaceC17004l interfaceC17004l, long j11) {
        if (!this.f49640b.m56245e(j11)) {
            throw new DateTimeException("Invalid value: " + this.f49639a + " " + j11);
        }
        return interfaceC17004l.mo55996b(ChronoField.EPOCH_DAY, AbstractC16906a.m55940W(j11, this.f49641c));
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: m */
    public final C17011s mo56227m() {
        return this.f49640b;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: h */
    public final boolean mo56224h(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo55985d(ChronoField.EPOCH_DAY);
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: i */
    public final C17011s mo56225i(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.mo55985d(ChronoField.EPOCH_DAY)) {
            return this.f49640b;
        }
        throw new DateTimeException("Unsupported field: " + this);
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: w */
    public final long mo56228w(TemporalAccessor temporalAccessor) {
        return temporalAccessor.mo55983B(ChronoField.EPOCH_DAY) + this.f49641c;
    }

    @Override // p315j$.time.temporal.TemporalField
    /* renamed from: j */
    public final TemporalAccessor mo56226j(Map map, C16949C c16949c, ResolverStyle resolverStyle) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        InterfaceC16927j interfaceC16927jM55931N = AbstractC16906a.m55931N(c16949c);
        ResolverStyle resolverStyle2 = ResolverStyle.LENIENT;
        long j11 = this.f49641c;
        if (resolverStyle == resolverStyle2) {
            return interfaceC16927jM55931N.mo56084g(AbstractC16906a.m55940W(jLongValue, j11));
        }
        this.f49640b.m56242b(this, jLongValue);
        return interfaceC16927jM55931N.mo56084g(jLongValue - j11);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f49639a;
    }
}
