package p315j$.time.zone;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.LocalDateTime;
import p315j$.time.ZoneOffset;

/* renamed from: j$.time.zone.b */
/* loaded from: classes2.dex */
public final class C17016b implements Comparable, Serializable {

    /* renamed from: e */
    public static final /* synthetic */ int f49688e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* renamed from: a */
    public final long f49689a;

    /* renamed from: b */
    public final LocalDateTime f49690b;

    /* renamed from: c */
    public final ZoneOffset f49691c;

    /* renamed from: d */
    public final ZoneOffset f49692d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f49689a, ((C17016b) obj).f49689a);
    }

    public C17016b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        localDateTime.getClass();
        this.f49689a = AbstractC16906a.m55969z(localDateTime, zoneOffset);
        this.f49690b = localDateTime;
        this.f49691c = zoneOffset;
        this.f49692d = zoneOffset2;
    }

    public C17016b(long j11, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f49689a = j11;
        this.f49690b = LocalDateTime.m56030P(j11, 0, zoneOffset);
        this.f49691c = zoneOffset;
        this.f49692d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C17015a((byte) 2, this);
    }

    /* renamed from: h */
    public final boolean m56267h() {
        return this.f49692d.getTotalSeconds() > this.f49691c.getTotalSeconds();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C17016b) {
            C17016b c17016b = (C17016b) obj;
            if (this.f49689a == c17016b.f49689a && this.f49691c.equals(c17016b.f49691c) && this.f49692d.equals(c17016b.f49692d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f49690b.hashCode() ^ this.f49691c.hashCode()) ^ Integer.rotateLeft(this.f49692d.hashCode(), 16);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Transition[");
        sb2.append(m56267h() ? "Gap" : "Overlap");
        sb2.append(" at ");
        sb2.append(this.f49690b);
        sb2.append(this.f49691c);
        sb2.append(" to ");
        sb2.append(this.f49692d);
        sb2.append(']');
        return sb2.toString();
    }
}
