package p315j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.C17047Z;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;
import p315j$.util.Spliterators;

/* renamed from: j$.util.stream.P2 */
/* loaded from: classes2.dex */
public final class C17178P2 extends AbstractC17187R2 implements InterfaceC17030H {

    /* renamed from: g */
    public final /* synthetic */ C17183Q2 f50022g;

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55956m(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55921D(this, consumer);
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: a */
    public final void mo56394a(int i11, Object obj, Object obj2) {
        ((LongConsumer) obj2).accept(((long[]) obj)[i11]);
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: b */
    public final InterfaceC17033K mo56395b(Object obj, int i11, int i12) {
        long[] jArr = (long[]) obj;
        int i13 = i12 + i11;
        Spliterators.m56281a(((long[]) Objects.requireNonNull(jArr)).length, i11, i13);
        return new C17047Z(jArr, i11, i13, 1040);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17178P2(C17183Q2 c17183q2, int i11, int i12, int i13, int i14) {
        super(c17183q2, i11, i12, i13, i14);
        this.f50022g = c17183q2;
    }

    @Override // p315j$.util.stream.AbstractC17187R2
    /* renamed from: c */
    public final InterfaceC17033K mo56396c(int i11, int i12, int i13, int i14) {
        return new C17178P2(this.f50022g, i11, i12, i13, i14);
    }
}
