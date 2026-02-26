package p315j$.util.stream;

import java.util.function.Consumer;

/* renamed from: j$.util.stream.Y1 */
/* loaded from: classes2.dex */
public final class C17221Y1 extends AbstractC17238b2 {
    @Override // p315j$.util.stream.AbstractC17238b2, p315j$.util.stream.Stream
    public final void forEach(Consumer consumer) {
        if (!this.f50118h.f50129s) {
            m56451S0().forEachRemaining(consumer);
        } else {
            super.forEach(consumer);
        }
    }

    @Override // p315j$.util.stream.AbstractC17238b2, p315j$.util.stream.Stream
    public final void forEachOrdered(Consumer consumer) {
        if (!this.f50118h.f50129s) {
            m56451S0().forEachRemaining(consumer);
        } else {
            super.forEachOrdered(consumer);
        }
    }

    @Override // p315j$.util.stream.BaseStream
    public final BaseStream unordered() {
        return !EnumC17207V2.ORDERED.m56428m(this.f50123m) ? this : new C17216X1(this, EnumC17207V2.f50077r);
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
