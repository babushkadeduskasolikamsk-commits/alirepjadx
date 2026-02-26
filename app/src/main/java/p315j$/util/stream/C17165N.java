package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.N */
/* loaded from: classes2.dex */
public final class C17165N extends AbstractC17170O {

    /* renamed from: b */
    public final Consumer f50007b;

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

    public C17165N(Consumer consumer, boolean z11) {
        super(z11);
        this.f50007b = consumer;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        this.f50007b.m56376n(obj);
    }
}
