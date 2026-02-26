package p315j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;

/* renamed from: j$.util.concurrent.f */
/* loaded from: classes2.dex */
public final class C17058f extends C17068p implements Spliterator {

    /* renamed from: i */
    public final ConcurrentHashMap f49800i;

    /* renamed from: j */
    public long f49801j;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 4353;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C17058f(C17064l[] c17064lArr, int i11, int i12, int i13, long j11, ConcurrentHashMap concurrentHashMap) {
        super(c17064lArr, i11, i12, i13);
        this.f49800i = concurrentHashMap;
        this.f49801j = j11;
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        int i11 = this.f49822f;
        int i12 = this.f49823g;
        int i13 = (i11 + i12) >>> 1;
        if (i13 <= i11) {
            return null;
        }
        C17064l[] c17064lArr = this.f49817a;
        this.f49823g = i13;
        long j11 = this.f49801j >>> 1;
        this.f49801j = j11;
        return new C17058f(c17064lArr, this.f49824h, i13, i12, j11, this.f49800i);
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        while (true) {
            C17064l c17064lM56309a = m56309a();
            if (c17064lM56309a == null) {
                return;
            } else {
                consumer.m56376n(new C17063k(c17064lM56309a.f49810b, c17064lM56309a.f49811c, this.f49800i));
            }
        }
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        C17064l c17064lM56309a = m56309a();
        if (c17064lM56309a == null) {
            return false;
        }
        consumer.m56376n(new C17063k(c17064lM56309a.f49810b, c17064lM56309a.f49811c, this.f49800i));
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49801j;
    }
}
