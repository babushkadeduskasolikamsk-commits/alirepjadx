package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.w3 */
/* loaded from: classes2.dex */
public final class C17344w3 extends AbstractC17359z3 implements InterfaceC17024B, DoubleConsumer {

    /* renamed from: f */
    public double f50286f;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55954k(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55919B(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17114C3
    /* renamed from: b */
    public final Spliterator mo56347b(Spliterator spliterator) {
        return new C17344w3((InterfaceC17024B) spliterator, this);
    }

    @Override // p315j$.util.stream.AbstractC17359z3
    /* renamed from: g */
    public final void mo56539g(Object obj) {
        ((DoubleConsumer) obj).accept(this.f50286f);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.f50286f = d11;
    }

    @Override // p315j$.util.stream.AbstractC17359z3
    /* renamed from: i */
    public final AbstractC17239b3 mo56540i(int i11) {
        return new C17222Y2(i11);
    }
}
