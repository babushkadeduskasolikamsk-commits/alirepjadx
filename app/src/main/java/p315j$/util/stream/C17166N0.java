package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.N0 */
/* loaded from: classes2.dex */
public final class C17166N0 extends AbstractC17171O0 implements InterfaceC17111C0 {
    @Override // p315j$.util.stream.InterfaceC17121E0
    public final /* synthetic */ void forEach(Consumer consumer) {
        AbstractC17327t1.m56507R(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56510U(this, j11, j12);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final /* synthetic */ void mo56369k(Object[] objArr, int i11) {
        AbstractC17327t1.m56504O(this, (Long[]) objArr, i11);
    }

    @Override // p315j$.util.stream.InterfaceC17116D0
    public final Object newArray(int i11) {
        return new long[i11];
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final InterfaceC17033K spliterator() {
        return new C17252e1(this);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        return new C17252e1(this);
    }
}
