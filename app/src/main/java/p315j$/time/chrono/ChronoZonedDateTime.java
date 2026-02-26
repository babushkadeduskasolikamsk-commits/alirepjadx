package p315j$.time.chrono;

import p315j$.time.Instant;
import p315j$.time.LocalTime;
import p315j$.time.ZoneId;
import p315j$.time.ZoneOffset;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.temporal.InterfaceC17004l;

/* loaded from: classes2.dex */
public interface ChronoZonedDateTime<D extends ChronoLocalDate> extends InterfaceC17004l, Comparable<ChronoZonedDateTime<?>> {
    /* renamed from: A */
    ZoneId mo56071A();

    /* renamed from: L */
    long mo56072L();

    /* renamed from: a */
    InterfaceC16927j mo56074a();

    /* renamed from: e */
    ChronoLocalDate mo56075e();

    /* renamed from: f */
    ZoneOffset mo56076f();

    /* renamed from: n */
    ChronoLocalDateTime mo56077n();

    Instant toInstant();

    LocalTime toLocalTime();

    /* renamed from: u */
    ChronoZonedDateTime mo56078u(ZoneId zoneId);
}
