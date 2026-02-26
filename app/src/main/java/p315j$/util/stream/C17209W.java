package p315j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.Supplier;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.W */
/* loaded from: classes2.dex */
public final class C17209W extends AbstractC17224Z {
    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: M0 */
    public final Spliterator mo56430M0(Supplier supplier) {
        return new C17259f3(supplier);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final IntStream sequential() {
        this.f50118h.f50129s = false;
        return this;
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final IntStream parallel() {
        this.f50118h.f50129s = true;
        return this;
    }

    @Override // p315j$.util.stream.AbstractC17224Z, p315j$.util.stream.IntStream
    public final void forEach(IntConsumer intConsumer) {
        if (this.f50118h.f50129s) {
            super.forEach(intConsumer);
        } else {
            AbstractC17224Z.m56438U0(m56451S0()).forEachRemaining(intConsumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17224Z, p315j$.util.stream.IntStream
    public final void forEachOrdered(IntConsumer intConsumer) {
        if (this.f50118h.f50129s) {
            super.forEachOrdered(intConsumer);
        } else {
            AbstractC17224Z.m56438U0(m56451S0()).forEachRemaining(intConsumer);
        }
    }

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC17207V2.ORDERED.m56428m(this.f50123m) ? this : new C17320s(this, EnumC17207V2.f50077r, 2);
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
