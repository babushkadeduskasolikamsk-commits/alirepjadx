package p315j$.util.stream;

import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.n1 */
/* loaded from: classes2.dex */
public final class C17297n1 extends AbstractC17307p1 implements InterfaceC17273i2 {

    /* renamed from: h */
    public final long[] f50210h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m56376n(Object obj) {
        mo56407l((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // p315j$.util.stream.InterfaceC17273i2
    /* renamed from: l */
    public final /* synthetic */ void mo56407l(Long l11) {
        AbstractC17327t1.m56497H(this, l11);
    }

    public C17297n1(Spliterator spliterator, AbstractC17327t1 abstractC17327t1, long[] jArr) {
        super(spliterator, abstractC17327t1, jArr.length);
        this.f50210h = jArr;
    }

    public C17297n1(C17297n1 c17297n1, Spliterator spliterator, long j11, long j12) {
        super(c17297n1, spliterator, j11, j12, c17297n1.f50210h.length);
        this.f50210h = c17297n1.f50210h;
    }

    @Override // p315j$.util.stream.AbstractC17307p1
    /* renamed from: a */
    public final AbstractC17307p1 mo56476a(Spliterator spliterator, long j11, long j12) {
        return new C17297n1(this, spliterator, j11, j12);
    }

    @Override // p315j$.util.stream.AbstractC17307p1, p315j$.util.stream.InterfaceC17278j2, java.util.function.LongConsumer
    public final void accept(long j11) {
        int i11 = this.f50228f;
        if (i11 >= this.f50229g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f50228f));
        }
        long[] jArr = this.f50210h;
        this.f50228f = i11 + 1;
        jArr[i11] = j11;
    }
}
