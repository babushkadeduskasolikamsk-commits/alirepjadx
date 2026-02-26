package p315j$.time.chrono;

import p315j$.time.LocalTime;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.InterfaceC17005m;
import p315j$.time.temporal.InterfaceC17007o;
import p315j$.time.temporal.InterfaceC17009q;
import p315j$.time.temporal.TemporalField;

/* loaded from: classes2.dex */
public interface ChronoLocalDate extends InterfaceC17004l, InterfaceC17005m, Comparable<ChronoLocalDate> {
    /* renamed from: C */
    ChronoLocalDateTime mo56007C(LocalTime localTime);

    /* renamed from: E */
    InterfaceC16928k mo56008E();

    /* renamed from: G */
    ChronoLocalDate mo56009G(InterfaceC17007o interfaceC17007o);

    /* renamed from: J */
    int mo56010J();

    /* renamed from: a */
    InterfaceC16927j mo56020a();

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: b */
    ChronoLocalDate mo55996b(TemporalField temporalField, long j11);

    @Override // p315j$.time.temporal.InterfaceC17004l
    /* renamed from: c */
    ChronoLocalDate mo55997c(long j11, InterfaceC17009q interfaceC17009q);

    int compareTo(ChronoLocalDate chronoLocalDate);

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    boolean mo55985d(TemporalField temporalField);

    boolean equals(Object obj);

    int hashCode();

    /* renamed from: o */
    boolean mo56026o();

    /* renamed from: q */
    ChronoLocalDate mo55999w(long j11, InterfaceC17009q interfaceC17009q);

    long toEpochDay();

    String toString();

    /* renamed from: v */
    ChronoLocalDate mo56028v(InterfaceC17005m interfaceC17005m);
}
