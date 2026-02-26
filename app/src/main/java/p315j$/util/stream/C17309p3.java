package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterator;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.p3 */
/* loaded from: classes2.dex */
public final class C17309p3 extends AbstractC17217X2 implements InterfaceC17030H {
    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55956m(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55921D(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: e */
    public final AbstractC17217X2 mo56373e(Spliterator spliterator) {
        return new C17309p3(this.f50097b, spliterator, this.f50096a);
    }

    @Override // p315j$.util.stream.AbstractC17217X2
    /* renamed from: d */
    public final void mo56372d() {
        C17183Q2 c17183q2 = new C17183Q2();
        this.f50103h = c17183q2;
        Objects.requireNonNull(c17183q2);
        this.f50100e = this.f50097b.mo56446F0(new C17304o3(c17183q2, 1));
        this.f50101f = new C17086g(this, 11);
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final InterfaceC17030H trySplit() {
        return (InterfaceC17030H) super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final InterfaceC17033K trySplit() {
        return (InterfaceC17030H) super.trySplit();
    }

    @Override // p315j$.util.stream.AbstractC17217X2, p315j$.util.Spliterator
    public final Spliterator trySplit() {
        return (InterfaceC17030H) super.trySplit();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(LongConsumer longConsumer) {
        long j11;
        Objects.requireNonNull(longConsumer);
        boolean zM56434a = m56434a();
        if (zM56434a) {
            C17183Q2 c17183q2 = (C17183Q2) this.f50103h;
            long j12 = this.f50102g;
            int iM56415r = c17183q2.m56415r(j12);
            if (c17183q2.f50141c == 0 && iM56415r == 0) {
                j11 = ((long[]) c17183q2.f50038e)[(int) j12];
            } else {
                j11 = ((long[][]) c17183q2.f50039f)[iM56415r][(int) (j12 - c17183q2.f50142d[iM56415r])];
            }
            longConsumer.accept(j11);
        }
        return zM56434a;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(LongConsumer longConsumer) {
        if (this.f50103h == null && !this.f50104i) {
            Objects.requireNonNull(longConsumer);
            m56436c();
            Objects.requireNonNull(longConsumer);
            C17304o3 c17304o3 = new C17304o3(longConsumer, 0);
            this.f50097b.mo56445E0(this.f50099d, c17304o3);
            this.f50104i = true;
            return;
        }
        while (tryAdvance(longConsumer)) {
        }
    }
}
