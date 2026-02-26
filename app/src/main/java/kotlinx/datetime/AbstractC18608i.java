package kotlinx.datetime;

import kotlin.jvm.internal.Intrinsics;
import p315j$.time.DateTimeException;
import p315j$.time.ZoneId;

/* renamed from: kotlinx.datetime.i */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC18608i {
    /* renamed from: b */
    public static final boolean m59832b(ZoneId zoneId) {
        try {
            return zoneId.getRules().isFixedOffset();
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static final Instant m59833c(LocalDateTime localDateTime, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        return new Instant(localDateTime.getValue().mo56042x(timeZone.getZoneId()).toInstant());
    }

    /* renamed from: d */
    public static final LocalDateTime m59834d(Instant instant, TimeZone timeZone) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        try {
            return new LocalDateTime(p315j$.time.LocalDateTime.ofInstant(instant.getValue(), timeZone.getZoneId()));
        } catch (DateTimeException e11) {
            throw new DateTimeArithmeticException(e11);
        }
    }

    /* renamed from: e */
    public static final LocalDateTime m59835e(Instant instant, UtcOffset offset) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Intrinsics.checkNotNullParameter(offset, "offset");
        try {
            return new LocalDateTime(p315j$.time.LocalDateTime.ofInstant(instant.getValue(), offset.getZoneOffset()));
        } catch (DateTimeException e11) {
            throw new DateTimeArithmeticException(e11);
        }
    }
}
