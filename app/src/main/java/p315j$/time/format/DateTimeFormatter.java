package p315j$.time.format;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import p315j$.time.C16944d;
import p315j$.time.DateTimeException;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.AbstractC17001i;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;
import p315j$.time.temporal.TemporalQuery;
import p315j$.util.Objects;

/* loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_LOCAL_DATE;

    /* renamed from: f */
    public static final DateTimeFormatter f49499f;

    /* renamed from: g */
    public static final DateTimeFormatter f49500g;

    /* renamed from: h */
    public static final DateTimeFormatter f49501h;

    /* renamed from: a */
    public final C16956d f49502a;

    /* renamed from: b */
    public final Locale f49503b;

    /* renamed from: c */
    public final C16948B f49504c;

    /* renamed from: d */
    public final ResolverStyle f49505d;

    /* renamed from: e */
    public final InterfaceC16927j f49506e;

    static {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        ChronoField chronoField = ChronoField.YEAR;
        EnumC16950D enumC16950D = EnumC16950D.EXCEEDS_PAD;
        dateTimeFormatterBuilder.m56165l(chronoField, 4, 10, enumC16950D);
        dateTimeFormatterBuilder.m56157d('-');
        ChronoField chronoField2 = ChronoField.MONTH_OF_YEAR;
        dateTimeFormatterBuilder.m56164k(chronoField2, 2);
        dateTimeFormatterBuilder.m56157d('-');
        ChronoField chronoField3 = ChronoField.DAY_OF_MONTH;
        dateTimeFormatterBuilder.m56164k(chronoField3, 2);
        ResolverStyle resolverStyle = ResolverStyle.STRICT;
        C16934q c16934q = C16934q.f49465c;
        DateTimeFormatter dateTimeFormatterM56168o = dateTimeFormatterBuilder.m56168o(resolverStyle, c16934q);
        ISO_LOCAL_DATE = dateTimeFormatterM56168o;
        DateTimeFormatterBuilder caseInsensitive = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive.m56154a(dateTimeFormatterM56168o);
        caseInsensitive.appendOffsetId().m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder caseInsensitive2 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive2.m56154a(dateTimeFormatterM56168o);
        caseInsensitive2.m56167n();
        caseInsensitive2.appendOffsetId().m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder dateTimeFormatterBuilder2 = new DateTimeFormatterBuilder();
        ChronoField chronoField4 = ChronoField.HOUR_OF_DAY;
        dateTimeFormatterBuilder2.m56164k(chronoField4, 2);
        dateTimeFormatterBuilder2.m56157d(':');
        ChronoField chronoField5 = ChronoField.MINUTE_OF_HOUR;
        dateTimeFormatterBuilder2.m56164k(chronoField5, 2);
        dateTimeFormatterBuilder2.m56167n();
        dateTimeFormatterBuilder2.m56157d(':');
        ChronoField chronoField6 = ChronoField.SECOND_OF_MINUTE;
        dateTimeFormatterBuilder2.m56164k(chronoField6, 2);
        dateTimeFormatterBuilder2.m56167n();
        dateTimeFormatterBuilder2.m56155b(ChronoField.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterM56168o2 = dateTimeFormatterBuilder2.m56168o(resolverStyle, null);
        f49499f = dateTimeFormatterM56168o2;
        DateTimeFormatterBuilder caseInsensitive3 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive3.m56154a(dateTimeFormatterM56168o2);
        caseInsensitive3.appendOffsetId().m56168o(resolverStyle, null);
        DateTimeFormatterBuilder caseInsensitive4 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive4.m56154a(dateTimeFormatterM56168o2);
        caseInsensitive4.m56167n();
        caseInsensitive4.appendOffsetId().m56168o(resolverStyle, null);
        DateTimeFormatterBuilder caseInsensitive5 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive5.m56154a(dateTimeFormatterM56168o);
        caseInsensitive5.m56157d('T');
        caseInsensitive5.m56154a(dateTimeFormatterM56168o2);
        DateTimeFormatter dateTimeFormatterM56168o3 = caseInsensitive5.m56168o(resolverStyle, c16934q);
        f49500g = dateTimeFormatterM56168o3;
        DateTimeFormatterBuilder caseInsensitive6 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive6.m56154a(dateTimeFormatterM56168o3);
        EnumC16969q enumC16969q = EnumC16969q.LENIENT;
        caseInsensitive6.m56156c(enumC16969q);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffsetId = caseInsensitive6.appendOffsetId();
        EnumC16969q enumC16969q2 = EnumC16969q.STRICT;
        dateTimeFormatterBuilderAppendOffsetId.m56156c(enumC16969q2);
        DateTimeFormatter dateTimeFormatterM56168o4 = dateTimeFormatterBuilderAppendOffsetId.m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder dateTimeFormatterBuilder3 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder3.m56154a(dateTimeFormatterM56168o4);
        dateTimeFormatterBuilder3.m56167n();
        dateTimeFormatterBuilder3.m56157d('[');
        EnumC16969q enumC16969q3 = EnumC16969q.SENSITIVE;
        dateTimeFormatterBuilder3.m56156c(enumC16969q3);
        C16944d c16944d = DateTimeFormatterBuilder.f49507h;
        dateTimeFormatterBuilder3.m56156c(new C16972t(c16944d, "ZoneRegionId()"));
        dateTimeFormatterBuilder3.m56157d(']');
        dateTimeFormatterBuilder3.m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder dateTimeFormatterBuilder4 = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder4.m56154a(dateTimeFormatterM56168o3);
        dateTimeFormatterBuilder4.m56167n();
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffsetId2 = dateTimeFormatterBuilder4.appendOffsetId();
        dateTimeFormatterBuilderAppendOffsetId2.m56167n();
        dateTimeFormatterBuilderAppendOffsetId2.m56157d('[');
        dateTimeFormatterBuilderAppendOffsetId2.m56156c(enumC16969q3);
        dateTimeFormatterBuilderAppendOffsetId2.m56156c(new C16972t(c16944d, "ZoneRegionId()"));
        dateTimeFormatterBuilderAppendOffsetId2.m56157d(']');
        dateTimeFormatterBuilderAppendOffsetId2.m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder caseInsensitive7 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive7.m56165l(chronoField, 4, 10, enumC16950D);
        caseInsensitive7.m56157d('-');
        caseInsensitive7.m56164k(ChronoField.DAY_OF_YEAR, 3);
        caseInsensitive7.m56167n();
        caseInsensitive7.appendOffsetId().m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder caseInsensitive8 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive8.m56165l(AbstractC17001i.f49636c, 4, 10, enumC16950D);
        caseInsensitive8.m56158e("-W");
        caseInsensitive8.m56164k(AbstractC17001i.f49635b, 2);
        caseInsensitive8.m56157d('-');
        ChronoField chronoField7 = ChronoField.DAY_OF_WEEK;
        caseInsensitive8.m56164k(chronoField7, 1);
        caseInsensitive8.m56167n();
        caseInsensitive8.appendOffsetId().m56168o(resolverStyle, c16934q);
        DateTimeFormatterBuilder caseInsensitive9 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive9.getClass();
        caseInsensitive9.m56156c(new C16960h());
        f49501h = caseInsensitive9.m56168o(resolverStyle, null);
        DateTimeFormatterBuilder caseInsensitive10 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive10.m56164k(chronoField, 4);
        caseInsensitive10.m56164k(chronoField2, 2);
        caseInsensitive10.m56164k(chronoField3, 2);
        caseInsensitive10.m56167n();
        caseInsensitive10.m56156c(enumC16969q);
        DateTimeFormatterBuilder dateTimeFormatterBuilderAppendOffset = caseInsensitive10.appendOffset("+HHMMss", "Z");
        dateTimeFormatterBuilderAppendOffset.m56156c(enumC16969q2);
        dateTimeFormatterBuilderAppendOffset.m56168o(resolverStyle, c16934q);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        DateTimeFormatterBuilder caseInsensitive11 = new DateTimeFormatterBuilder().parseCaseInsensitive();
        caseInsensitive11.m56156c(enumC16969q);
        caseInsensitive11.m56167n();
        caseInsensitive11.m56160g(chronoField7, map);
        caseInsensitive11.m56158e(AVFSCacheConstants.COMMA_SEP);
        caseInsensitive11.m56166m();
        caseInsensitive11.m56165l(chronoField3, 1, 2, EnumC16950D.NOT_NEGATIVE);
        caseInsensitive11.m56157d(' ');
        caseInsensitive11.m56160g(chronoField2, map2);
        caseInsensitive11.m56157d(' ');
        caseInsensitive11.m56164k(chronoField, 4);
        caseInsensitive11.m56157d(' ');
        caseInsensitive11.m56164k(chronoField4, 2);
        caseInsensitive11.m56157d(':');
        caseInsensitive11.m56164k(chronoField5, 2);
        caseInsensitive11.m56167n();
        caseInsensitive11.m56157d(':');
        caseInsensitive11.m56164k(chronoField6, 2);
        caseInsensitive11.m56166m();
        caseInsensitive11.m56157d(' ');
        caseInsensitive11.appendOffset("+HHMM", "GMT").m56168o(ResolverStyle.SMART, c16934q);
    }

    public DateTimeFormatter(C16956d c16956d, Locale locale, C16948B c16948b, ResolverStyle resolverStyle, InterfaceC16927j interfaceC16927j) {
        this.f49502a = (C16956d) Objects.requireNonNull(c16956d, "printerParser");
        this.f49503b = (Locale) Objects.requireNonNull(locale, CommonUrlParts.LOCALE);
        this.f49504c = (C16948B) Objects.requireNonNull(c16948b, "decimalStyle");
        this.f49505d = (ResolverStyle) Objects.requireNonNull(resolverStyle, "resolverStyle");
        this.f49506e = interfaceC16927j;
    }

    public DateTimeFormatter withResolverStyle(ResolverStyle resolverStyle) {
        Objects.requireNonNull(resolverStyle, "resolverStyle");
        if (Objects.equals(this.f49505d, resolverStyle)) {
            return this;
        }
        return new DateTimeFormatter(this.f49502a, this.f49503b, this.f49504c, resolverStyle, this.f49506e);
    }

    /* renamed from: a */
    public final String m56152a(TemporalAccessor temporalAccessor) {
        StringBuilder sb2 = new StringBuilder(32);
        C16956d c16956d = this.f49502a;
        Objects.requireNonNull(temporalAccessor, "temporal");
        Objects.requireNonNull(sb2, "appendable");
        try {
            c16956d.mo56170h(new C16976x(temporalAccessor, this), sb2);
            return sb2.toString();
        } catch (IOException e11) {
            throw new DateTimeException(e11.getMessage(), e11);
        }
    }

    public <T> T parse(CharSequence charSequence, TemporalQuery<T> temporalQuery) {
        String string;
        Objects.requireNonNull(charSequence, "text");
        Objects.requireNonNull(temporalQuery, "query");
        try {
            return (T) m56153b(charSequence).mo55984D(temporalQuery);
        } catch (DateTimeParseException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            if (charSequence.length() > 64) {
                string = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                string = charSequence.toString();
            }
            DateTimeParseException dateTimeParseException = new DateTimeParseException("Text '" + string + "' could not be parsed: " + e12.getMessage(), e12);
            charSequence.toString();
            throw dateTimeParseException;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0275  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p315j$.time.format.C16949C m56153b(java.lang.CharSequence r27) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.DateTimeFormatter.m56153b(java.lang.CharSequence):j$.time.format.C");
    }

    public final String toString() {
        String string = this.f49502a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
