package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.l1 */
/* loaded from: classes2.dex */
public final class C17287l1 extends AbstractC17307p1 implements InterfaceC17263g2 {

    /* renamed from: h */
    public final double[] f50198h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56352n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17263g2
    /* renamed from: n */
    public final /* synthetic */ void mo56352n(Double d11) {
        AbstractC17327t1.m56493D(this, d11);
    }

    public C17287l1(Spliterator spliterator, AbstractC17327t1 abstractC17327t1, double[] dArr) {
        super(spliterator, abstractC17327t1, dArr.length);
        this.f50198h = dArr;
    }

    public C17287l1(C17287l1 c17287l1, Spliterator spliterator, long j11, long j12) {
        super(c17287l1, spliterator, j11, j12, c17287l1.f50198h.length);
        this.f50198h = c17287l1.f50198h;
    }

    @Override // p315j$.util.stream.AbstractC17307p1
    /* renamed from: a */
    public final AbstractC17307p1 mo56476a(Spliterator spliterator, long j11, long j12) {
        return new C17287l1(this, spliterator, j11, j12);
    }

    @Override // p315j$.util.stream.AbstractC17307p1, p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        int i11 = this.f50228f;
        if (i11 >= this.f50229g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f50228f));
        }
        double[] dArr = this.f50198h;
        this.f50228f = i11 + 1;
        dArr[i11] = d11;
    }
}
