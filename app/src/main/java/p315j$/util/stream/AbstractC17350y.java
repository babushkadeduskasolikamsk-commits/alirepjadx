package p315j$.util.stream;

import java.util.function.Supplier;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.y */
/* loaded from: classes2.dex */
public abstract class AbstractC17350y extends AbstractC17355z {
    @Override // p315j$.util.stream.AbstractC17229a
    /* renamed from: P0 */
    public final boolean mo56431P0() {
        return false;
    }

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

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC17207V2.ORDERED.m56428m(this.f50123m) ? this : new C17315r(this, EnumC17207V2.f50077r, 1);
    }

    @Override // p315j$.util.stream.AbstractC17229a, p315j$.util.stream.BaseStream
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
