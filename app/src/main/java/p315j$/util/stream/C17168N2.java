package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17045X;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.N2 */
/* loaded from: classes2.dex */
public final class C17168N2 extends AbstractC17187R2 implements InterfaceC17027E {

    /* renamed from: g */
    public final /* synthetic */ C17173O2 f50011g;

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: a */
    public final void mo56394a(int i11, Object obj, Object obj2) {
        ((IntConsumer) obj2).accept(((int[]) obj)[i11]);
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: b */
    public final InterfaceC17033K mo56395b(Object obj, int i11, int i12) {
        int[] iArr = (int[]) obj;
        int i13 = i12 + i11;
        Spliterators.m56281a(((int[]) Objects.requireNonNull(iArr)).length, i11, i13);
        return new C17045X(iArr, i11, i13, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17168N2(C17173O2 c17173o2, int i11, int i12, int i13, int i14) {
        super(c17173o2, i11, i12, i13, i14);
        this.f50011g = c17173o2;
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: c */
    public final InterfaceC17033K mo56396c(int i11, int i12, int i13, int i14) {
        return new C17168N2(this.f50011g, i11, i12, i13, i14);
    }
}
