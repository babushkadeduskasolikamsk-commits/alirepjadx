package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.Q */
/* loaded from: classes2.dex */
public final class C17180Q extends CountedCompleter {

    /* renamed from: a */
    public Spliterator f50024a;

    /* renamed from: b */
    public final InterfaceC17278j2 f50025b;

    /* renamed from: c */
    public final AbstractC17327t1 f50026c;

    /* renamed from: d */
    public long f50027d;

    public C17180Q(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, InterfaceC17278j2 interfaceC17278j2) {
        super(null);
        this.f50025b = interfaceC17278j2;
        this.f50026c = abstractC17327t1;
        this.f50024a = spliterator;
        this.f50027d = 0L;
    }

    public C17180Q(C17180Q c17180q, Spliterator spliterator) {
        super(c17180q);
        this.f50024a = spliterator;
        this.f50025b = c17180q.f50025b;
        this.f50027d = c17180q.f50027d;
        this.f50026c = c17180q.f50026c;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator spliteratorTrySplit;
        Spliterator spliterator = this.f50024a;
        long jEstimateSize = spliterator.estimateSize();
        long jM56461e = this.f50027d;
        if (jM56461e == 0) {
            jM56461e = AbstractC17245d.m56461e(jEstimateSize);
            this.f50027d = jM56461e;
        }
        boolean zM56428m = EnumC17207V2.SHORT_CIRCUIT.m56428m(((AbstractC17229a) this.f50026c).f50123m);
        InterfaceC17278j2 interfaceC17278j2 = this.f50025b;
        boolean z11 = false;
        C17180Q c17180q = this;
        while (true) {
            if (zM56428m && interfaceC17278j2.mo56350e()) {
                break;
            }
            if (jEstimateSize <= jM56461e || (spliteratorTrySplit = spliterator.trySplit()) == null) {
                break;
            }
            C17180Q c17180q2 = new C17180Q(c17180q, spliteratorTrySplit);
            c17180q.addToPendingCount(1);
            if (z11) {
                spliterator = spliteratorTrySplit;
            } else {
                C17180Q c17180q3 = c17180q;
                c17180q = c17180q2;
                c17180q2 = c17180q3;
            }
            z11 = !z11;
            c17180q.fork();
            c17180q = c17180q2;
            jEstimateSize = spliterator.estimateSize();
        }
        c17180q.f50026c.mo56452f0(spliterator, interfaceC17278j2);
        c17180q.f50024a = null;
        c17180q.propagateCompletion();
    }
}
