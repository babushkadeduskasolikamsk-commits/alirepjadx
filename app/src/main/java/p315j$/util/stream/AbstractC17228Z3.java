package p315j$.util.stream;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.Z3 */
/* loaded from: classes2.dex */
public abstract class AbstractC17228Z3 implements Spliterator {

    /* renamed from: a */
    public final Spliterator f50114a;

    /* renamed from: b */
    public final AtomicBoolean f50115b;

    /* renamed from: c */
    public boolean f50116c;

    /* renamed from: d */
    public int f50117d;

    /* renamed from: b */
    public abstract Spliterator mo56429b(Spliterator spliterator);

    @Override // p315j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    @Override // p315j$.util.Spliterator
    public void forEachRemaining(Consumer consumer) {
        while (tryAdvance(consumer)) {
        }
    }

    public AbstractC17228Z3(Spliterator spliterator) {
        this.f50116c = true;
        this.f50114a = spliterator;
        this.f50115b = new AtomicBoolean();
    }

    public AbstractC17228Z3(Spliterator spliterator, AbstractC17228Z3 abstractC17228Z3) {
        this.f50116c = true;
        this.f50114a = spliterator;
        abstractC17228Z3.getClass();
        this.f50115b = abstractC17228Z3.f50115b;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f50114a.estimateSize();
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return this.f50114a.characteristics() & (-16449);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f50114a.getComparator();
    }

    @Override // p315j$.util.Spliterator
    public Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.f50114a.trySplit();
        if (spliteratorTrySplit != null) {
            return mo56429b(spliteratorTrySplit);
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m56444a() {
        return (this.f50117d == 0 && this.f50115b.get()) ? false : true;
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17027E trySplit() {
        return (InterfaceC17027E) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17030H trySplit() {
        return (InterfaceC17030H) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return (InterfaceC17024B) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        return (InterfaceC17033K) trySplit();
    }
}
