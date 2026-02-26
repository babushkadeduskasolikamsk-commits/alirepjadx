package p315j$.time.chrono;

import com.alibaba.wireless.security.SecExceptionCode;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.DateTimeException;
import p315j$.time.LocalDate;
import p315j$.time.temporal.AbstractC17008p;
import p315j$.time.temporal.C17011s;
import p315j$.time.temporal.ChronoField;
import p315j$.time.temporal.InterfaceC17004l;
import p315j$.time.temporal.TemporalField;
import p315j$.time.temporal.TemporalQuery;

/* renamed from: j$.time.chrono.v */
/* loaded from: classes2.dex */
public final class C16939v implements InterfaceC16928k, Serializable {

    /* renamed from: d */
    public static final C16939v f49473d;

    /* renamed from: e */
    public static final C16939v[] f49474e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* renamed from: a */
    public final transient int f49475a;

    /* renamed from: b */
    public final transient LocalDate f49476b;

    /* renamed from: c */
    public final transient String f49477c;

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: B */
    public final /* synthetic */ long mo55983B(TemporalField temporalField) {
        return AbstractC16906a.m55960q(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: D */
    public final /* synthetic */ Object mo55984D(TemporalQuery temporalQuery) {
        return AbstractC16906a.m55968y(this, temporalQuery);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: d */
    public final /* synthetic */ boolean mo55985d(TemporalField temporalField) {
        return AbstractC16906a.m55963t(this, temporalField);
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: h */
    public final /* synthetic */ int mo55986h(TemporalField temporalField) {
        return AbstractC16906a.m55958o(this, temporalField);
    }

    static {
        C16939v c16939v = new C16939v(-1, LocalDate.m56006of(1868, 1, 1), "Meiji");
        f49473d = c16939v;
        f49474e = new C16939v[]{c16939v, new C16939v(0, LocalDate.m56006of(SecExceptionCode.SEC_ERROR_GENERIC_AVMP_VM_CALL_FAILED, 7, 30), "Taisho"), new C16939v(1, LocalDate.m56006of(1926, 12, 25), "Showa"), new C16939v(2, LocalDate.m56006of(1989, 1, 8), "Heisei"), new C16939v(3, LocalDate.m56006of(2019, 5, 1), "Reiwa")};
    }

    /* renamed from: k */
    public final C16939v m56134k() {
        if (this == f49474e[r0.length - 1]) {
            return null;
        }
        return m56133l(this.f49475a + 1);
    }

    public C16939v(int i11, LocalDate localDate, String str) {
        this.f49475a = i11;
        this.f49476b = localDate;
        this.f49477c = str;
    }

    /* renamed from: l */
    public static C16939v m56133l(int i11) {
        int i12 = i11 + 1;
        if (i12 >= 0) {
            C16939v[] c16939vArr = f49474e;
            if (i12 < c16939vArr.length) {
                return c16939vArr[i12];
            }
        }
        throw new DateTimeException("Invalid era: " + i11);
    }

    @Override // p315j$.time.temporal.InterfaceC17005m
    /* renamed from: m */
    public final InterfaceC17004l mo55988m(InterfaceC17004l interfaceC17004l) {
        return interfaceC17004l.mo55996b(ChronoField.ERA, getValue());
    }

    /* renamed from: g */
    public static C16939v m56132g(LocalDate localDate) {
        if (localDate.m56014R(C16938u.f49469d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 are not supported");
        }
        for (int length = f49474e.length - 1; length >= 0; length--) {
            C16939v c16939v = f49474e[length];
            if (localDate.compareTo((ChronoLocalDate) c16939v.f49476b) >= 0) {
                return c16939v;
            }
        }
        return null;
    }

    @Override // p315j$.time.chrono.InterfaceC16928k
    public final int getValue() {
        return this.f49475a;
    }

    @Override // p315j$.time.temporal.TemporalAccessor
    /* renamed from: j */
    public final C17011s mo55987j(TemporalField temporalField) {
        ChronoField chronoField = ChronoField.ERA;
        if (temporalField != chronoField) {
            return AbstractC17008p.m56237d(this, temporalField);
        }
        return C16936s.f49467c.mo56088p(chronoField);
    }

    public final String toString() {
        return this.f49477c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C16912B((byte) 5, this);
    }
}
