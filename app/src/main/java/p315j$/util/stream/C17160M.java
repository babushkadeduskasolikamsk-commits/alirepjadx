package p315j$.util.stream;

import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.M */
/* loaded from: classes2.dex */
public final class C17160M extends AbstractC17170O implements InterfaceC17273i2 {

    /* renamed from: b */
    public final LongConsumer f50003b;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // java.util.function.Supplier
    public final /* bridge */ /* synthetic */ Object get() {
        return null;
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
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

    public C17160M(LongConsumer longConsumer, boolean z11) {
        super(z11);
        this.f50003b = longConsumer;
    }

    @Override // p315j$.util.stream.AbstractC17170O, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        this.f50003b.accept(j11);
    }
}
