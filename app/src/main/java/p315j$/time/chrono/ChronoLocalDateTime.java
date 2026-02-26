package p315j$.time.chrono;

import p315j$.time.LocalTime;
import p315j$.time.ZoneId;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;

/* loaded from: classes2.dex */
public interface ChronoLocalDateTime<D extends ChronoLocalDate> extends InterfaceC17004l, InterfaceC17005m, Comparable<ChronoLocalDateTime<?>> {
    /* renamed from: a */
    InterfaceC16927j mo56040a();

    int compareTo(ChronoLocalDateTime chronoLocalDateTime);

    /* renamed from: e */
    ChronoLocalDate mo56041e();

    LocalTime toLocalTime();

    /* renamed from: x */
    ChronoZonedDateTime mo56042x(ZoneId zoneId);
}
