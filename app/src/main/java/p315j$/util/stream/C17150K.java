package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.K */
/* loaded from: classes2.dex */
public final class C17150K extends AbstractC17170O implements InterfaceC17263g2 {

    /* renamed from: b */
    public final DoubleConsumer f49980b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56352n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // p315j$.util.stream.InterfaceC17263g2
    /* renamed from: n */
    public final /* synthetic */ void mo56352n(Double d11) {
        AbstractC17327t1.m56493D(this, d11);
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: f */
    public final Object mo56319f(AbstractC17229a abstractC17229a, Spliterator spliterator) {
        abstractC17229a.mo56445E0(spliterator, this);
        return null;
    }

    @Override // p315j$.util.stream.InterfaceC17134G3
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ Object mo56320i(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        m56412a(abstractC17327t1, spliterator);
        return null;
    }

    public C17150K(DoubleConsumer doubleConsumer, boolean z11) {
        super(z11);
        this.f49980b = doubleConsumer;
    }

    @Override // p315j$.util.stream.AbstractC17170O, p315j$.util.stream.InterfaceC17278j2, p315j$.util.stream.InterfaceC17263g2, java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.f49980b.accept(d11);
    }
}
