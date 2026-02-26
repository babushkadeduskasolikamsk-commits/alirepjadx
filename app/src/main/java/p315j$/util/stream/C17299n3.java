package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.n3 */
/* loaded from: classes2.dex */
public final class C17299n3 extends AbstractC17217X2 implements InterfaceC17027E {
    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: e */
    public final AbstractC17217X2 mo56373e(Spliterator spliterator) {
        return new C17299n3(this.f50097b, spliterator, this.f50096a);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: d */
    public final void mo56372d() {
        C17173O2 c17173o2 = new C17173O2();
        this.f50103h = c17173o2;
        Objects.requireNonNull(c17173o2);
        this.f50100e = this.f50097b.mo56446F0(new C17294m3(c17173o2, 1));
        this.f50101f = new C17086g(this, 10);
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final InterfaceC17027E trySplit() {
        return (InterfaceC17027E) super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final InterfaceC17033K trySplit() {
        return (InterfaceC17027E) super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC17027E) super.trySplit();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i11;
        Objects.requireNonNull(intConsumer);
        boolean zM56434a = m56434a();
        if (zM56434a) {
            C17173O2 c17173o2 = (C17173O2) this.f50103h;
            long j11 = this.f50102g;
            int iM56415r = c17173o2.m56415r(j11);
            if (c17173o2.f50141c == 0 && iM56415r == 0) {
                i11 = ((int[]) c17173o2.f50038e)[(int) j11];
            } else {
                i11 = ((int[][]) c17173o2.f50039f)[iM56415r][(int) (j11 - c17173o2.f50142d[iM56415r])];
            }
            intConsumer.accept(i11);
        }
        return zM56434a;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(IntConsumer intConsumer) {
        if (this.f50103h == null && !this.f50104i) {
            Objects.requireNonNull(intConsumer);
            m56436c();
            Objects.requireNonNull(intConsumer);
            C17294m3 c17294m3 = new C17294m3(intConsumer, 0);
            this.f50097b.mo56445E0(this.f50099d, c17294m3);
            this.f50104i = true;
            return;
        }
        while (tryAdvance(intConsumer)) {
        }
    }
}
