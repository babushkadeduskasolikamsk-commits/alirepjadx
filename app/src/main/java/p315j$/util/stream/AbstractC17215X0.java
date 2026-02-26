package p315j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.X0 */
/* loaded from: classes2.dex */
public abstract class AbstractC17215X0 implements InterfaceC17121E0 {
    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return 0L;
    }

    /* renamed from: f */
    public final void m56432f(Object obj, int i11) {
    }

    /* renamed from: g */
    public final void m56433g(Object obj) {
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56511V(this, j11, j12, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final /* synthetic */ int mo56371o() {
        return 0;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public InterfaceC17121E0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final Object[] mo56370m(IntFunction intFunction) {
        return (Object[]) intFunction.apply(0);
    }
}
