package p315j$.util.stream;

import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.R1 */
/* loaded from: classes2.dex */
public final class C17186R1 extends AbstractC17201U1 implements InterfaceC17268h2 {
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56380d((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17268h2
    /* renamed from: d */
    public final /* synthetic */ void mo56380d(Integer num) {
        AbstractC17327t1.m56495F(this, num);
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

    @Override // p315j$.util.stream.AbstractC17201U1, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        this.f50052b++;
    }
}
