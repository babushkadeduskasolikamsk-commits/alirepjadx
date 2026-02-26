package p315j$.util.stream;

import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17027E;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.r3 */
/* loaded from: classes2.dex */
public final class C17319r3 extends AbstractC17329t3 implements InterfaceC17027E {
    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17339v3
    /* renamed from: a */
    public final Spliterator mo56487a(Spliterator spliterator, long j11, long j12, long j13, long j14) {
        return new C17319r3((InterfaceC17027E) spliterator, j11, j12, j13, j14);
    }

    @Override // p315j$.util.stream.AbstractC17329t3
    /* renamed from: b */
    public final Object mo56488b() {
        return new C17356z0(1);
    }
}
