package com.google.common.base;

import com.p125uc.webview.export.cyclone.StatAction;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.common.base.q */
/* loaded from: classes5.dex */
public final class C11269q {

    /* renamed from: a */
    public final AbstractC11273u f34957a = AbstractC11273u.m40642b();

    /* renamed from: b */
    public boolean f34958b;

    /* renamed from: c */
    public long f34959c;

    /* renamed from: d */
    public long f34960d;

    /* renamed from: com.google.common.base.q$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34961a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f34961a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34961a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34961a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34961a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34961a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34961a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34961a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static String m40625a(TimeUnit timeUnit) {
        switch (a.f34961a[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return StatAction.KEY_MIN;
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: b */
    public static TimeUnit m40626b(long j11) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j11, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(j11, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(j11, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(j11, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(j11, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(j11, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    /* renamed from: c */
    public static C11269q m40627c() {
        return new C11269q().m40631g();
    }

    /* renamed from: d */
    public static C11269q m40628d() {
        return new C11269q();
    }

    /* renamed from: e */
    public long m40629e(TimeUnit timeUnit) {
        return timeUnit.convert(m40630f(), TimeUnit.NANOSECONDS);
    }

    /* renamed from: f */
    public final long m40630f() {
        return this.f34958b ? (this.f34957a.mo40643a() - this.f34960d) + this.f34959c : this.f34959c;
    }

    /* renamed from: g */
    public C11269q m40631g() {
        AbstractC11267o.m40621v(!this.f34958b, "This stopwatch is already running.");
        this.f34958b = true;
        this.f34960d = this.f34957a.mo40643a();
        return this;
    }

    /* renamed from: h */
    public C11269q m40632h() {
        long jMo40643a = this.f34957a.mo40643a();
        AbstractC11267o.m40621v(this.f34958b, "This stopwatch is already stopped.");
        this.f34958b = false;
        this.f34959c += jMo40643a - this.f34960d;
        return this;
    }

    public String toString() {
        long jM40630f = m40630f();
        TimeUnit timeUnitM40626b = m40626b(jM40630f);
        String strM40595c = AbstractC11266n.m40595c(jM40630f / TimeUnit.NANOSECONDS.convert(1L, timeUnitM40626b));
        String strM40625a = m40625a(timeUnitM40626b);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM40595c).length() + 1 + String.valueOf(strM40625a).length());
        sb2.append(strM40595c);
        sb2.append(" ");
        sb2.append(strM40625a);
        return sb2.toString();
    }
}
