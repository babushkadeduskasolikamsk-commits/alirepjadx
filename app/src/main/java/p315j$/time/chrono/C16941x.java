package p315j$.time.chrono;

import com.alibaba.wireless.security.SecExceptionCode;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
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

/* renamed from: j$.time.chrono.x */
/* loaded from: classes2.dex */
public final class C16941x extends AbstractC16918a implements Serializable {

    /* renamed from: c */
    public static final C16941x f49479c = new C16941x();
    private static final long serialVersionUID = 1039765215346859963L;

    @Override // p315j$.time.chrono.InterfaceC16927j
    public final String getId() {
        return "Minguo";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: s */
    public final InterfaceC16928k mo56090s(int i11) {
        if (i11 == 0) {
            return EnumC16911A.BEFORE_ROC;
        }
        if (i11 == 1) {
            return EnumC16911A.ROC;
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: k */
    public final String mo56086k() {
        return "roc";
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: F */
    public final ChronoLocalDate mo56080F(int i11, int i12, int i13) {
        return new C16943z(LocalDate.m56006of(i11 + SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_SYMBOL_NOT_FOUND, i12, i13));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: l */
    public final ChronoLocalDate mo56087l(int i11, int i12) {
        return new C16943z(LocalDate.m56004W(i11 + SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_SYMBOL_NOT_FOUND, i12));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: g */
    public final ChronoLocalDate mo56084g(long j11) {
        return new C16943z(LocalDate.m56003V(j11));
    }

    @Override // p315j$.time.chrono.AbstractC16918a
    /* renamed from: i */
    public final ChronoLocalDate mo56085i() {
        return new C16943z(LocalDate.m56001O(LocalDate.m56002U(Clock.m55980b())));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: y */
    public final ChronoLocalDate mo56092y(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof C16943z) {
            return (C16943z) temporalAccessor;
        }
        return new C16943z(LocalDate.m56001O(temporalAccessor));
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: K */
    public final boolean mo56083K(long j11) {
        return C16934q.f49465c.mo56083K(j11 + 1911);
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: t */
    public final int mo56091t(InterfaceC16928k interfaceC16928k, int i11) {
        if (interfaceC16928k instanceof EnumC16911A) {
            return interfaceC16928k == EnumC16911A.ROC ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: r */
    public final List mo56089r() {
        return AbstractC16906a.m55934Q(EnumC16911A.values());
    }

    @Override // p315j$.time.chrono.InterfaceC16927j
    /* renamed from: p */
    public final C17011s mo56088p(ChronoField chronoField) {
        int i11 = AbstractC16940w.f49478a[chronoField.ordinal()];
        if (i11 == 1) {
            C17011s c17011s = ChronoField.PROLEPTIC_MONTH.f49626b;
            return C17011s.m56239f(c17011s.f49652a - 22932, c17011s.f49655d - 22932);
        }
        if (i11 == 2) {
            C17011s c17011s2 = ChronoField.YEAR.f49626b;
            return C17011s.m56240g(1L, c17011s2.f49655d - 1911, (-c17011s2.f49652a) + 1912);
        }
        if (i11 != 3) {
            return chronoField.f49626b;
        }
        C17011s c17011s3 = ChronoField.YEAR.f49626b;
        return C17011s.m56239f(c17011s3.f49652a - 1911, c17011s3.f49655d - 1911);
    }

    @Override // p315j$.time.chrono.AbstractC16918a, p315j$.time.chrono.InterfaceC16927j
    /* renamed from: H */
    public final ChronoLocalDate mo56081H(Map map, ResolverStyle resolverStyle) {
        return (C16943z) super.mo56081H(map, resolverStyle);
    }

    private C16941x() {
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
