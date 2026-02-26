package p532qu;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
import p532qu.AbstractC20524f;

/* renamed from: qu.d */
/* loaded from: classes.dex */
public class C20522d extends AbstractC20524f {

    /* renamed from: qu.d$a */
    public static class a {

        /* renamed from: c */
        public static final a f60314c = new a(-1, true);

        /* renamed from: d */
        public static final a f60315d = new a(0, true);

        /* renamed from: e */
        public static final a f60316e = new a(1, false);

        /* renamed from: a */
        public final int f60317a;

        /* renamed from: b */
        public final boolean f60318b;

        public a(int i11, boolean z11) {
            this.f60317a = i11;
            this.f60318b = z11;
        }
    }

    /* renamed from: qu.d$b */
    public static class b implements AbstractC20524f.e, Comparable {

        /* renamed from: e */
        public static final AtomicLong f60319e = new AtomicLong(0);

        /* renamed from: a */
        public final AbstractC20524f.a f60320a;

        /* renamed from: b */
        public final int f60321b;

        /* renamed from: c */
        public final boolean f60322c;

        /* renamed from: d */
        public final long f60323d = f60319e.getAndIncrement();

        public b(AbstractC20524f.a aVar, int i11, boolean z11) {
            this.f60320a = aVar;
            this.f60321b = i11;
            this.f60322c = z11;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            return this.f60320a.mo552a(bVar);
        }

        @Override // p532qu.AbstractC20524f.e
        /* renamed from: b */
        public int mo64239b() {
            AbstractC20524f.a aVar = this.f60320a;
            if (aVar instanceof AbstractC20524f.e) {
                return ((AbstractC20524f.e) aVar).mo64239b();
            }
            return 1;
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int i11 = this.f60321b;
            int i12 = bVar.f60321b;
            if (i11 > i12) {
                return -1;
            }
            if (i11 < i12) {
                return 1;
            }
            return m65572e(bVar);
        }

        /* renamed from: e */
        public final int m65572e(b bVar) {
            long j11 = this.f60323d;
            long j12 = bVar.f60323d;
            int i11 = j11 < j12 ? -1 : j11 > j12 ? 1 : 0;
            return this.f60322c ? i11 : -i11;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20522d() {
        int i11 = AbstractC20524f.f60326d;
        this("priority-thread-pool", i11 + 1, i11 + 1);
    }

    @Override // p532qu.AbstractC20524f
    /* renamed from: b */
    public InterfaceC20519a mo65567b(AbstractC20524f.a aVar, InterfaceC20520b interfaceC20520b, boolean z11) {
        return m65570e(aVar, interfaceC20520b, a.f60315d, z11);
    }

    /* renamed from: c */
    public InterfaceC20519a m65568c(AbstractC20524f.a aVar) {
        return m65569d(aVar, null, null);
    }

    /* renamed from: d */
    public InterfaceC20519a m65569d(AbstractC20524f.a aVar, InterfaceC20520b interfaceC20520b, a aVar2) {
        return m65570e(aVar, interfaceC20520b, aVar2, false);
    }

    /* renamed from: e */
    public InterfaceC20519a m65570e(AbstractC20524f.a aVar, InterfaceC20520b interfaceC20520b, a aVar2, boolean z11) {
        if (aVar2 == null) {
            aVar2 = a.f60315d;
        }
        return super.mo65567b(new b(aVar, aVar2.f60317a, aVar2.f60318b), interfaceC20520b, z11);
    }

    public C20522d(String str, int i11, int i12) {
        super(str, i11, i12, new PriorityBlockingQueue());
    }
}
