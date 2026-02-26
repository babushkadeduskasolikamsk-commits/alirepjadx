package p440nw;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* renamed from: nw.a */
/* loaded from: classes4.dex */
public final class C19522a {

    /* renamed from: b */
    public static final a f57371b = new a(null);

    /* renamed from: a */
    public final long f57372a;

    /* renamed from: nw.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m62555a(long j11) {
            return C19522a.m62541b(DurationKt.toDuration(j11, DurationUnit.DAYS));
        }

        /* renamed from: b */
        public final long m62556b(long j11) {
            return C19522a.m62541b(DurationKt.toDuration(j11, DurationUnit.HOURS));
        }

        /* renamed from: c */
        public final long m62557c(long j11) {
            return C19522a.m62541b(DurationKt.toDuration(j11, DurationUnit.MILLISECONDS));
        }

        /* renamed from: d */
        public final long m62558d(long j11) {
            return C19522a.m62541b(DurationKt.toDuration(j11, DurationUnit.MINUTES));
        }

        /* renamed from: e */
        public final long m62559e(long j11) {
            return C19522a.m62541b(DurationKt.toDuration(j11, DurationUnit.SECONDS));
        }

        public a() {
        }
    }

    public /* synthetic */ C19522a(long j11) {
        this.f57372a = j11;
    }

    /* renamed from: a */
    public static final /* synthetic */ C19522a m62540a(long j11) {
        return new C19522a(j11);
    }

    /* renamed from: c */
    public static boolean m62542c(long j11, Object obj) {
        return (obj instanceof C19522a) && Duration.m75661equalsimpl0(j11, ((C19522a) obj).m62554o());
    }

    /* renamed from: d */
    public static final long m62543d(long j11) {
        return Duration.m75665getInWholeHoursimpl(j11) % 24;
    }

    /* renamed from: e */
    public static final long m62544e(long j11) {
        return Duration.m75667getInWholeMillisecondsimpl(j11) % 1000;
    }

    /* renamed from: f */
    public static final long m62545f(long j11) {
        return Duration.m75668getInWholeMinutesimpl(j11) % 60;
    }

    /* renamed from: g */
    public static final long m62546g(long j11) {
        return Duration.m75670getInWholeSecondsimpl(j11) % 60;
    }

    /* renamed from: h */
    public static final long m62547h(long j11) {
        return Duration.m75664getInWholeDaysimpl(j11);
    }

    /* renamed from: i */
    public static final long m62548i(long j11) {
        return Duration.m75665getInWholeHoursimpl(j11);
    }

    /* renamed from: j */
    public static final long m62549j(long j11) {
        return Duration.m75667getInWholeMillisecondsimpl(j11);
    }

    /* renamed from: k */
    public static final long m62550k(long j11) {
        return Duration.m75668getInWholeMinutesimpl(j11);
    }

    /* renamed from: l */
    public static final long m62551l(long j11) {
        return Duration.m75670getInWholeSecondsimpl(j11);
    }

    /* renamed from: m */
    public static int m62552m(long j11) {
        return Duration.m75677hashCodeimpl(j11);
    }

    /* renamed from: n */
    public static String m62553n(long j11) {
        return "Duration(kotlinDuration=" + Duration.m75696toStringimpl(j11) + ")";
    }

    public boolean equals(Object obj) {
        return m62542c(this.f57372a, obj);
    }

    public int hashCode() {
        return m62552m(this.f57372a);
    }

    /* renamed from: o */
    public final /* synthetic */ long m62554o() {
        return this.f57372a;
    }

    public String toString() {
        return m62553n(this.f57372a);
    }

    /* renamed from: b */
    public static long m62541b(long j11) {
        return j11;
    }
}
