package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.Q1 */
/* loaded from: classes2.dex */
public final class C17182Q1 extends AbstractC17201U1 implements InterfaceC17263g2 {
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

    @Override // p315j$.util.stream.AbstractC17177P1, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f50052b);
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        this.f50052b += ((AbstractC17201U1) interfaceC17172O1).f50052b;
    }

    @Override // p315j$.util.stream.AbstractC17201U1, p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.f50052b++;
    }
}
