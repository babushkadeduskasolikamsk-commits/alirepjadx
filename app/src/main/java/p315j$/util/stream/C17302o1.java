package p315j$.util.stream;

import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.o1 */
/* loaded from: classes2.dex */
public final class C17302o1 extends AbstractC17307p1 {

    /* renamed from: h */
    public final Object[] f50215h;

    public C17302o1(Spliterator spliterator, AbstractC17327t1 abstractC17327t1, Object[] objArr) {
        super(spliterator, abstractC17327t1, objArr.length);
        this.f50215h = objArr;
    }

    public C17302o1(C17302o1 c17302o1, Spliterator spliterator, long j11, long j12) {
        super(c17302o1, spliterator, j11, j12, c17302o1.f50215h.length);
        this.f50215h = c17302o1.f50215h;
    }

    @Override // p315j$.util.stream.AbstractC17307p1
    /* renamed from: a */
    public final AbstractC17307p1 mo56476a(Spliterator spliterator, long j11, long j12) {
        return new C17302o1(this, spliterator, j11, j12);
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        int i11 = this.f50228f;
        if (i11 >= this.f50229g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f50228f));
        }
        Object[] objArr = this.f50215h;
        this.f50228f = i11 + 1;
        objArr[i11] = obj;
    }
}
