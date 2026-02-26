package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.b */
/* loaded from: classes2.dex */
public abstract class AbstractC17235b extends AbstractC17245d {

    /* renamed from: h */
    public final AtomicReference f50134h;

    /* renamed from: i */
    public volatile boolean f50135i;

    /* renamed from: h */
    public abstract Object mo56379h();

    public AbstractC17235b(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        super(abstractC17327t1, spliterator);
        this.f50134h = new AtomicReference(null);
    }

    public AbstractC17235b(AbstractC17235b abstractC17235b, Spliterator spliterator) {
        super(abstractC17235b, spliterator);
        this.f50134h = abstractC17235b.f50134h;
    }

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    public final void compute() {
        Object objMo56379h;
        Spliterator spliteratorTrySplit;
        Spliterator spliterator = this.f50147b;
        long jEstimateSize = spliterator.estimateSize();
        long jM56461e = this.f50148c;
        if (jM56461e == 0) {
            jM56461e = AbstractC17245d.m56461e(jEstimateSize);
            this.f50148c = jM56461e;
        }
        AtomicReference atomicReference = this.f50134h;
        boolean z11 = false;
        AbstractC17235b abstractC17235b = this;
        while (true) {
            objMo56379h = atomicReference.get();
            if (objMo56379h != null) {
                break;
            }
            boolean z12 = abstractC17235b.f50135i;
            if (!z12) {
                CountedCompleter<?> completer = abstractC17235b.getCompleter();
                while (true) {
                    AbstractC17235b abstractC17235b2 = (AbstractC17235b) ((AbstractC17245d) completer);
                    if (z12 || abstractC17235b2 == null) {
                        break;
                    }
                    z12 = abstractC17235b2.f50135i;
                    completer = abstractC17235b2.getCompleter();
                }
            }
            if (z12) {
                objMo56379h = abstractC17235b.mo56379h();
                break;
            }
            if (jEstimateSize <= jM56461e || (spliteratorTrySplit = spliterator.trySplit()) == null) {
                break;
            }
            AbstractC17235b abstractC17235b3 = (AbstractC17235b) abstractC17235b.mo56378c(spliteratorTrySplit);
            abstractC17235b.f50149d = abstractC17235b3;
            AbstractC17235b abstractC17235b4 = (AbstractC17235b) abstractC17235b.mo56378c(spliterator);
            abstractC17235b.f50150e = abstractC17235b4;
            abstractC17235b.setPendingCount(1);
            if (z11) {
                spliterator = spliteratorTrySplit;
                abstractC17235b = abstractC17235b3;
                abstractC17235b3 = abstractC17235b4;
            } else {
                abstractC17235b = abstractC17235b4;
            }
            z11 = !z11;
            abstractC17235b3.fork();
            jEstimateSize = spliterator.estimateSize();
        }
        objMo56379h = abstractC17235b.mo56377a();
        abstractC17235b.mo56458d(objMo56379h);
        abstractC17235b.tryComplete();
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: d */
    public final void mo56458d(Object obj) {
        if (!m56462b()) {
            this.f50151f = obj;
        } else if (obj != null) {
            AtomicReference atomicReference = this.f50134h;
            while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
            }
        }
    }

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final Object getRawResult() {
        return m56460i();
    }

    /* renamed from: i */
    public final Object m56460i() {
        if (m56462b()) {
            Object obj = this.f50134h.get();
            return obj == null ? mo56379h() : obj;
        }
        return this.f50151f;
    }

    /* renamed from: f */
    public void mo56423f() {
        this.f50135i = true;
    }

    /* renamed from: g */
    public final void m56459g() {
        AbstractC17235b abstractC17235b = this;
        for (AbstractC17235b abstractC17235b2 = (AbstractC17235b) ((AbstractC17245d) getCompleter()); abstractC17235b2 != null; abstractC17235b2 = (AbstractC17235b) ((AbstractC17245d) abstractC17235b2.getCompleter())) {
            if (abstractC17235b2.f50149d == abstractC17235b) {
                AbstractC17235b abstractC17235b3 = (AbstractC17235b) abstractC17235b2.f50150e;
                if (!abstractC17235b3.f50135i) {
                    abstractC17235b3.mo56423f();
                }
            }
            abstractC17235b = abstractC17235b2;
        }
    }
}
