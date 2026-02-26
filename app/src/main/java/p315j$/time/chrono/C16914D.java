package p315j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.Clock;
import p315j$.time.DateTimeException;
import p315j$.time.Instant;
import p315j$.time.LocalDate;
import p315j$.time.ZoneId;
import p315j$.time.format.ResolverStyle;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.TemporalAccessor;

/* renamed from: j$.time.chrono.D */
/* loaded from: classes2.dex */
public final class C16914D extends AbstractC16918a implements Serializable {

    /* renamed from: c */
    public static final C16914D f49424c = new C16914D();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: s */
    public final InterfaceC16928k mo56090s(int i11) {
        if (i11 == 0) {
            return EnumC16917G.BEFORE_BE;
        }
        if (i11 == 1) {
            return EnumC16917G.f49427BE;
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: k */
    public final String mo56086k() {
        return "buddhist";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: F */
    public final ChronoLocalDate mo56080F(int i11, int i12, int i13) {
        return new C16916F(LocalDate.m56006of(i11 - 543, i12, i13));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: l */
    public final ChronoLocalDate mo56087l(int i11, int i12) {
        return new C16916F(LocalDate.m56004W(i11 - 543, i12));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: g */
    public final ChronoLocalDate mo56084g(long j11) {
        return new C16916F(LocalDate.m56003V(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: i */
    public final ChronoLocalDate mo56085i() {
        return new C16916F(LocalDate.m56001O(LocalDate.m56002U(Clock.m55980b())));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: y */
    public final ChronoLocalDate mo56092y(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C16916F) {
            return (C16916F) temporalAccessor;
        }
        return new C16916F(LocalDate.m56001O(temporalAccessor));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: K */
    public final boolean mo56083K(long j11) {
        return C16934q.f49465c.mo56083K(j11 - 543);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: t */
    public final int mo56091t(InterfaceC16928k interfaceC16928k, int i11) {
        if (interfaceC16928k instanceof EnumC16917G) {
            return interfaceC16928k == EnumC16917G.f49427BE ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    private C16914D() {
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: r */
    public final List mo56089r() {
        return AbstractC16906a.m55934Q(EnumC16917G.values());
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: p */
    public final C17011s mo56088p(ChronoField chronoField) {
        int i11 = AbstractC16913C.f49423a[chronoField.ordinal()];
        if (i11 == 1) {
            C17011s c17011s = ChronoField.PROLEPTIC_MONTH.f49626b;
            return C17011s.m56239f(c17011s.f49652a + 6516, c17011s.f49655d + 6516);
        }
        if (i11 == 2) {
            C17011s c17011s2 = ChronoField.YEAR.f49626b;
            return C17011s.m56240g(1L, (-(c17011s2.f49652a + 543)) + 1, c17011s2.f49655d + 543);
        }
        if (i11 != 3) {
            return chronoField.f49626b;
        }
        C17011s c17011s3 = ChronoField.YEAR.f49626b;
        return C17011s.m56239f(c17011s3.f49652a + 543, c17011s3.f49655d + 543);
    }

    @Override // p315j$.time.chrono.AbstractC16918a, p315j$.time.chrono.InterfaceC16927j
    /* renamed from: H */
    public final ChronoLocalDate mo56081H(Map map, ResolverStyle resolverStyle) {
        return (C16916F) super.mo56081H(map, resolverStyle);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: I */
    public final ChronoZonedDateTime mo56082I(Instant instant, ZoneId zoneId) {
        return C16926i.m56113N(this, instant, zoneId);
    }

    public Object writeReplace() {
        return new C16912B((byte) 1, this);
    }
}
