package p315j$.util.stream;

import java.util.function.IntConsumer;
import p315j$.util.C17098r;
import p315j$.util.InterfaceC17027E;
import p315j$.util.Objects;

/* renamed from: j$.util.stream.V */
/* loaded from: classes2.dex */
public final class C17204V extends AbstractC17248d2 {

    /* renamed from: b */
    public boolean f50061b;

    /* renamed from: c */
    public final C17098r f50062c;

    /* renamed from: d */
    public final /* synthetic */ C17194T f50063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17204V(C17194T c17194t, InterfaceC17278j2 interfaceC17278j2) {
        super(interfaceC17278j2);
        this.f50063d = c17194t;
        InterfaceC17278j2 interfaceC17278j22 = this.f50155a;
        Objects.requireNonNull(interfaceC17278j22);
        this.f50062c = new C17098r(interfaceC17278j22, 1);
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        this.f50155a.mo56346c(-1L);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) throws Exception {
        IntStream intStream = (IntStream) ((C17145J) this.f50063d.f50043u).apply(i11);
        if (intStream != null) {
            try {
                boolean z11 = this.f50061b;
                C17098r c17098r = this.f50062c;
                if (!z11) {
                    intStream.sequential().forEach(c17098r);
                } else {
                    InterfaceC17027E interfaceC17027ESpliterator = intStream.sequential().spliterator();
                    while (!this.f50155a.mo56350e() && interfaceC17027ESpliterator.tryAdvance((IntConsumer) c17098r)) {
                    }
                }
            } catch (Throwable th2) {
                try {
                    intStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (intStream != null) {
            intStream.close();
        }
    }

    @Override // p315j$.util.stream.AbstractC17248d2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final boolean mo56350e() {
        this.f50061b = true;
        return this.f50155a.mo56350e();
    }
}
