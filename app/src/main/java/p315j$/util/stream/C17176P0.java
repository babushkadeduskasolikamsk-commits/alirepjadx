package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.P0 */
/* loaded from: classes2.dex */
public final class C17176P0 extends AbstractC17131G0 {
    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        if (j11 == 0 && j12 == this.f49946c) {
            return this;
        }
        long jCount = this.f49944a.count();
        if (j11 >= jCount) {
            return this.f49945b.mo56368i(j11 - jCount, j12 - jCount, intFunction);
        }
        if (j12 > jCount) {
            return AbstractC17327t1.m56520e0(EnumC17212W2.REFERENCE, this.f49944a.mo56368i(j11, jCount, intFunction), this.f49945b.mo56368i(0L, j12 - jCount, intFunction));
        }
        return this.f49944a.mo56368i(j11, j12, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        return new C17262g1(this);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final void mo56369k(Object[] objArr, int i11) {
        Objects.requireNonNull(objArr);
        InterfaceC17121E0 interfaceC17121E0 = this.f49944a;
        interfaceC17121E0.mo56369k(objArr, i11);
        this.f49945b.mo56369k(objArr, i11 + ((int) interfaceC17121E0.count()));
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final Object[] mo56370m(IntFunction intFunction) {
        long j11 = this.f49946c;
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) j11);
        mo56369k(objArr, 0);
        return objArr;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final void forEach(Consumer consumer) {
        this.f49944a.forEach(consumer);
        this.f49945b.forEach(consumer);
    }

    public final String toString() {
        long j11 = this.f49946c;
        return j11 < 32 ? String.format("ConcNode[%s.%s]", this.f49944a, this.f49945b) : String.format("ConcNode[size=%d]", Long.valueOf(j11));
    }
}
