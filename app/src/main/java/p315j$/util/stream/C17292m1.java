package p315j$.util.stream;

import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.m1 */
/* loaded from: classes2.dex */
public final class C17292m1 extends AbstractC17307p1 implements InterfaceC17268h2 {

    /* renamed from: h */
    public final int[] f50203h;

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

    public C17292m1(Spliterator spliterator, AbstractC17327t1 abstractC17327t1, int[] iArr) {
        super(spliterator, abstractC17327t1, iArr.length);
        this.f50203h = iArr;
    }

    public C17292m1(C17292m1 c17292m1, Spliterator spliterator, long j11, long j12) {
        super(c17292m1, spliterator, j11, j12, c17292m1.f50203h.length);
        this.f50203h = c17292m1.f50203h;
    }

    @Override // p315j$.util.stream.AbstractC17307p1
    /* renamed from: a */
    public final AbstractC17307p1 mo56476a(Spliterator spliterator, long j11, long j12) {
        return new C17292m1(this, spliterator, j11, j12);
    }

    @Override // p315j$.util.stream.AbstractC17307p1, p315j$.util.stream.InterfaceC17278j2
    public final void accept(int i11) {
        int i12 = this.f50228f;
        if (i12 >= this.f50229g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f50228f));
        }
        int[] iArr = this.f50203h;
        this.f50228f = i12 + 1;
        iArr[i12] = i11;
    }
}
