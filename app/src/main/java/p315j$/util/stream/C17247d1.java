package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17027E;

/* renamed from: j$.util.stream.d1 */
/* loaded from: classes2.dex */
public final class C17247d1 extends AbstractC17257f1 implements InterfaceC17027E {
    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }
}
