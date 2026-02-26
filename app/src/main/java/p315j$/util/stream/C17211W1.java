package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p315j$.util.C17095o;
import p315j$.util.C17098r;
import p315j$.util.C17361u;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Objects;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.W1 */
/* loaded from: classes2.dex */
public final class C17211W1 extends AbstractC17258f2 {

    /* renamed from: b */
    public final /* synthetic */ int f50089b = 1;

    /* renamed from: c */
    public boolean f50090c;

    /* renamed from: d */
    public final Object f50091d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC17229a f50092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17211W1(C17194T c17194t, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50092e = c17194t;
        InterfaceC17278j2 interfaceC17278j22 = this.f50162a;
        Objects.requireNonNull(interfaceC17278j22);
        this.f50091d = new C17098r(interfaceC17278j22, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17211W1(C17335v c17335v, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50092e = c17335v;
        InterfaceC17278j2 interfaceC17278j22 = this.f50162a;
        Objects.requireNonNull(interfaceC17278j22);
        this.f50091d = new C17095o(interfaceC17278j22, 1);
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        switch (this.f50089b) {
            case 0:
                this.f50162a.mo56346c(-1L);
                break;
            case 1:
                this.f50162a.mo56346c(-1L);
                break;
            default:
                this.f50162a.mo56346c(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) throws Exception {
        switch (this.f50089b) {
            case 0:
                C17361u c17361u = (C17361u) this.f50091d;
                LongStream longStream = (LongStream) ((C17086g) ((C17251e0) this.f50092e).f50159u).apply((C17086g) obj);
                if (longStream != null) {
                    try {
                        if (!this.f50090c) {
                            longStream.sequential().forEach(c17361u);
                        } else {
                            InterfaceC17030H interfaceC17030HSpliterator = longStream.sequential().spliterator();
                            while (!this.f50162a.mo56350e() && interfaceC17030HSpliterator.tryAdvance((LongConsumer) c17361u)) {
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            longStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                if (longStream != null) {
                    longStream.close();
                    return;
                }
                return;
            case 1:
                C17098r c17098r = (C17098r) this.f50091d;
                IntStream intStream = (IntStream) ((C17086g) ((C17194T) this.f50092e).f50043u).apply((C17086g) obj);
                if (intStream != null) {
                    try {
                        if (!this.f50090c) {
                            intStream.sequential().forEach(c17098r);
                        } else {
                            InterfaceC17027E interfaceC17027ESpliterator = intStream.sequential().spliterator();
                            while (!this.f50162a.mo56350e() && interfaceC17027ESpliterator.tryAdvance((IntConsumer) c17098r)) {
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            intStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (intStream != null) {
                    intStream.close();
                    return;
                }
                return;
            default:
                C17095o c17095o = (C17095o) this.f50091d;
                DoubleStream doubleStream = (DoubleStream) ((C17086g) ((C17335v) this.f50092e).f50273u).apply((C17086g) obj);
                if (doubleStream != null) {
                    try {
                        if (!this.f50090c) {
                            doubleStream.sequential().forEach(c17095o);
                        } else {
                            InterfaceC17024B interfaceC17024BSpliterator = doubleStream.sequential().spliterator();
                            while (!this.f50162a.mo56350e() && interfaceC17024BSpliterator.tryAdvance((DoubleConsumer) c17095o)) {
                            }
                        }
                    } catch (Throwable th6) {
                        try {
                            doubleStream.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                }
                if (doubleStream != null) {
                    doubleStream.close();
                    return;
                }
                return;
        }
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        switch (this.f50089b) {
            case 0:
                this.f50090c = true;
                break;
            case 1:
                this.f50090c = true;
                break;
            default:
                this.f50090c = true;
                break;
        }
        return this.f50162a.mo56350e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17211W1(C17251e0 c17251e0, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50092e = c17251e0;
        InterfaceC17278j2 interfaceC17278j22 = this.f50162a;
        Objects.requireNonNull(interfaceC17278j22);
        this.f50091d = new C17361u(interfaceC17278j22, 1);
    }
}
