package p315j$.time.format;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p315j$.time.C16944d;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17001i;
import p315j$.time.temporal.AbstractC17003k;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.EnumC16999g;
import p315j$.time.temporal.TemporalField;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class DateTimeFormatterBuilder {

    /* renamed from: h */
    public static final C16944d f49507h = new C16944d(3);

    /* renamed from: i */
    public static final Map f49508i;

    /* renamed from: a */
    public DateTimeFormatterBuilder f49509a;

    /* renamed from: b */
    public final DateTimeFormatterBuilder f49510b;

    /* renamed from: c */
    public final List f49511c;

    /* renamed from: d */
    public final boolean f49512d;

    /* renamed from: e */
    public int f49513e;

    /* renamed from: f */
    public char f49514f;

    /* renamed from: g */
    public int f49515g;

    static {
        HashMap map = new HashMap();
        f49508i = map;
        map.put('G', ChronoField.ERA);
        map.put('y', ChronoField.YEAR_OF_ERA);
        map.put('u', ChronoField.YEAR);
        EnumC16999g enumC16999g = AbstractC17001i.f49634a;
        map.put('Q', enumC16999g);
        map.put('q', enumC16999g);
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        map.put('M', chronoField);
        map.put('L', chronoField);
        map.put('D', ChronoField.DAY_OF_YEAR);
        map.put('d', ChronoField.DAY_OF_MONTH);
        map.put('F', ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        ChronoField chronoField2 = ChronoField.DAY_OF_WEEK;
        map.put('E', chronoField2);
        map.put('c', chronoField2);
        map.put('e', chronoField2);
        map.put('a', ChronoField.AMPM_OF_DAY);
        map.put('H', ChronoField.HOUR_OF_DAY);
        map.put('k', ChronoField.CLOCK_HOUR_OF_DAY);
        map.put('K', ChronoField.HOUR_OF_AMPM);
        map.put('h', ChronoField.CLOCK_HOUR_OF_AMPM);
        map.put('m', ChronoField.MINUTE_OF_HOUR);
        map.put('s', ChronoField.SECOND_OF_MINUTE);
        ChronoField chronoField3 = ChronoField.NANO_OF_SECOND;
        map.put('S', chronoField3);
        map.put('A', ChronoField.MILLI_OF_DAY);
        map.put('n', chronoField3);
        map.put('N', ChronoField.NANO_OF_DAY);
        map.put('g', AbstractC17003k.f49642a);
    }

    public DateTimeFormatterBuilder() {
        this.f49509a = this;
        this.f49511c = new ArrayList();
        this.f49515g = -1;
        this.f49510b = null;
        this.f49512d = false;
    }

    public DateTimeFormatterBuilder(DateTimeFormatterBuilder dateTimeFormatterBuilder) {
        this.f49509a = this;
        this.f49511c = new ArrayList();
        this.f49515g = -1;
        this.f49510b = dateTimeFormatterBuilder;
        this.f49512d = true;
    }

    public DateTimeFormatterBuilder parseCaseInsensitive() {
        m56156c(EnumC16969q.INSENSITIVE);
        return this;
    }

    public DateTimeFormatterBuilder parseDefaulting(TemporalField temporalField, long j11) {
        Objects.requireNonNull(temporalField, "field");
        m56156c(new C16958f(temporalField, j11));
        return this;
    }

    /* renamed from: j */
    public final void m56163j(TemporalField temporalField) {
        Objects.requireNonNull(temporalField, "field");
        m56162i(new C16962j(temporalField, 1, 19, EnumC16950D.NORMAL));
    }

    /* renamed from: k */
    public final void m56164k(TemporalField temporalField, int i11) {
        Objects.requireNonNull(temporalField, "field");
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i11);
        }
        m56162i(new C16962j(temporalField, i11, i11, EnumC16950D.NOT_NEGATIVE));
    }

    /* renamed from: l */
    public final void m56165l(TemporalField temporalField, int i11, int i12, EnumC16950D enumC16950D) {
        if (i11 == i12 && enumC16950D == EnumC16950D.NOT_NEGATIVE) {
            m56164k(temporalField, i12);
            return;
        }
        Objects.requireNonNull(temporalField, "field");
        Objects.requireNonNull(enumC16950D, "signStyle");
        if (i11 < 1 || i11 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i11);
        }
        if (i12 < 1 || i12 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i12);
        }
        if (i12 < i11) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
        }
        m56162i(new C16962j(temporalField, i11, i12, enumC16950D));
    }

    /* renamed from: i */
    public final void m56162i(C16962j c16962j) {
        C16962j c16962jMo56173d;
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f49509a;
        int i11 = dateTimeFormatterBuilder.f49515g;
        if (i11 < 0) {
            dateTimeFormatterBuilder.f49515g = m56156c(c16962j);
            return;
        }
        C16962j c16962j2 = (C16962j) ((ArrayList) dateTimeFormatterBuilder.f49511c).get(i11);
        int i12 = c16962j.f49538b;
        int i13 = c16962j.f49539c;
        if (i12 == i13 && c16962j.f49540d == EnumC16950D.NOT_NEGATIVE) {
            c16962jMo56173d = c16962j2.mo56174e(i13);
            m56156c(c16962j.mo56173d());
            this.f49509a.f49515g = i11;
        } else {
            c16962jMo56173d = c16962j2.mo56173d();
            this.f49509a.f49515g = m56156c(c16962j);
        }
        ((ArrayList) this.f49509a.f49511c).set(i11, c16962jMo56173d);
    }

    /* renamed from: b */
    public final void m56155b(ChronoField chronoField, int i11, int i12, boolean z11) {
        if (i11 == i12 && !z11) {
            m56162i(new C16959g(chronoField, i11, i12, z11));
        } else {
            m56156c(new C16959g(chronoField, i11, i12, z11));
        }
    }

    /* renamed from: h */
    public final void m56161h(TemporalField temporalField, EnumC16951E enumC16951E) {
        Objects.requireNonNull(temporalField, "field");
        Objects.requireNonNull(enumC16951E, "textStyle");
        m56156c(new C16970r(temporalField, enumC16951E, C16947A.f49488c));
    }

    /* renamed from: g */
    public final void m56160g(ChronoField chronoField, Map map) {
        Objects.requireNonNull(chronoField, "field");
        Objects.requireNonNull(map, "textLookup");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        EnumC16951E enumC16951E = EnumC16951E.FULL;
        m56156c(new C16970r(chronoField, enumC16951E, new C16953a(new C16978z(Collections.singletonMap(enumC16951E, linkedHashMap)))));
    }

    public DateTimeFormatterBuilder appendOffsetId() {
        m56156c(C16963k.f49543e);
        return this;
    }

    public DateTimeFormatterBuilder appendOffset(String str, String str2) {
        m56156c(new C16963k(str, str2));
        return this;
    }

    /* renamed from: f */
    public final void m56159f(EnumC16951E enumC16951E) {
        Objects.requireNonNull(enumC16951E, "style");
        if (enumC16951E != EnumC16951E.FULL && enumC16951E != EnumC16951E.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        m56156c(new C16961i(enumC16951E, 0));
    }

    /* renamed from: d */
    public final void m56157d(char c11) {
        m56156c(new C16955c(c11));
    }

    /* renamed from: e */
    public final void m56158e(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            m56156c(new C16955c(str.charAt(0)));
        } else {
            m56156c(new C16961i(str, 1));
        }
    }

    /* renamed from: a */
    public final void m56154a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        C16956d c16956d = dateTimeFormatter.f49502a;
        if (c16956d.f49530b) {
            c16956d = new C16956d(c16956d.f49529a, false);
        }
        m56156c(c16956d);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p315j$.time.format.DateTimeFormatterBuilder appendPattern(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.DateTimeFormatterBuilder.appendPattern(java.lang.String):j$.time.format.DateTimeFormatterBuilder");
    }

    /* renamed from: n */
    public final void m56167n() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f49509a;
        dateTimeFormatterBuilder.f49515g = -1;
        this.f49509a = new DateTimeFormatterBuilder(dateTimeFormatterBuilder);
    }

    /* renamed from: m */
    public final void m56166m() {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f49509a;
        if (dateTimeFormatterBuilder.f49510b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) dateTimeFormatterBuilder.f49511c).size() > 0) {
            DateTimeFormatterBuilder dateTimeFormatterBuilder2 = this.f49509a;
            C16956d c16956d = new C16956d(dateTimeFormatterBuilder2.f49511c, dateTimeFormatterBuilder2.f49512d);
            this.f49509a = this.f49509a.f49510b;
            m56156c(c16956d);
            return;
        }
        this.f49509a = this.f49509a.f49510b;
    }

    /* renamed from: c */
    public final int m56156c(InterfaceC16957e interfaceC16957e) {
        Objects.requireNonNull(interfaceC16957e, "pp");
        DateTimeFormatterBuilder dateTimeFormatterBuilder = this.f49509a;
        int i11 = dateTimeFormatterBuilder.f49513e;
        if (i11 > 0) {
            if (interfaceC16957e != null) {
                interfaceC16957e = new C16964l(interfaceC16957e, i11, dateTimeFormatterBuilder.f49514f);
            }
            dateTimeFormatterBuilder.f49513e = 0;
            dateTimeFormatterBuilder.f49514f = (char) 0;
        }
        ((ArrayList) dateTimeFormatterBuilder.f49511c).add(interfaceC16957e);
        this.f49509a.f49515g = -1;
        return ((ArrayList) r5.f49511c).size() - 1;
    }

    public DateTimeFormatter toFormatter() {
        return m56169p(Locale.getDefault(), ResolverStyle.SMART, null);
    }

    /* renamed from: o */
    public final DateTimeFormatter m56168o(ResolverStyle resolverStyle, InterfaceC16927j interfaceC16927j) {
        return m56169p(Locale.getDefault(), resolverStyle, interfaceC16927j);
    }

    /* renamed from: p */
    public final DateTimeFormatter m56169p(Locale locale, ResolverStyle resolverStyle, InterfaceC16927j interfaceC16927j) {
        Objects.requireNonNull(locale, CommonUrlParts.LOCALE);
        while (this.f49509a.f49510b != null) {
            m56166m();
        }
        return new DateTimeFormatter(new C16956d(this.f49511c, false), locale, C16948B.f49489a, resolverStyle, interfaceC16927j);
    }
}
