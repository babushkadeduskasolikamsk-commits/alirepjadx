package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import p315j$.util.Spliterator;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.util.stream.P */
/* loaded from: classes2.dex */
public final class C17175P extends CountedCompleter {

    /* renamed from: a */
    public final AbstractC17327t1 f50014a;

    /* renamed from: b */
    public Spliterator f50015b;

    /* renamed from: c */
    public final long f50016c;

    /* renamed from: d */
    public final ConcurrentHashMap f50017d;

    /* renamed from: e */
    public final AbstractC17170O f50018e;

    /* renamed from: f */
    public final C17175P f50019f;

    /* renamed from: g */
    public InterfaceC17121E0 f50020g;

    public C17175P(AbstractC17327t1 abstractC17327t1, Spliterator spliterator, AbstractC17170O abstractC17170O) {
        super(null);
        this.f50014a = abstractC17327t1;
        this.f50015b = spliterator;
        this.f50016c = AbstractC17245d.m56461e(spliterator.estimateSize());
        this.f50017d = new ConcurrentHashMap(Math.max(16, AbstractC17245d.f50145g << 1));
        this.f50018e = abstractC17170O;
        this.f50019f = null;
    }

    public C17175P(C17175P c17175p, Spliterator spliterator, C17175P c17175p2) {
        super(c17175p);
        this.f50014a = c17175p.f50014a;
        this.f50015b = spliterator;
        this.f50016c = c17175p.f50016c;
        this.f50017d = c17175p.f50017d;
        this.f50018e = c17175p.f50018e;
        this.f50019f = c17175p2;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator spliteratorTrySplit;
        Spliterator spliterator = this.f50015b;
        long j11 = this.f50016c;
        boolean z11 = false;
        C17175P c17175p = this;
        while (spliterator.estimateSize() > j11 && (spliteratorTrySplit = spliterator.trySplit()) != null) {
            C17175P c17175p2 = new C17175P(c17175p, spliteratorTrySplit, c17175p.f50019f);
            C17175P c17175p3 = new C17175P(c17175p, spliterator, c17175p2);
            c17175p.addToPendingCount(1);
            c17175p3.addToPendingCount(1);
            c17175p.f50017d.put(c17175p2, c17175p3);
            if (c17175p.f50019f != null) {
                c17175p2.addToPendingCount(1);
                if (c17175p.f50017d.replace(c17175p.f50019f, c17175p, c17175p2)) {
                    c17175p.addToPendingCount(-1);
                } else {
                    c17175p2.addToPendingCount(-1);
                }
            }
            if (z11) {
                spliterator = spliteratorTrySplit;
                c17175p = c17175p2;
                c17175p2 = c17175p3;
            } else {
                c17175p = c17175p3;
            }
            z11 = !z11;
            c17175p2.fork();
        }
        if (c17175p.getPendingCount() > 0) {
            C17295n c17295n = new C17295n(14);
            AbstractC17327t1 abstractC17327t1 = c17175p.f50014a;
            InterfaceC17341w0 interfaceC17341w0Mo56439A0 = abstractC17327t1.mo56439A0(abstractC17327t1.mo56455k0(spliterator), c17295n);
            c17175p.f50014a.mo56445E0(spliterator, interfaceC17341w0Mo56439A0);
            c17175p.f50020g = interfaceC17341w0Mo56439A0.build();
            c17175p.f50015b = null;
        }
        c17175p.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        InterfaceC17121E0 interfaceC17121E0 = this.f50020g;
        if (interfaceC17121E0 != null) {
            interfaceC17121E0.forEach(this.f50018e);
            this.f50020g = null;
        } else {
            Spliterator spliterator = this.f50015b;
            if (spliterator != null) {
                this.f50014a.mo56445E0(spliterator, this.f50018e);
                this.f50015b = null;
            }
        }
        C17175P c17175p = (C17175P) this.f50017d.remove(this);
        if (c17175p != null) {
            c17175p.tryComplete();
        }
    }
}
