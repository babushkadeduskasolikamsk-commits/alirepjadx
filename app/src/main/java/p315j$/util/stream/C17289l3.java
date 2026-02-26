package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.l3 */
/* loaded from: classes2.dex */
public final class C17289l3 extends AbstractC17217X2 implements InterfaceC17024B {
    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55954k(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55919B(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: e */
    public final AbstractC17217X2 mo56373e(Spliterator spliterator) {
        return new C17289l3(this.f50097b, spliterator, this.f50096a);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: d */
    public final void mo56372d() {
        C17163M2 c17163m2 = new C17163M2();
        this.f50103h = c17163m2;
        Objects.requireNonNull(c17163m2);
        this.f50100e = this.f50097b.mo56446F0(new C17284k3(c17163m2, 1));
        this.f50101f = new C17086g(this, 9);
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final InterfaceC17024B trySplit() {
        return (InterfaceC17024B) super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final InterfaceC17033K trySplit() {
        return (InterfaceC17024B) super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC17024B) super.trySplit();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        double d11;
        Objects.requireNonNull(doubleConsumer);
        boolean zM56434a = m56434a();
        if (zM56434a) {
            C17163M2 c17163m2 = (C17163M2) this.f50103h;
            long j11 = this.f50102g;
            int iM56415r = c17163m2.m56415r(j11);
            if (c17163m2.f50141c == 0 && iM56415r == 0) {
                d11 = ((double[]) c17163m2.f50038e)[(int) j11];
            } else {
                d11 = ((double[][]) c17163m2.f50039f)[iM56415r][(int) (j11 - c17163m2.f50142d[iM56415r])];
            }
            doubleConsumer.accept(d11);
        }
        return zM56434a;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        if (this.f50103h == null && !this.f50104i) {
            Objects.requireNonNull(doubleConsumer);
            m56436c();
            Objects.requireNonNull(doubleConsumer);
            C17284k3 c17284k3 = new C17284k3(doubleConsumer, 0);
            this.f50097b.mo56445E0(this.f50099d, c17284k3);
            this.f50104i = true;
            return;
        }
        while (tryAdvance(doubleConsumer)) {
        }
    }
}
