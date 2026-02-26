package p315j$.util.stream;

import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.S1 */
/* loaded from: classes2.dex */
public final class C17191S1 extends AbstractC17201U1 implements InterfaceC17273i2 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    @Override // p315j$.util.stream.AbstractC17177P1, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f50052b);
    }

    @Override // p315j$.util.stream.InterfaceC17172O1
    /* renamed from: j */
    public final void mo56351j(InterfaceC17172O1 interfaceC17172O1) {
        this.f50052b += ((AbstractC17201U1) interfaceC17172O1).f50052b;
    }

    @Override // p315j$.util.stream.AbstractC17201U1, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        this.f50052b++;
    }
}
