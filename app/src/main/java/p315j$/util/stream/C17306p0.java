package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.p0 */
/* loaded from: classes2.dex */
public final class C17306p0 extends AbstractC17311q0 implements InterfaceC17263g2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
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

    @Override // p315j$.util.stream.AbstractC17311q0, p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        if (this.f50234a) {
            return;
        }
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d11);
        throw null;
    }
}
