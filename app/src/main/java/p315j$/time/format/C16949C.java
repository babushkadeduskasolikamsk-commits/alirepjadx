package p315j$.time.format;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.AbstractC16909b;
import p315j$.time.C16986n;
import p315j$.time.DateTimeException;
import p315j$.time.Instant;
import p315j$.time.LocalDate;
import p315j$.time.LocalTime;
import p315j$.time.ZoneId;
import p315j$.time.ZoneOffset;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17010r;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* renamed from: j$.time.format.C */
/* loaded from: classes2.dex */
public final class C16949C implements TemporalAccessor {

    /* renamed from: b */
    public ZoneId f49491b;

    /* renamed from: c */
    public InterfaceC16927j f49492c;

    /* renamed from: d */
    public boolean f49493d;

    /* renamed from: e */
    public ResolverStyle f49494e;

    /* renamed from: f */
    public ChronoLocalDate f49495f;

    /* renamed from: g */
    public LocalTime f49496g;

    /* renamed from: a */
    public final Map f49490a = new HashMap();

    /* renamed from: h */
    public C16986n f49497h = C16986n.f49606d;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC17008p.m56234a(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final /* synthetic */ C17011s mo55987j(TemporalField temporalField) {
        return AbstractC17008p.m56237d(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final boolean mo55985d(TemporalField temporalField) {
        if (((HashMap) this.f49490a).containsKey(temporalField)) {
            return true;
        }
        ChronoLocalDate chronoLocalDate = this.f49495f;
        if (chronoLocalDate != null && chronoLocalDate.mo55985d(temporalField)) {
            return true;
        }
        LocalTime localTime = this.f49496g;
        if (localTime == null || !localTime.mo55985d(temporalField)) {
            return (temporalField == null || (temporalField instanceof ChronoField) || !temporalField.mo56224h(this)) ? false : true;
        }
        return true;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final long mo55983B(TemporalField temporalField) {
        Objects.requireNonNull(temporalField, "field");
        Long l11 = (Long) ((HashMap) this.f49490a).get(temporalField);
        if (l11 != null) {
            return l11.longValue();
        }
        ChronoLocalDate chronoLocalDate = this.f49495f;
        if (chronoLocalDate != null && chronoLocalDate.mo55985d(temporalField)) {
            return this.f49495f.mo55983B(temporalField);
        }
        LocalTime localTime = this.f49496g;
        if (localTime != null && localTime.mo55985d(temporalField)) {
            return this.f49496g.mo55983B(temporalField);
        }
        if (temporalField instanceof ChronoField) {
            throw new C17010r(AbstractC16909b.m56079a("Unsupported field: ", temporalField));
        }
        return temporalField.mo56228w(this);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final Object mo55984D(TemporalQuery temporalQuery) {
        if (temporalQuery == AbstractC17008p.f49645a) {
            return this.f49491b;
        }
        if (temporalQuery == AbstractC17008p.f49646b) {
            return this.f49492c;
        }
        if (temporalQuery == AbstractC17008p.f49650f) {
            ChronoLocalDate chronoLocalDate = this.f49495f;
            if (chronoLocalDate != null) {
                return LocalDate.m56001O(chronoLocalDate);
            }
            return null;
        }
        if (temporalQuery == AbstractC17008p.f49651g) {
            return this.f49496g;
        }
        if (temporalQuery == AbstractC17008p.f49648d) {
            Long l11 = (Long) ((HashMap) this.f49490a).get(ChronoField.OFFSET_SECONDS);
            if (l11 != null) {
                return ZoneOffset.ofTotalSeconds(l11.intValue());
            }
            ZoneId zoneId = this.f49491b;
            return zoneId instanceof ZoneOffset ? zoneId : temporalQuery.queryFrom(this);
        }
        if (temporalQuery == AbstractC17008p.f49649e) {
            return temporalQuery.queryFrom(this);
        }
        if (temporalQuery == AbstractC17008p.f49647c) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    /* renamed from: t */
    public final void m56151t(TemporalField temporalField, ChronoField chronoField, Long l11) {
        Long l12 = (Long) ((HashMap) this.f49490a).put(chronoField, l11);
        if (l12 == null || l12.longValue() == l11.longValue()) {
            return;
        }
        throw new DateTimeException("Conflict found: " + chronoField + " " + l12 + " differs from " + chronoField + " " + l11 + " while resolving  " + temporalField);
    }

    /* renamed from: k */
    public final void m56145k() {
        if (((HashMap) this.f49490a).containsKey(ChronoField.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f49491b;
            if (zoneId != null) {
                m56146l(zoneId);
                return;
            }
            Long l11 = (Long) ((HashMap) this.f49490a).get(ChronoField.OFFSET_SECONDS);
            if (l11 != null) {
                m56146l(ZoneOffset.ofTotalSeconds(l11.intValue()));
            }
        }
    }

    /* renamed from: l */
    public final void m56146l(ZoneId zoneId) {
        Map map = this.f49490a;
        ChronoField chronoField = ChronoField.INSTANT_SECONDS;
        m56150s(this.f49492c.mo56082I(Instant.m55992M(((Long) ((HashMap) map).remove(chronoField)).longValue(), 0), zoneId).mo56075e());
        m56151t(chronoField, ChronoField.SECOND_OF_DAY, Long.valueOf(r5.toLocalTime().toSecondOfDay()));
    }

    /* renamed from: s */
    public final void m56150s(ChronoLocalDate chronoLocalDate) {
        ChronoLocalDate chronoLocalDate2 = this.f49495f;
        if (chronoLocalDate2 != null) {
            if (chronoLocalDate == null || chronoLocalDate2.equals(chronoLocalDate)) {
                return;
            }
            throw new DateTimeException("Conflict found: Fields resolved to two different dates: " + this.f49495f + " " + chronoLocalDate);
        }
        if (chronoLocalDate != null) {
            if (!this.f49492c.equals(chronoLocalDate.mo56020a())) {
                throw new DateTimeException("ChronoLocalDate must use the effective parsed chronology: " + this.f49492c);
            }
            this.f49495f = chronoLocalDate;
        }
    }

    /* renamed from: p */
    public final void m56148p() {
        Map map = this.f49490a;
        ChronoField chronoField = ChronoField.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(chronoField)) {
            long jLongValue = ((Long) ((HashMap) this.f49490a).remove(chronoField)).longValue();
            ResolverStyle resolverStyle = this.f49494e;
            if (resolverStyle == ResolverStyle.STRICT || (resolverStyle == ResolverStyle.SMART && jLongValue != 0)) {
                chronoField.m56222D(jLongValue);
            }
            ChronoField chronoField2 = ChronoField.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            m56151t(chronoField, chronoField2, Long.valueOf(jLongValue));
        }
        Map map2 = this.f49490a;
        ChronoField chronoField3 = ChronoField.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(chronoField3)) {
            long jLongValue2 = ((Long) ((HashMap) this.f49490a).remove(chronoField3)).longValue();
            ResolverStyle resolverStyle2 = this.f49494e;
            if (resolverStyle2 == ResolverStyle.STRICT || (resolverStyle2 == ResolverStyle.SMART && jLongValue2 != 0)) {
                chronoField3.m56222D(jLongValue2);
            }
            m56151t(chronoField3, ChronoField.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        Map map3 = this.f49490a;
        ChronoField chronoField4 = ChronoField.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(chronoField4)) {
            Map map4 = this.f49490a;
            ChronoField chronoField5 = ChronoField.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(chronoField5)) {
                long jLongValue3 = ((Long) ((HashMap) this.f49490a).remove(chronoField4)).longValue();
                long jLongValue4 = ((Long) ((HashMap) this.f49490a).remove(chronoField5)).longValue();
                if (this.f49494e == ResolverStyle.LENIENT) {
                    m56151t(chronoField4, ChronoField.HOUR_OF_DAY, Long.valueOf(AbstractC16906a.m55933P(AbstractC16906a.m55939V(jLongValue3, 12), jLongValue4)));
                } else {
                    chronoField4.m56222D(jLongValue3);
                    chronoField5.m56222D(jLongValue3);
                    m56151t(chronoField4, ChronoField.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        Map map5 = this.f49490a;
        ChronoField chronoField6 = ChronoField.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(chronoField6)) {
            long jLongValue5 = ((Long) ((HashMap) this.f49490a).remove(chronoField6)).longValue();
            if (this.f49494e != ResolverStyle.LENIENT) {
                chronoField6.m56222D(jLongValue5);
            }
            m56151t(chronoField6, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            m56151t(chronoField6, ChronoField.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            m56151t(chronoField6, ChronoField.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / 1000000000) % 60));
            m56151t(chronoField6, ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue5 % 1000000000));
        }
        Map map6 = this.f49490a;
        ChronoField chronoField7 = ChronoField.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(chronoField7)) {
            long jLongValue6 = ((Long) ((HashMap) this.f49490a).remove(chronoField7)).longValue();
            if (this.f49494e != ResolverStyle.LENIENT) {
                chronoField7.m56222D(jLongValue6);
            }
            m56151t(chronoField7, ChronoField.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            m56151t(chronoField7, ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        Map map7 = this.f49490a;
        ChronoField chronoField8 = ChronoField.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(chronoField8)) {
            long jLongValue7 = ((Long) ((HashMap) this.f49490a).remove(chronoField8)).longValue();
            if (this.f49494e != ResolverStyle.LENIENT) {
                chronoField8.m56222D(jLongValue7);
            }
            m56151t(chronoField8, ChronoField.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            m56151t(chronoField8, ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        Map map8 = this.f49490a;
        ChronoField chronoField9 = ChronoField.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(chronoField9)) {
            long jLongValue8 = ((Long) ((HashMap) this.f49490a).remove(chronoField9)).longValue();
            if (this.f49494e != ResolverStyle.LENIENT) {
                chronoField9.m56222D(jLongValue8);
            }
            m56151t(chronoField9, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            m56151t(chronoField9, ChronoField.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            m56151t(chronoField9, ChronoField.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        Map map9 = this.f49490a;
        ChronoField chronoField10 = ChronoField.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(chronoField10)) {
            long jLongValue9 = ((Long) ((HashMap) this.f49490a).remove(chronoField10)).longValue();
            if (this.f49494e != ResolverStyle.LENIENT) {
                chronoField10.m56222D(jLongValue9);
            }
            m56151t(chronoField10, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            m56151t(chronoField10, ChronoField.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        Map map10 = this.f49490a;
        ChronoField chronoField11 = ChronoField.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(chronoField11)) {
            long jLongValue10 = ((Long) ((HashMap) this.f49490a).get(chronoField11)).longValue();
            ResolverStyle resolverStyle3 = this.f49494e;
            ResolverStyle resolverStyle4 = ResolverStyle.LENIENT;
            if (resolverStyle3 != resolverStyle4) {
                chronoField11.m56222D(jLongValue10);
            }
            Map map11 = this.f49490a;
            ChronoField chronoField12 = ChronoField.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(chronoField12)) {
                long jLongValue11 = ((Long) ((HashMap) this.f49490a).remove(chronoField12)).longValue();
                if (this.f49494e != resolverStyle4) {
                    chronoField12.m56222D(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                m56151t(chronoField12, chronoField11, Long.valueOf(jLongValue10));
            }
            Map map12 = this.f49490a;
            ChronoField chronoField13 = ChronoField.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(chronoField13)) {
                long jLongValue12 = ((Long) ((HashMap) this.f49490a).remove(chronoField13)).longValue();
                if (this.f49494e != resolverStyle4) {
                    chronoField13.m56222D(jLongValue12);
                }
                m56151t(chronoField13, chronoField11, Long.valueOf((jLongValue10 % 1000000) + (jLongValue12 * 1000000)));
            }
        }
        Map map13 = this.f49490a;
        ChronoField chronoField14 = ChronoField.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(chronoField14)) {
            Map map14 = this.f49490a;
            ChronoField chronoField15 = ChronoField.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(chronoField15)) {
                Map map15 = this.f49490a;
                ChronoField chronoField16 = ChronoField.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(chronoField16) && ((HashMap) this.f49490a).containsKey(chronoField11)) {
                    m56147m(((Long) ((HashMap) this.f49490a).remove(chronoField14)).longValue(), ((Long) ((HashMap) this.f49490a).remove(chronoField15)).longValue(), ((Long) ((HashMap) this.f49490a).remove(chronoField16)).longValue(), ((Long) ((HashMap) this.f49490a).remove(chronoField11)).longValue());
                }
            }
        }
    }

    /* renamed from: m */
    public final void m56147m(long j11, long j12, long j13, long j14) {
        if (this.f49494e == ResolverStyle.LENIENT) {
            long jM55933P = AbstractC16906a.m55933P(AbstractC16906a.m55933P(AbstractC16906a.m55933P(AbstractC16906a.m55939V(j11, 3600000000000L), AbstractC16906a.m55939V(j12, 60000000000L)), AbstractC16906a.m55939V(j13, 1000000000L)), j14);
            m56149r(LocalTime.ofNanoOfDay(AbstractC16906a.m55937T(jM55933P, 86400000000000L)), C16986n.m56208a(0, 0, (int) AbstractC16906a.m55938U(jM55933P, 86400000000000L)));
            return;
        }
        ChronoField chronoField = ChronoField.MINUTE_OF_HOUR;
        int iM56241a = chronoField.f49626b.m56241a(chronoField, j12);
        ChronoField chronoField2 = ChronoField.NANO_OF_SECOND;
        int iM56241a2 = chronoField2.f49626b.m56241a(chronoField2, j14);
        if (this.f49494e == ResolverStyle.SMART && j11 == 24 && iM56241a == 0 && j13 == 0 && iM56241a2 == 0) {
            m56149r(LocalTime.f49397e, C16986n.m56208a(0, 0, 1));
            return;
        }
        ChronoField chronoField3 = ChronoField.HOUR_OF_DAY;
        int iM56241a3 = chronoField3.f49626b.m56241a(chronoField3, j11);
        ChronoField chronoField4 = ChronoField.SECOND_OF_MINUTE;
        m56149r(LocalTime.m56046of(iM56241a3, iM56241a, chronoField4.f49626b.m56241a(chronoField4, j13), iM56241a2), C16986n.f49606d);
    }

    /* renamed from: r */
    public final void m56149r(LocalTime localTime, C16986n c16986n) {
        LocalTime localTime2 = this.f49496g;
        if (localTime2 != null) {
            if (!localTime2.equals(localTime)) {
                throw new DateTimeException("Conflict found: Fields resolved to different times: " + this.f49496g + " " + localTime);
            }
            C16986n c16986n2 = this.f49497h;
            c16986n2.getClass();
            C16986n c16986n3 = C16986n.f49606d;
            if (c16986n2 != c16986n3 && c16986n != c16986n3 && !this.f49497h.equals(c16986n)) {
                throw new DateTimeException("Conflict found: Fields resolved to different excess periods: " + this.f49497h + " " + c16986n);
            }
            this.f49497h = c16986n;
            return;
        }
        this.f49496g = localTime;
        this.f49497h = c16986n;
    }

    /* renamed from: g */
    public final void m56144g(TemporalAccessor temporalAccessor) {
        Iterator it = ((HashMap) this.f49490a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            TemporalField temporalField = (TemporalField) entry.getKey();
            if (temporalAccessor.mo55985d(temporalField)) {
                try {
                    long jMo55983B = temporalAccessor.mo55983B(temporalField);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (jMo55983B != jLongValue) {
                        throw new DateTimeException("Conflict found: Field " + temporalField + " " + jMo55983B + " differs from " + temporalField + " " + jLongValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(this.f49490a);
        sb2.append(',');
        sb2.append(this.f49492c);
        if (this.f49491b != null) {
            sb2.append(',');
            sb2.append(this.f49491b);
        }
        if (this.f49495f != null || this.f49496g != null) {
            sb2.append(" resolved to ");
            ChronoLocalDate chronoLocalDate = this.f49495f;
            if (chronoLocalDate != null) {
                sb2.append(chronoLocalDate);
                if (this.f49496g != null) {
                    sb2.append('T');
                    sb2.append(this.f49496g);
                }
            } else {
                sb2.append(this.f49496g);
            }
        }
        return sb2.toString();
    }
}
