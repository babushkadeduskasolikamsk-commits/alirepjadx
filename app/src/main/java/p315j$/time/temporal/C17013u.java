package p315j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.time.DayOfWeek;
import p315j$.util.Objects;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.time.temporal.u */
/* loaded from: classes2.dex */
public final class C17013u implements Serializable {

    /* renamed from: g */
    public static final ConcurrentHashMap f49665g = new ConcurrentHashMap(4, 0.75f, 2);

    /* renamed from: h */
    public static final EnumC17000h f49666h;
    private static final long serialVersionUID = -1177360819670808121L;

    /* renamed from: a */
    public final DayOfWeek f49667a;

    /* renamed from: b */
    public final int f49668b;

    /* renamed from: c */
    public final transient C17012t f49669c;

    /* renamed from: d */
    public final transient C17012t f49670d;

    /* renamed from: e */
    public final transient C17012t f49671e;

    /* renamed from: f */
    public final transient C17012t f49672f;

    static {
        new C17013u(DayOfWeek.MONDAY, 4);
        m56254a(DayOfWeek.SUNDAY, 1);
        f49666h = AbstractC17001i.f49637d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C17013u m56254a(DayOfWeek dayOfWeek, int i11) {
        String str = dayOfWeek.toString() + i11;
        ConcurrentHashMap concurrentHashMap = f49665g;
        C17013u c17013u = (C17013u) concurrentHashMap.get(str);
        if (c17013u != null) {
            return c17013u;
        }
        concurrentHashMap.putIfAbsent(str, new C17013u(dayOfWeek, i11));
        return (C17013u) concurrentHashMap.get(str);
    }

    public C17013u(DayOfWeek dayOfWeek, int i11) {
        EnumC16993a enumC16993a = EnumC16993a.DAYS;
        EnumC16993a enumC16993a2 = EnumC16993a.WEEKS;
        this.f49669c = new C17012t("DayOfWeek", this, enumC16993a, enumC16993a2, C17012t.f49656f);
        this.f49670d = new C17012t("WeekOfMonth", this, enumC16993a2, EnumC16993a.MONTHS, C17012t.f49657g);
        EnumC17000h enumC17000h = AbstractC17001i.f49637d;
        this.f49671e = new C17012t("WeekOfWeekBasedYear", this, enumC16993a2, enumC17000h, C17012t.f49659i);
        this.f49672f = new C17012t("WeekBasedYear", this, enumC17000h, EnumC16993a.FOREVER, ChronoField.YEAR.f49626b);
        Objects.requireNonNull(dayOfWeek, "firstDayOfWeek");
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.f49667a = dayOfWeek;
        this.f49668b = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.f49667a == null) {
            throw new InvalidObjectException("firstDayOfWeek is null");
        }
        int i11 = this.f49668b;
        if (i11 < 1 || i11 > 7) {
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return m56254a(this.f49667a, this.f49668b);
        } catch (IllegalArgumentException e11) {
            throw new InvalidObjectException("Invalid serialized WeekFields: " + e11.getMessage());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C17013u) && hashCode() == obj.hashCode();
    }

    public final int hashCode() {
        return (this.f49667a.ordinal() * 7) + this.f49668b;
    }

    public final String toString() {
        return "WeekFields[" + this.f49667a + "," + this.f49668b + "]";
    }
}
