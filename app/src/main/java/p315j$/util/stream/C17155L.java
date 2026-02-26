package p315j$.util.stream;

import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.L */
/* loaded from: classes2.dex */
public final class C17155L extends AbstractC17170O implements InterfaceC17268h2 {

    /* renamed from: b */
    public final IntConsumer f49997b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56380d((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2
    /* renamed from: d */
    public final /* synthetic */ void mo56380d(Integer num) {
        AbstractC17327t1.m56495F(this, num);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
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

    public C17155L(IntConsumer intConsumer, boolean z11) {
        super(z11);
        this.f49997b = intConsumer;
    }

    @Override // p315j$.util.stream.AbstractC17170O, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        this.f49997b.accept(i11);
    }
}
