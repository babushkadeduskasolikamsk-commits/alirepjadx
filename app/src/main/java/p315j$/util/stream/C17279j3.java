package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Spliterator;
import p315j$.util.concurrent.C17072t;
import p315j$.util.concurrent.ConcurrentHashMap;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.j3 */
/* loaded from: classes2.dex */
public final class C17279j3 implements Spliterator, Consumer {

    /* renamed from: d */
    public static final Object f50181d = new Object();

    /* renamed from: a */
    public final Spliterator f50182a;

    /* renamed from: b */
    public final ConcurrentHashMap f50183b;

    /* renamed from: c */
    public Object f50184c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    public C17279j3(Spliterator spliterator, ConcurrentHashMap concurrentHashMap) {
        this.f50182a = spliterator;
        this.f50183b = concurrentHashMap;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        this.f50184c = obj;
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        while (this.f50182a.tryAdvance(this)) {
            Object obj = this.f50184c;
            if (obj == null) {
                obj = f50181d;
            }
            if (this.f50183b.putIfAbsent(obj, Boolean.TRUE) == null) {
                consumer.m56376n(this.f50184c);
                this.f50184c = null;
                return true;
            }
        }
        return false;
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        this.f50182a.forEachRemaining(new C17072t(8, this, consumer));
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.f50182a.trySplit();
        if (spliteratorTrySplit != null) {
            return new C17279j3(spliteratorTrySplit, this.f50183b);
        }
        return null;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f50182a.estimateSize();
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return (this.f50182a.characteristics() & (-16469)) | 1;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f50182a.getComparator();
    }
}
