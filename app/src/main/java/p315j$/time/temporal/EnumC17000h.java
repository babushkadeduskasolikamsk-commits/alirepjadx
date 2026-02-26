package p315j$.time.temporal;

import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.Duration;

/* renamed from: j$.time.temporal.h */
/* loaded from: classes2.dex */
public enum EnumC17000h implements InterfaceC17009q {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* renamed from: a */
    public final String f49633a;

    static {
        Duration.m55989i(31556952L, 0);
        Duration.m55989i(7889238L, 0);
    }

    EnumC17000h(String str) {
        this.f49633a = str;
    }

    @Override // p315j$.time.temporal.InterfaceC17009q
    /* renamed from: h */
    public final InterfaceC17004l mo56229h(InterfaceC17004l interfaceC17004l, long j11) {
        int i11 = AbstractC16994b.f49629a[ordinal()];
        if (i11 == 1) {
            return interfaceC17004l.mo55996b(AbstractC17001i.f49636c, AbstractC16906a.m55933P(interfaceC17004l.mo55986h(r0), j11));
        }
        if (i11 == 2) {
            return interfaceC17004l.mo55997c(j11 / 4, EnumC16993a.YEARS).mo55997c((j11 % 4) * 3, EnumC16993a.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f49633a;
    }
}
