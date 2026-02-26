package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: kotlinx.coroutines.internal.p */
/* loaded from: classes3.dex */
public final class C18419p {

    /* renamed from: e */
    public static final a f53632e = new a(null);

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53633f = AtomicReferenceFieldUpdater.newUpdater(C18419p.class, Object.class, "_next$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f53634g = AtomicLongFieldUpdater.newUpdater(C18419p.class, "_state$volatile");

    /* renamed from: h */
    public static final C18394c0 f53635h = new C18394c0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a */
    public final int f53636a;

    /* renamed from: b */
    public final boolean f53637b;

    /* renamed from: c */
    public final int f53638c;

    /* renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f53639d;

    /* renamed from: kotlinx.coroutines.internal.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m59090a(long j11) {
            return (j11 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* renamed from: b */
        public final long m59091b(long j11, int i11) {
            return m59093d(j11, 1073741823L) | i11;
        }

        /* renamed from: c */
        public final long m59092c(long j11, int i11) {
            return m59093d(j11, 1152921503533105152L) | (i11 << 30);
        }

        /* renamed from: d */
        public final long m59093d(long j11, long j12) {
            return j11 & (~j12);
        }

        public a() {
        }
    }

    /* renamed from: kotlinx.coroutines.internal.p$b */
    public static final class b {

        /* renamed from: a */
        public final int f53640a;

        public b(int i11) {
            this.f53640a = i11;
        }
    }

    public C18419p(int i11, boolean z11) {
        this.f53636a = i11;
        this.f53637b = z11;
        int i12 = i11 - 1;
        this.f53638c = i12;
        this.f53639d = new AtomicReferenceArray(i11);
        if (i12 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i11 & i12) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        return 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m59078a(java.lang.Object r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = m59077i()
        L4:
            long r3 = r0.get(r12)
            r1 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r1 = r1 & r3
            r7 = 0
            int r5 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r5 == 0) goto L18
            kotlinx.coroutines.internal.p$a r13 = kotlinx.coroutines.internal.C18419p.f53632e
            int r13 = r13.m59090a(r3)
            return r13
        L18:
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            int r2 = (int) r1
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r3
            r1 = 30
            long r5 = r5 >> r1
            int r9 = (int) r5
            int r10 = r12.f53638c
            int r1 = r9 + 2
            r1 = r1 & r10
            r5 = r2 & r10
            r6 = 1
            if (r1 != r5) goto L32
            return r6
        L32:
            boolean r1 = r12.f53637b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r1 != 0) goto L53
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r12.m59083f()
            r11 = r9 & r10
            java.lang.Object r1 = r1.get(r11)
            if (r1 == 0) goto L53
            int r1 = r12.f53636a
            r3 = 1024(0x400, float:1.435E-42)
            if (r1 < r3) goto L52
            int r9 = r9 - r2
            r2 = r9 & r5
            int r1 = r1 >> 1
            if (r2 <= r1) goto L4
        L52:
            return r6
        L53:
            int r1 = r9 + 1
            r1 = r1 & r5
            r2 = r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = m59077i()
            kotlinx.coroutines.internal.p$a r5 = kotlinx.coroutines.internal.C18419p.f53632e
            long r5 = r5.m59092c(r3, r2)
            r2 = r12
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L4
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.m59083f()
            r1 = r9 & r10
            r0.set(r1, r13)
            r0 = r12
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = m59077i()
            long r1 = r1.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r3 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r3 == 0) goto L8b
            kotlinx.coroutines.internal.p r0 = r0.m59087l()
            kotlinx.coroutines.internal.p r0 = r0.m59082e(r9, r13)
            if (r0 != 0) goto L72
        L8b:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.C18419p.m59078a(java.lang.Object):int");
    }

    /* renamed from: b */
    public final C18419p m59079b(long j11) {
        C18419p c18419p = new C18419p(this.f53636a * 2, this.f53637b);
        int i11 = (int) (1073741823 & j11);
        int i12 = (int) ((1152921503533105152L & j11) >> 30);
        while (true) {
            int i13 = this.f53638c;
            if ((i11 & i13) == (i13 & i12)) {
                f53634g.set(c18419p, f53632e.m59093d(j11, 1152921504606846976L));
                return c18419p;
            }
            Object bVar = m59083f().get(this.f53638c & i11);
            if (bVar == null) {
                bVar = new b(i11);
            }
            c18419p.m59083f().set(c18419p.f53638c & i11, bVar);
            i11++;
        }
    }

    /* renamed from: c */
    public final C18419p m59080c(long j11) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53633f;
        while (true) {
            C18419p c18419p = (C18419p) atomicReferenceFieldUpdater.get(this);
            if (c18419p != null) {
                return c18419p;
            }
            AbstractC1425a.m5639a(f53633f, this, null, m59079b(j11));
        }
    }

    /* renamed from: d */
    public final boolean m59081d() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53634g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j11) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, 2305843009213693952L | j11));
        return true;
    }

    /* renamed from: e */
    public final C18419p m59082e(int i11, Object obj) {
        Object obj2 = m59083f().get(this.f53638c & i11);
        if (!(obj2 instanceof b) || ((b) obj2).f53640a != i11) {
            return null;
        }
        m59083f().set(i11 & this.f53638c, obj);
        return this;
    }

    /* renamed from: f */
    public final /* synthetic */ AtomicReferenceArray m59083f() {
        return this.f53639d;
    }

    /* renamed from: g */
    public final int m59084g() {
        long j11 = f53634g.get(this);
        return 1073741823 & (((int) ((j11 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j11)));
    }

    /* renamed from: j */
    public final boolean m59085j() {
        long j11 = f53634g.get(this);
        return ((int) (1073741823 & j11)) == ((int) ((j11 & 1152921503533105152L) >> 30));
    }

    /* renamed from: k */
    public final long m59086k() {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53634g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if ((j11 & 1152921504606846976L) != 0) {
                return j11;
            }
            j12 = 1152921504606846976L | j11;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, j12));
        return j12;
    }

    /* renamed from: l */
    public final C18419p m59087l() {
        return m59080c(m59086k());
    }

    /* renamed from: m */
    public final Object m59088m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53634g;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j11) != 0) {
                return f53635h;
            }
            int i11 = (int) (1073741823 & j11);
            int i12 = (int) ((1152921503533105152L & j11) >> 30);
            int i13 = this.f53638c;
            if ((i12 & i13) == (i13 & i11)) {
                return null;
            }
            Object obj = m59083f().get(this.f53638c & i11);
            if (obj == null) {
                if (this.f53637b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i14 = (i11 + 1) & 1073741823;
                if (f53634g.compareAndSet(this, j11, f53632e.m59091b(j11, i14))) {
                    m59083f().set(this.f53638c & i11, null);
                    return obj;
                }
                if (this.f53637b) {
                    C18419p c18419pM59089n = this;
                    do {
                        c18419pM59089n = c18419pM59089n.m59089n(i11, i14);
                    } while (c18419pM59089n != null);
                    return obj;
                }
            }
        }
    }

    /* renamed from: n */
    public final C18419p m59089n(int i11, int i12) {
        long j11;
        int i13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53634g;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            i13 = (int) (1073741823 & j11);
            if ((1152921504606846976L & j11) != 0) {
                return m59087l();
            }
        } while (!f53634g.compareAndSet(this, j11, f53632e.m59091b(j11, i12)));
        m59083f().set(this.f53638c & i13, null);
        return null;
    }
}
