package p315j$.util.stream;

import java.util.function.LongConsumer;
import p315j$.util.C17361u;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Objects;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.d0 */
/* loaded from: classes2.dex */
public final class C17246d0 extends AbstractC17253e2 {

    /* renamed from: b */
    public boolean f50152b;

    /* renamed from: c */
    public final C17361u f50153c;

    /* renamed from: d */
    public final /* synthetic */ C17251e0 f50154d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17246d0(C17251e0 c17251e0, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50154d = c17251e0;
        InterfaceC17278j2 interfaceC17278j22 = this.f50160a;
        Objects.requireNonNull(interfaceC17278j22);
        this.f50153c = new C17361u(interfaceC17278j22, 1);
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50160a.mo56346c(-1L);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) throws Exception {
        LongStream longStream = (LongStream) ((C17086g) this.f50154d.f50159u).apply(j11);
        if (longStream != null) {
            try {
                boolean z11 = this.f50152b;
                C17361u c17361u = this.f50153c;
                if (!z11) {
                    longStream.sequential().forEach(c17361u);
                } else {
                    InterfaceC17030H interfaceC17030HSpliterator = longStream.sequential().spliterator();
                    while (!this.f50160a.mo56350e() && interfaceC17030HSpliterator.tryAdvance((LongConsumer) c17361u)) {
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
        }
    }

    @Override // p315j$.util.stream.AbstractC17253e2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        this.f50152b = true;
        return this.f50160a.mo56350e();
    }
}
