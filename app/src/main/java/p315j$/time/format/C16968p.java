package p315j$.time.format;

import java.util.ArrayList;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.LocalDate;
import p315j$.time.chrono.C16934q;
import p315j$.time.chrono.ChronoLocalDate;
import p315j$.time.chrono.InterfaceC16927j;
import p315j$.time.temporal.TemporalField;
import p315j$.util.Objects;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.time.format.p */
/* loaded from: classes2.dex */
public final class C16968p extends C16962j {

    /* renamed from: h */
    public static final LocalDate f49561h = LocalDate.m56006of(2000, 1, 1);

    /* renamed from: g */
    public final ChronoLocalDate f49562g;

    @Override // p315j$.time.format.C16962j
    /* renamed from: b */
    public final boolean mo56172b(C16974v c16974v) {
        if (c16974v.f49581c) {
            return super.mo56172b(c16974v);
        }
        return false;
    }

    public C16968p(TemporalField temporalField, int i11, int i12, ChronoLocalDate chronoLocalDate, int i13) {
        super(temporalField, i11, i12, EnumC16950D.NOT_NEGATIVE, i13);
        this.f49562g = chronoLocalDate;
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: a */
    public final long mo56177a(C16976x c16976x, long j11) {
        long jAbs = Math.abs(j11);
        ChronoLocalDate chronoLocalDate = this.f49562g;
        long jMo55986h = chronoLocalDate != null ? AbstractC16906a.m55931N(c16976x.f49588a).mo56092y(chronoLocalDate).mo55986h(this.f49537a) : 0;
        long[] jArr = C16962j.f49536f;
        if (j11 >= jMo55986h) {
            long j12 = jArr[this.f49538b];
            if (j11 < jMo55986h + j12) {
                return jAbs % j12;
            }
        }
        return jAbs % jArr[this.f49539c];
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: c */
    public final int mo56178c(C16974v c16974v, long j11, int i11, int i12) {
        final C16968p c16968p;
        final C16974v c16974v2;
        final long j12;
        final int i13;
        final int i14;
        int iMo55986h;
        long j13;
        ChronoLocalDate chronoLocalDate = this.f49562g;
        if (chronoLocalDate != null) {
            InterfaceC16927j interfaceC16927j = c16974v.m56194c().f49492c;
            if (interfaceC16927j == null && (interfaceC16927j = c16974v.f49579a.f49506e) == null) {
                interfaceC16927j = C16934q.f49465c;
            }
            iMo55986h = interfaceC16927j.mo56092y(chronoLocalDate).mo55986h(this.f49537a);
            c16968p = this;
            c16974v2 = c16974v;
            j12 = j11;
            i13 = i11;
            i14 = i12;
            Consumer consumer = new Consumer() { // from class: j$.time.format.o
                public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                    return Consumer$CC.$default$andThen(this, consumer2);
                }

                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void m56376n(Object obj) {
                    this.f49556a.mo56178c(c16974v2, j12, i13, i14);
                }
            };
            if (c16974v2.f49583e == null) {
                c16974v2.f49583e = new ArrayList();
            }
            c16974v2.f49583e.add(consumer);
        } else {
            c16968p = this;
            c16974v2 = c16974v;
            j12 = j11;
            i13 = i11;
            i14 = i12;
            iMo55986h = 0;
        }
        int i15 = i14 - i13;
        int i16 = c16968p.f49538b;
        if (i15 != i16 || j12 < 0) {
            j13 = j12;
        } else {
            long j14 = C16962j.f49536f[i16];
            long j15 = iMo55986h;
            long j16 = j15 - (j15 % j14);
            long j17 = iMo55986h > 0 ? j16 + j12 : j16 - j12;
            j13 = j17 < j15 ? j14 + j17 : j17;
        }
        return c16974v2.m56197f(c16968p.f49537a, j13, i13, i14);
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: d */
    public final C16962j mo56173d() {
        if (this.f49541e == -1) {
            return this;
        }
        return new C16968p(this.f49537a, this.f49538b, this.f49539c, this.f49562g, -1);
    }

    @Override // p315j$.time.format.C16962j
    /* renamed from: e */
    public final C16962j mo56174e(int i11) {
        return new C16968p(this.f49537a, this.f49538b, this.f49539c, this.f49562g, this.f49541e + i11);
    }

    @Override // p315j$.time.format.C16962j
    public final String toString() {
        return "ReducedValue(" + this.f49537a + "," + this.f49538b + "," + this.f49539c + "," + Objects.requireNonNullElse(this.f49562g, 0) + ")";
    }
}
