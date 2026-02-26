package p315j$.time;

/* loaded from: classes2.dex */
public abstract class Clock {
    public abstract Instant instant();

    public static Clock systemUTC() {
        return C16908a.f49416b;
    }

    /* renamed from: b */
    public static C16908a m55980b() {
        return new C16908a(ZoneId.systemDefault());
    }

    /* renamed from: a */
    public long mo55981a() {
        return instant().toEpochMilli();
    }
}
