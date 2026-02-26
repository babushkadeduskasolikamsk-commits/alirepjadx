package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import p315j$.util.C17095o;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Objects;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.u */
/* loaded from: classes2.dex */
public final class C17330u extends AbstractC17243c2 {

    /* renamed from: b */
    public boolean f50266b;

    /* renamed from: c */
    public final C17095o f50267c;

    /* renamed from: d */
    public final /* synthetic */ C17335v f50268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17330u(C17335v c17335v, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50268d = c17335v;
        InterfaceC17278j2 interfaceC17278j22 = this.f50143a;
        Objects.requireNonNull(interfaceC17278j22);
        this.f50267c = new C17095o(interfaceC17278j22, 1);
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50143a.mo56346c(-1L);
    }

    @Override // p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) throws Exception {
        DoubleStream doubleStream = (DoubleStream) ((C17086g) this.f50268d.f50273u).apply(d11);
        if (doubleStream != null) {
            try {
                boolean z11 = this.f50266b;
                C17095o c17095o = this.f50267c;
                if (!z11) {
                    doubleStream.sequential().forEach(c17095o);
                } else {
                    InterfaceC17024B interfaceC17024BSpliterator = doubleStream.sequential().spliterator();
                    while (!this.f50143a.mo56350e() && interfaceC17024BSpliterator.tryAdvance((DoubleConsumer) c17095o)) {
                    }
                }
            } catch (Throwable th2) {
                try {
                    doubleStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (doubleStream != null) {
            doubleStream.close();
        }
    }

    @Override // p315j$.util.stream.AbstractC17243c2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        this.f50266b = true;
        return this.f50143a.mo56350e();
    }
}
