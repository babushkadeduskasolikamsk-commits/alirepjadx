package p315j$.time.format;

import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.LocalDateTime;
import p315j$.time.ZoneOffset;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.format.h */
/* loaded from: classes2.dex */
public final class C16960h implements InterfaceC16957e {
    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        Long lM56199a = c16976x.m56199a(ChronoField.INSTANT_SECONDS);
        TemporalAccessor temporalAccessor = c16976x.f49588a;
        ChronoField chronoField = ChronoField.NANO_OF_SECOND;
        Long lValueOf = temporalAccessor.mo55985d(chronoField) ? Long.valueOf(temporalAccessor.mo55983B(chronoField)) : null;
        int i11 = 0;
        if (lM56199a == null) {
            return false;
        }
        long jLongValue = lM56199a.longValue();
        int iM56241a = chronoField.f49626b.m56241a(chronoField, lValueOf != null ? lValueOf.longValue() : 0L);
        if (jLongValue >= -62167219200L) {
            long j11 = jLongValue - 253402300800L;
            long jM55938U = 1 + AbstractC16906a.m55938U(j11, 315569520000L);
            LocalDateTime localDateTimeM56030P = LocalDateTime.m56030P(AbstractC16906a.m55937T(j11, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (jM55938U > 0) {
                sb2.append('+');
                sb2.append(jM55938U);
            }
            sb2.append(localDateTimeM56030P);
            if (localDateTimeM56030P.getSecond() == 0) {
                sb2.append(":00");
            }
        } else {
            long j12 = jLongValue + 62167219200L;
            long j13 = j12 / 315569520000L;
            long j14 = j12 % 315569520000L;
            LocalDateTime localDateTimeM56030P2 = LocalDateTime.m56030P(j14 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb2.length();
            sb2.append(localDateTimeM56030P2);
            if (localDateTimeM56030P2.getSecond() == 0) {
                sb2.append(":00");
            }
            if (j13 < 0) {
                if (localDateTimeM56030P2.getYear() == -10000) {
                    sb2.replace(length, length + 2, Long.toString(j13 - 1));
                } else if (j14 == 0) {
                    sb2.insert(length, j13);
                } else {
                    sb2.insert(length + 1, Math.abs(j13));
                }
            }
        }
        if (iM56241a > 0) {
            sb2.append('.');
            int i12 = 100000000;
            while (true) {
                if (iM56241a <= 0 && i11 % 3 == 0 && i11 >= -2) {
                    break;
                }
                int i13 = iM56241a / i12;
                sb2.append((char) (i13 + 48));
                iM56241a -= i13 * i12;
                i12 /= 10;
                i11++;
            }
        }
        sb2.append('Z');
        return true;
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        int i12;
        int i13;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.m56154a(DateTimeFormatter.ISO_LOCAL_DATE);
        dateTimeFormatterBuilder.m56157d('T');
        ChronoField chronoField = ChronoField.HOUR_OF_DAY;
        dateTimeFormatterBuilder.m56164k(chronoField, 2);
        dateTimeFormatterBuilder.m56157d(':');
        ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
        dateTimeFormatterBuilder.m56164k(chronoField2, 2);
        dateTimeFormatterBuilder.m56157d(':');
        ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
        dateTimeFormatterBuilder.m56164k(chronoField3, 2);
        ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
        int i14 = 0;
        dateTimeFormatterBuilder.m56155b(chronoField4, 0, 9, true);
        dateTimeFormatterBuilder.m56157d('Z');
        C16956d c16956d = dateTimeFormatterBuilder.toFormatter().f49502a;
        if (c16956d.f49530b) {
            c16956d = new C16956d(c16956d.f49529a, false);
        }
        C16974v c16974v2 = new C16974v(c16974v.f49579a);
        c16974v2.f49580b = c16974v.f49580b;
        c16974v2.f49581c = c16974v.f49581c;
        int iMo56171i = c16956d.mo56171i(c16974v2, charSequence, i11);
        if (iMo56171i < 0) {
            return iMo56171i;
        }
        long jLongValue = c16974v2.m56195d(ChronoField.YEAR).longValue();
        int iIntValue = c16974v2.m56195d(ChronoField.MONTH_OF_YEAR).intValue();
        int iIntValue2 = c16974v2.m56195d(ChronoField.DAY_OF_MONTH).intValue();
        int iIntValue3 = c16974v2.m56195d(chronoField).intValue();
        int iIntValue4 = c16974v2.m56195d(chronoField2).intValue();
        Long lM56195d = c16974v2.m56195d(chronoField3);
        Long lM56195d2 = c16974v2.m56195d(chronoField4);
        int iIntValue5 = lM56195d != null ? lM56195d.intValue() : 0;
        int iIntValue6 = lM56195d2 != null ? lM56195d2.intValue() : 0;
        if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
            i13 = iIntValue5;
            i14 = 1;
            i12 = 0;
        } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
            c16974v.m56194c().f49493d = true;
            i12 = iIntValue3;
            i13 = 59;
        } else {
            i12 = iIntValue3;
            i13 = iIntValue5;
        }
        try {
            LocalDateTime localDateTimeM56031of = LocalDateTime.m56031of(((int) jLongValue) % 10000, iIntValue, iIntValue2, i12, iIntValue4, i13, 0);
            return c16974v.m56197f(chronoField4, iIntValue6, i11, c16974v.m56197f(ChronoField.INSTANT_SECONDS, AbstractC16906a.m55969z(localDateTimeM56031of.m56038T(localDateTimeM56031of.f49395a.m56018Y(i14), localDateTimeM56031of.f49396b), ZoneOffset.UTC) + AbstractC16906a.m55939V(jLongValue / 10000, 315569520000L), i11, iMo56171i));
        } catch (RuntimeException unused) {
            return ~i11;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
