package p315j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.Supplier;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.w */
/* loaded from: classes2.dex */
public final class C17340w extends AbstractC17355z {
    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: M0 */
    public final Spliterator mo56430M0(Supplier supplier) {
        return new C17254e3(supplier);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final DoubleStream sequential() {
        this.f50118h.f50129s = false;
        return this;
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final DoubleStream parallel() {
        this.f50118h.f50129s = true;
        return this;
    }

    @Override // p315j$.util.stream.AbstractC17355z, p315j$.util.stream.DoubleStream
    public final void forEach(DoubleConsumer doubleConsumer) {
        if (this.f50118h.f50129s) {
            super.forEach(doubleConsumer);
        } else {
            AbstractC17355z.m56542U0(m56451S0()).forEachRemaining(doubleConsumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17355z, p315j$.util.stream.DoubleStream
    public final void forEachOrdered(DoubleConsumer doubleConsumer) {
        if (this.f50118h.f50129s) {
            super.forEachOrdered(doubleConsumer);
        } else {
            AbstractC17355z.m56542U0(m56451S0()).forEachRemaining(doubleConsumer);
        }
    }

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC17207V2.ORDERED.m56428m(this.f50123m) ? this : new C17315r(this, EnumC17207V2.f50077r, 1);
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
