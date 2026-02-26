package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.U0 */
/* loaded from: classes2.dex */
public final class C17200U0 extends AbstractC17215X0 implements InterfaceC17101A0 {
    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC17327t1.m56506Q(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17215X0, p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56509T(this, j11, j12);
    }

    @Override // p315j$.util.stream.AbstractC17215X0, p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC17121E0 mo56360a(int i11) {
        mo56360a(i11);
        throw null;
    }

    @Override // p315j$.util.stream.AbstractC17215X0, p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17116D0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final /* synthetic */ void mo56369k(Object[] objArr, int i11) {
        AbstractC17327t1.m56503N(this, (Integer[]) objArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo56361b() {
        return AbstractC17327t1.f50257e;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* bridge */ /* synthetic */ InterfaceC17033K spliterator() {
        return Spliterators.f49746b;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.f49746b;
    }
}
