package p315j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.Supplier;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.f0 */
/* loaded from: classes2.dex */
public final class C17256f0 extends AbstractC17271i0 {
    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: M0 */
    public final Spliterator mo56430M0(Supplier supplier) {
        return new C17264g3(supplier);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final LongStream sequential() {
        this.f50118h.f50129s = false;
        return this;
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final LongStream parallel() {
        this.f50118h.f50129s = true;
        return this;
    }

    @Override // p315j$.util.stream.AbstractC17271i0, p315j$.util.stream.LongStream
    public final void forEach(LongConsumer longConsumer) {
        if (this.f50118h.f50129s) {
            super.forEach(longConsumer);
        } else {
            AbstractC17271i0.m56468U0(m56451S0()).forEachRemaining(longConsumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17271i0, p315j$.util.stream.LongStream
    public final void forEachOrdered(LongConsumer longConsumer) {
        if (this.f50118h.f50129s) {
            super.forEachOrdered(longConsumer);
        } else {
            AbstractC17271i0.m56468U0(m56451S0()).forEachRemaining(longConsumer);
        }
    }

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC17207V2.ORDERED.m56428m(this.f50123m) ? this : new C17325t(this, EnumC17207V2.f50077r, 4);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: P0 */
    public final boolean mo56431P0() {
        throw new UnsupportedOperationException();
    }

    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: Q0 */
    public final InterfaceC17278j2 mo56355Q0(int i11, InterfaceC17278j2 interfaceC17278j2) {
        throw new UnsupportedOperationException();
    }
}
