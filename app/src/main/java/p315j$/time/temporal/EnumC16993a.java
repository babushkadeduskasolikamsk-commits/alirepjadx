package p315j$.time.temporal;

import kotlin.jvm.internal.LongCompanionObject;
import p315j$.time.Duration;

/* renamed from: j$.time.temporal.a */
/* loaded from: classes2.dex */
public enum EnumC16993a implements InterfaceC17009q {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");


    /* renamed from: a */
    public final String f49628a;

    static {
        Duration.m55990j(1L);
        Duration.m55990j(1000L);
        Duration.m55990j(1000000L);
        Duration.m55989i(1L, 0);
        Duration.m55989i(60L, 0);
        Duration.m55989i(3600L, 0);
        Duration.m55989i(43200L, 0);
        Duration.m55989i(86400L, 0);
        Duration.m55989i(604800L, 0);
        Duration.m55989i(2629746L, 0);
        Duration.m55989i(31556952L, 0);
        Duration.m55989i(315569520L, 0);
        Duration.m55989i(3155695200L, 0);
        Duration.m55989i(31556952000L, 0);
        Duration.m55989i(31556952000000000L, 0);
        Duration.ofSeconds(LongCompanionObject.MAX_VALUE, 999999999L);
    }

    EnumC16993a(String str) {
        this.f49628a = str;
    }

    @Override // p315j$.time.temporal.InterfaceC17009q
    /* renamed from: h */
    public final InterfaceC17004l mo56229h(InterfaceC17004l interfaceC17004l, long j11) {
        return interfaceC17004l.mo55997c(j11, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f49628a;
    }
}
