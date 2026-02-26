package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17030H;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.y3 */
/* loaded from: classes2.dex */
public final class C17354y3 extends AbstractC17359z3 implements InterfaceC17030H, LongConsumer {

    /* renamed from: f */
    public long f50299f;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55956m(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55921D(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17114C3
    /* renamed from: b */
    public final Spliterator mo56347b(Spliterator spliterator) {
        return new C17354y3((InterfaceC17030H) spliterator, this);
    }

    @Override // p315j$.util.stream.AbstractC17359z3
    /* renamed from: g */
    public final void mo56539g(Object obj) {
        ((LongConsumer) obj).accept(this.f50299f);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j11) {
        this.f50299f = j11;
    }

    @Override // p315j$.util.stream.AbstractC17359z3
    /* renamed from: i */
    public final AbstractC17239b3 mo56540i(int i11) {
        return new C17233a3(i11);
    }
}
