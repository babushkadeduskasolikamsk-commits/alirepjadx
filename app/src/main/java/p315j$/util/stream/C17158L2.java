package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17040S;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.L2 */
/* loaded from: classes2.dex */
public final class C17158L2 extends AbstractC17187R2 implements InterfaceC17024B {

    /* renamed from: g */
    public final /* synthetic */ C17163M2 f50001g;

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55954k(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55919B(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: a */
    public final void mo56394a(int i11, Object obj, Object obj2) {
        ((DoubleConsumer) obj2).accept(((double[]) obj)[i11]);
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: b */
    public final InterfaceC17033K mo56395b(Object obj, int i11, int i12) {
        double[] dArr = (double[]) obj;
        int i13 = i12 + i11;
        Spliterators.m56281a(((double[]) Objects.requireNonNull(dArr)).length, i11, i13);
        return new C17040S(dArr, i11, i13, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17158L2(C17163M2 c17163m2, int i11, int i12, int i13, int i14) {
        super(c17163m2, i11, i12, i13, i14);
        this.f50001g = c17163m2;
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: c */
    public final InterfaceC17033K mo56396c(int i11, int i12, int i13, int i14) {
        return new C17158L2(this.f50001g, i11, i12, i13, i14);
    }
}
