package p315j$.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* renamed from: j$.time.a */
/* loaded from: classes2.dex */
public final class C16908a extends Clock implements Serializable {

    /* renamed from: b */
    public static final C16908a f49416b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* renamed from: a */
    public final ZoneId f49417a;

    public C16908a(ZoneId zoneId) {
        this.f49417a = zoneId;
    }

    static {
        System.currentTimeMillis();
        f49416b = new C16908a(ZoneOffset.UTC);
    }

    @Override // p315j$.time.Clock
    /* renamed from: a */
    public final long mo55981a() {
        return System.currentTimeMillis();
    }

    @Override // p315j$.time.Clock
    public final Instant instant() {
        return Instant.ofEpochMilli(System.currentTimeMillis());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C16908a) {
            return this.f49417a.equals(((C16908a) obj).f49417a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f49417a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f49417a + "]";
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }
}
