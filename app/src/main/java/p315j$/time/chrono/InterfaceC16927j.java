package p315j$.time.chrono;

import java.util.List;
import java.util.Map;
import p315j$.time.Instant;
import p315j$.time.LocalDateTime;
import p315j$.time.ZoneId;
import p315j$.time.format.ResolverStyle;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.chrono.j */
/* loaded from: classes2.dex */
public interface InterfaceC16927j extends Comparable {
    /* renamed from: F */
    ChronoLocalDate mo56080F(int i11, int i12, int i13);

    /* renamed from: H */
    ChronoLocalDate mo56081H(Map map, ResolverStyle resolverStyle);

    /* renamed from: I */
    ChronoZonedDateTime mo56082I(Instant instant, ZoneId zoneId);

    /* renamed from: K */
    boolean mo56083K(long j11);

    boolean equals(Object obj);

    /* renamed from: g */
    ChronoLocalDate mo56084g(long j11);

    String getId();

    int hashCode();

    /* renamed from: k */
    String mo56086k();

    /* renamed from: l */
    ChronoLocalDate mo56087l(int i11, int i12);

    /* renamed from: p */
    C17011s mo56088p(ChronoField chronoField);

    /* renamed from: r */
    List mo56089r();

    /* renamed from: s */
    InterfaceC16928k mo56090s(int i11);

    /* renamed from: t */
    int mo56091t(InterfaceC16928k interfaceC16928k, int i11);

    String toString();

    /* renamed from: y */
    ChronoLocalDate mo56092y(TemporalAccessor temporalAccessor);

    /* renamed from: z */
    ChronoLocalDateTime mo56105z(LocalDateTime localDateTime);
}
