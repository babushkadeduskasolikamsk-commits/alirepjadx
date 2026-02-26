package p315j$.time.chrono;

import java.io.Serializable;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.AbstractC16909b;
import p315j$.time.LocalTime;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16993a;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17007o;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;

/* renamed from: j$.time.chrono.c */
/* loaded from: classes2.dex */
public abstract class AbstractC16920c implements ChronoLocalDate, InterfaceC17004l, InterfaceC17005m, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final /* synthetic */ Object mo55984D(TemporalQuery temporalQuery) {
        return AbstractC16906a.m55965v(this, temporalQuery);
    }

    /* renamed from: N */
    public abstract ChronoLocalDate mo56093N(long j11);

    /* renamed from: O */
    public abstract ChronoLocalDate mo56094O(long j11);

    /* renamed from: P */
    public abstract ChronoLocalDate mo56095P(long j11);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ChronoLocalDate chronoLocalDate) {
        return AbstractC16906a.m55951h(this, chronoLocalDate);
    }

    @Override // p315j$.time.chrono.ChronoLocalDate, p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public /* synthetic */ boolean mo55985d(TemporalField temporalField) {
        return AbstractC16906a.m55962s(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public /* synthetic */ C17011s mo55987j(TemporalField temporalField) {
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final /* synthetic */ InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return AbstractC16906a.m55944a(this, interfaceC17004l);
    }

    /* renamed from: M */
    public static ChronoLocalDate m56106M(InterfaceC16927j interfaceC16927j, InterfaceC17004l interfaceC17004l) {
        ChronoLocalDate chronoLocalDate = (ChronoLocalDate) interfaceC17004l;
        if (interfaceC16927j.equals(chronoLocalDate.mo56020a())) {
            return chronoLocalDate;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + interfaceC16927j.getId() + ", actual: " + chronoLocalDate.mo56020a().getId());
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: C */
    public ChronoLocalDateTime mo56007C(LocalTime localTime) {
        return new C16922e(this, localTime);
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    public ChronoLocalDate mo55997c(long j11, InterfaceC17009q interfaceC17009q) {
        boolean z11 = interfaceC17009q instanceof EnumC16993a;
        if (!z11) {
            if (!z11) {
                return m56106M(mo56020a(), interfaceC17009q.mo56229h(this, j11));
            }
            throw new C17010r("Unsupported unit: " + interfaceC17009q);
        }
        switch (AbstractC16919b.f49433a[((EnumC16993a) interfaceC17009q).ordinal()]) {
            case 1:
                return mo56093N(j11);
            case 2:
                return mo56093N(AbstractC16906a.m55939V(j11, 7));
            case 3:
                return mo56094O(j11);
            case 4:
                return mo56095P(j11);
            case 5:
                return mo56095P(AbstractC16906a.m55939V(j11, 10));
            case 6:
                return mo56095P(AbstractC16906a.m55939V(j11, 100));
            case 7:
                return mo56095P(AbstractC16906a.m55939V(j11, 1000));
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return mo55996b((TemporalField) chronoField, AbstractC16906a.m55933P(mo55983B(chronoField), j11));
            default:
                throw new C17010r("Unsupported unit: " + interfaceC17009q);
        }
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: E */
    public InterfaceC16928k mo56008E() {
        return mo56020a().mo56090s(AbstractC17008p.m56234a(this, ChronoField.ERA));
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: o */
    public boolean mo56026o() {
        return mo56020a().mo56083K(mo55983B(ChronoField.YEAR));
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: J */
    public int mo56010J() {
        return mo56026o() ? 366 : 365;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDate) && AbstractC16906a.m55951h(this, (ChronoLocalDate) obj) == 0;
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        long epochDay = toEpochDay();
        return mo56020a().hashCode() ^ ((int) (epochDay ^ (epochDay >>> 32)));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: v */
    public ChronoLocalDate mo56028v(InterfaceC17005m interfaceC17005m) {
        return m56106M(mo56020a(), interfaceC17005m.mo55988m(this));
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public final String toString() {
        long jMo55983B = mo55983B(ChronoField.YEAR_OF_ERA);
        long jMo55983B2 = mo55983B(ChronoField.MONTH_OF_YEAR);
        long jMo55983B3 = mo55983B(ChronoField.DAY_OF_MONTH);
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(mo56020a().toString());
        sb2.append(" ");
        sb2.append(mo56008E());
        sb2.append(" ");
        sb2.append(jMo55983B);
        sb2.append(jMo55983B2 < 10 ? "-0" : "-");
        sb2.append(jMo55983B2);
        sb2.append(jMo55983B3 < 10 ? "-0" : "-");
        sb2.append(jMo55983B3);
        return sb2.toString();
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    public ChronoLocalDate mo55996b(TemporalField temporalField, long j11) {
        if (temporalField instanceof ChronoField) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        return m56106M(mo56020a(), temporalField.mo56221B(this, j11));
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    /* renamed from: G */
    public ChronoLocalDate mo56009G(InterfaceC17007o interfaceC17007o) {
        return m56106M(mo56020a(), interfaceC17007o.mo55991h(this));
    }

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: q */
    public ChronoLocalDate mo55999w(long j11, InterfaceC17009q interfaceC17009q) {
        return m56106M(mo56020a(), AbstractC17008p.m56235b(this, j11, interfaceC17009q));
    }

    @Override // p315j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        return mo55983B(ChronoField.EPOCH_DAY);
    }
}
