package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.Consumer;
import p315j$.util.Spliterator;
import p315j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.p1 */
/* loaded from: classes2.dex */
public abstract class AbstractC17307p1 extends CountedCompleter implements InterfaceC17278j2 {

    /* renamed from: a */
    public final Spliterator f50223a;

    /* renamed from: b */
    public final AbstractC17327t1 f50224b;

    /* renamed from: c */
    public final long f50225c;

    /* renamed from: d */
    public final long f50226d;

    /* renamed from: e */
    public final long f50227e;

    /* renamed from: f */
    public int f50228f;

    /* renamed from: g */
    public int f50229g;

    /* renamed from: a */
    public abstract AbstractC17307p1 mo56476a(Spliterator spliterator, long j11, long j12);

    public /* synthetic */ void accept(double d11) {
        AbstractC17327t1.m56491C();
        throw null;
    }

    public /* synthetic */ void accept(int i11) {
        AbstractC17327t1.m56499J();
        throw null;
    }

    public /* synthetic */ void accept(long j11) {
        AbstractC17327t1.m56500K();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: e */
    public final /* synthetic */ boolean mo56350e() {
        return false;
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    public final /* synthetic */ void end() {
    }

    public AbstractC17307p1(Spliterator spliterator, AbstractC17327t1 abstractC17327t1, int i11) {
        this.f50223a = spliterator;
        this.f50224b = abstractC17327t1;
        this.f50225c = AbstractC17245d.m56461e(spliterator.estimateSize());
        this.f50226d = 0L;
        this.f50227e = i11;
    }

    public AbstractC17307p1(AbstractC17307p1 abstractC17307p1, Spliterator spliterator, long j11, long j12, int i11) {
        super(abstractC17307p1);
        this.f50223a = spliterator;
        this.f50224b = abstractC17307p1.f50224b;
        this.f50225c = abstractC17307p1.f50225c;
        this.f50226d = j11;
        this.f50227e = j12;
        if (j11 < 0 || j12 < 0 || (j11 + j12) - 1 >= i11) {
            throw new IllegalArgumentException(String.format("offset and length interval [%d, %d + %d) is not within array size interval [0, %d)", Long.valueOf(j11), Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i11)));
        }
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator spliteratorTrySplit;
        Spliterator spliterator = this.f50223a;
        AbstractC17307p1 abstractC17307p1Mo56476a = this;
        while (spliterator.estimateSize() > abstractC17307p1Mo56476a.f50225c && (spliteratorTrySplit = spliterator.trySplit()) != null) {
            abstractC17307p1Mo56476a.setPendingCount(1);
            long jEstimateSize = spliteratorTrySplit.estimateSize();
            AbstractC17307p1 abstractC17307p1 = abstractC17307p1Mo56476a;
            abstractC17307p1.mo56476a(spliteratorTrySplit, abstractC17307p1Mo56476a.f50226d, jEstimateSize).fork();
            abstractC17307p1Mo56476a = abstractC17307p1.mo56476a(spliterator, abstractC17307p1.f50226d + jEstimateSize, abstractC17307p1.f50227e - jEstimateSize);
        }
        AbstractC17307p1 abstractC17307p12 = abstractC17307p1Mo56476a;
        abstractC17307p12.f50224b.mo56445E0(spliterator, abstractC17307p12);
        abstractC17307p12.propagateCompletion();
    }

    @Override // p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        long j12 = this.f50227e;
        if (j11 > j12) {
            throw new IllegalStateException("size passed to Sink.begin exceeds array length");
        }
        int i11 = (int) this.f50226d;
        this.f50228f = i11;
        this.f50229g = i11 + ((int) j12);
    }
}
