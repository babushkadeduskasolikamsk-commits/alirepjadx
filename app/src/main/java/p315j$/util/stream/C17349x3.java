package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17027E;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.x3 */
/* loaded from: classes2.dex */
public final class C17349x3 extends AbstractC17359z3 implements InterfaceC17027E, IntConsumer {

    /* renamed from: f */
    public int f50293f;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17114C3
    /* renamed from: b */
    public final Spliterator mo56347b(Spliterator spliterator) {
        return new C17349x3((InterfaceC17027E) spliterator, this);
    }

    @Override // p315j$.util.stream.AbstractC17359z3
    /* renamed from: g */
    public final void mo56539g(Object obj) {
        ((IntConsumer) obj).accept(this.f50293f);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        this.f50293f = i11;
    }

    @Override // p315j$.util.stream.AbstractC17359z3
    /* renamed from: i */
    public final AbstractC17239b3 mo56540i(int i11) {
        return new C17227Z2(i11);
    }
}
