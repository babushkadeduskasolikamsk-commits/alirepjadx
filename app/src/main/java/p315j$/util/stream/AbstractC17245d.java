package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.d */
/* loaded from: classes2.dex */
public abstract class AbstractC17245d extends CountedCompleter {

    /* renamed from: g */
    public static final int f50145g = ForkJoinPool.getCommonPoolParallelism() << 2;

    /* renamed from: a */
    public final AbstractC17327t1 f50146a;

    /* renamed from: b */
    public Spliterator f50147b;

    /* renamed from: c */
    public long f50148c;

    /* renamed from: d */
    public AbstractC17245d f50149d;

    /* renamed from: e */
    public AbstractC17245d f50150e;

    /* renamed from: f */
    public Object f50151f;

    /* renamed from: a */
    public abstract Object mo56377a();

    /* renamed from: c */
    public abstract AbstractC17245d mo56378c(Spliterator spliterator);

    public AbstractC17245d(AbstractC17327t1 abstractC17327t1, Spliterator spliterator) {
        super(null);
        this.f50146a = abstractC17327t1;
        this.f50147b = spliterator;
        this.f50148c = 0L;
    }

    public AbstractC17245d(AbstractC17245d abstractC17245d, Spliterator spliterator) {
        super(abstractC17245d);
        this.f50147b = spliterator;
        this.f50146a = abstractC17245d.f50146a;
        this.f50148c = abstractC17245d.f50148c;
    }

    /* renamed from: e */
    public static long m56461e(long j11) {
        long j12 = j11 / f50145g;
        if (j12 > 0) {
            return j12;
        }
        return 1L;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public Object getRawResult() {
        return this.f50151f;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final void setRawResult(Object obj) {
        if (obj != null) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: d */
    public void mo56458d(Object obj) {
        this.f50151f = obj;
    }

    /* renamed from: b */
    public final boolean m56462b() {
        return ((AbstractC17245d) getCompleter()) == null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        Spliterator spliteratorTrySplit;
        Spliterator spliterator = this.f50147b;
        long jEstimateSize = spliterator.estimateSize();
        long jM56461e = this.f50148c;
        if (jM56461e == 0) {
            jM56461e = m56461e(jEstimateSize);
            this.f50148c = jM56461e;
        }
        boolean z11 = false;
        AbstractC17245d abstractC17245d = this;
        while (jEstimateSize > jM56461e && (spliteratorTrySplit = spliterator.trySplit()) != null) {
            AbstractC17245d abstractC17245dMo56378c = abstractC17245d.mo56378c(spliteratorTrySplit);
            abstractC17245d.f50149d = abstractC17245dMo56378c;
            AbstractC17245d abstractC17245dMo56378c2 = abstractC17245d.mo56378c(spliterator);
            abstractC17245d.f50150e = abstractC17245dMo56378c2;
            abstractC17245d.setPendingCount(1);
            if (z11) {
                spliterator = spliteratorTrySplit;
                abstractC17245d = abstractC17245dMo56378c;
                abstractC17245dMo56378c = abstractC17245dMo56378c2;
            } else {
                abstractC17245d = abstractC17245dMo56378c2;
            }
            z11 = !z11;
            abstractC17245dMo56378c.fork();
            jEstimateSize = spliterator.estimateSize();
        }
        abstractC17245d.mo56458d(abstractC17245d.mo56377a());
        abstractC17245d.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(CountedCompleter countedCompleter) {
        this.f50147b = null;
        this.f50150e = null;
        this.f50149d = null;
    }
}
