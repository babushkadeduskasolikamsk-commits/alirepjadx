package p315j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.stream.n0 */
/* loaded from: classes2.dex */
public final class C17296n0 extends AbstractC17311q0 implements InterfaceC17268h2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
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

    @Override // p315j$.util.stream.AbstractC17311q0, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        if (this.f50234a) {
            return;
        }
        IntPredicate intPredicate = null;
        intPredicate.test(i11);
        throw null;
    }
}
