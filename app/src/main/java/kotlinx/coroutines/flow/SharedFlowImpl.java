package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18459q;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractC18319a;
import kotlinx.coroutines.flow.internal.AbstractC18320b;
import kotlinx.coroutines.flow.internal.AbstractC18321c;
import kotlinx.coroutines.flow.internal.InterfaceC18327i;
import kotlinx.coroutines.internal.C18394c0;

/* loaded from: classes3.dex */
public class SharedFlowImpl extends AbstractC18319a implements InterfaceC18367v0, InterfaceC18285a, InterfaceC18327i {

    /* renamed from: e */
    public final int f53484e;

    /* renamed from: f */
    public final int f53485f;

    /* renamed from: g */
    public final BufferOverflow f53486g;

    /* renamed from: h */
    public Object[] f53487h;

    /* renamed from: i */
    public long f53488i;

    /* renamed from: j */
    public long f53489j;

    /* renamed from: k */
    public int f53490k;

    /* renamed from: l */
    public int f53491l;

    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$a */
    public static final class C18282a implements InterfaceC18193b1 {

        /* renamed from: a */
        public final SharedFlowImpl f53492a;

        /* renamed from: b */
        public long f53493b;

        /* renamed from: c */
        public final Object f53494c;

        /* renamed from: d */
        public final Continuation f53495d;

        public C18282a(SharedFlowImpl sharedFlowImpl, long j11, Object obj, Continuation continuation) {
            this.f53492a = sharedFlowImpl;
            this.f53493b = j11;
            this.f53494c = obj;
            this.f53495d = continuation;
        }

        @Override // kotlinx.coroutines.InterfaceC18193b1
        /* renamed from: a */
        public void mo8036a() {
            this.f53492a.m58750z(this);
        }
    }

    /* renamed from: kotlinx.coroutines.flow.SharedFlowImpl$b */
    /* loaded from: classes6.dex */
    public /* synthetic */ class C18283b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f53496a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f53496a = iArr;
        }
    }

    public SharedFlowImpl(int i11, int i12, BufferOverflow bufferOverflow) {
        this.f53484e = i11;
        this.f53485f = i12;
        this.f53486g = bufferOverflow;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ab, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        kotlinx.coroutines.AbstractC18520x1.m59423j(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        r0.L$0 = r5;
        r0.L$1 = r2;
        r0.L$2 = r9;
        r0.L$3 = r8;
        r0.label = 3;
        r5 = r5;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r2.emit(r10, r0) != r1) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab A[EDGE_INSN: B:52:0x00ab->B:37:0x00ab BREAK  A[LOOP:0: B:32:0x0092->B:55:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlinx.coroutines.flow.internal.a] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, kotlinx.coroutines.flow.SharedFlowImpl] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.e] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlinx.coroutines.flow.c1] */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.coroutines.flow.c1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m58709B(kotlinx.coroutines.flow.SharedFlowImpl r8, kotlinx.coroutines.flow.InterfaceC18297e r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.m58709B(kotlinx.coroutines.flow.SharedFlowImpl, kotlinx.coroutines.flow.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: G */
    public static /* synthetic */ Object m58710G(SharedFlowImpl sharedFlowImpl, Object obj, Continuation continuation) throws Throwable {
        if (sharedFlowImpl.mo58744b(obj)) {
            return Unit.INSTANCE;
        }
        Object objM58726H = sharedFlowImpl.m58726H(obj, continuation);
        return objM58726H == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58726H : Unit.INSTANCE;
    }

    /* renamed from: A */
    public final void m58721A() {
        if (this.f53485f != 0 || this.f53491l > 1) {
            Object[] objArr = this.f53487h;
            Intrinsics.checkNotNull(objArr);
            while (this.f53491l > 0 && AbstractC18290b1.m58768f(objArr, (m58730L() + m58735Q()) - 1) == AbstractC18290b1.f53504a) {
                this.f53491l--;
                AbstractC18290b1.m58769g(objArr, m58730L() + m58735Q(), null);
            }
        }
    }

    /* renamed from: C */
    public final void m58722C(long j11) {
        AbstractC18321c[] abstractC18321cArr;
        if (this.f53551b != 0 && (abstractC18321cArr = this.f53550a) != null) {
            for (AbstractC18321c abstractC18321c : abstractC18321cArr) {
                if (abstractC18321c != null) {
                    C18293c1 c18293c1 = (C18293c1) abstractC18321c;
                    long j12 = c18293c1.f53506a;
                    if (j12 >= 0 && j12 < j11) {
                        c18293c1.f53506a = j11;
                    }
                }
            }
        }
        this.f53489j = j11;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC18319a
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public C18293c1 mo58747j() {
        return new C18293c1();
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC18319a
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C18293c1[] mo58748k(int i11) {
        return new C18293c1[i11];
    }

    /* renamed from: F */
    public final void m58725F() {
        Object[] objArr = this.f53487h;
        Intrinsics.checkNotNull(objArr);
        AbstractC18290b1.m58769g(objArr, m58730L(), null);
        this.f53490k--;
        long jM58730L = m58730L() + 1;
        if (this.f53488i < jM58730L) {
            this.f53488i = jM58730L;
        }
        if (this.f53489j < jM58730L) {
            m58722C(jM58730L);
        }
    }

    /* renamed from: H */
    public final Object m58726H(Object obj, Continuation continuation) throws Throwable {
        Throwable th2;
        Continuation[] continuationArrM58728J;
        C18282a c18282a;
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        Continuation[] continuationArrM58728J2 = AbstractC18320b.f53554a;
        synchronized (this) {
            try {
                if (m58737S(obj)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        c18451o.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
                        continuationArrM58728J = m58728J(continuationArrM58728J2);
                        c18282a = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    try {
                        c18282a = new C18282a(this, m58730L() + m58735Q(), obj, c18451o);
                        m58727I(c18282a);
                        this.f53491l++;
                        if (this.f53485f == 0) {
                            continuationArrM58728J2 = m58728J(continuationArrM58728J2);
                        }
                        continuationArrM58728J = continuationArrM58728J2;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                }
                if (c18282a != null) {
                    AbstractC18459q.m59198a(c18451o, c18282a);
                }
                for (Continuation continuation2 : continuationArrM58728J) {
                    if (continuation2 != null) {
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation2.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
                    }
                }
                Object objM59153B = c18451o.m59153B();
                if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* renamed from: I */
    public final void m58727I(Object obj) {
        int iM58735Q = m58735Q();
        Object[] objArrM58736R = this.f53487h;
        if (objArrM58736R == null) {
            objArrM58736R = m58736R(null, 0, 2);
        } else if (iM58735Q >= objArrM58736R.length) {
            objArrM58736R = m58736R(objArrM58736R, iM58735Q, objArrM58736R.length * 2);
        }
        AbstractC18290b1.m58769g(objArrM58736R, m58730L() + iM58735Q, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: J */
    public final Continuation[] m58728J(Continuation[] continuationArr) {
        AbstractC18321c[] abstractC18321cArr;
        C18293c1 c18293c1;
        Continuation continuation;
        int length = continuationArr.length;
        if (this.f53551b != 0 && (abstractC18321cArr = this.f53550a) != null) {
            int length2 = abstractC18321cArr.length;
            int i11 = 0;
            continuationArr = continuationArr;
            while (i11 < length2) {
                AbstractC18321c abstractC18321c = abstractC18321cArr[i11];
                if (abstractC18321c != null && (continuation = (c18293c1 = (C18293c1) abstractC18321c).f53507b) != null && m58739U(c18293c1) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(CopyOf, "copyOf(...)");
                        continuationArr = CopyOf;
                    }
                    continuationArr[length] = continuation;
                    c18293c1.f53507b = null;
                    length++;
                }
                i11++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    /* renamed from: K */
    public final long m58729K() {
        return m58730L() + this.f53490k;
    }

    /* renamed from: L */
    public final long m58730L() {
        return Math.min(this.f53489j, this.f53488i);
    }

    /* renamed from: M */
    public final Object m58731M() {
        Object[] objArr = this.f53487h;
        Intrinsics.checkNotNull(objArr);
        return AbstractC18290b1.m58768f(objArr, (this.f53488i + m58734P()) - 1);
    }

    /* renamed from: N */
    public final Object m58732N(long j11) {
        Object[] objArr = this.f53487h;
        Intrinsics.checkNotNull(objArr);
        Object objM58768f = AbstractC18290b1.m58768f(objArr, j11);
        return objM58768f instanceof C18282a ? ((C18282a) objM58768f).f53494c : objM58768f;
    }

    /* renamed from: O */
    public final long m58733O() {
        return m58730L() + this.f53490k + this.f53491l;
    }

    /* renamed from: P */
    public final int m58734P() {
        return (int) ((m58730L() + this.f53490k) - this.f53488i);
    }

    /* renamed from: Q */
    public final int m58735Q() {
        return this.f53490k + this.f53491l;
    }

    /* renamed from: R */
    public final Object[] m58736R(Object[] objArr, int i11, int i12) {
        if (i12 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i12];
        this.f53487h = objArr2;
        if (objArr != null) {
            long jM58730L = m58730L();
            for (int i13 = 0; i13 < i11; i13++) {
                long j11 = i13 + jM58730L;
                AbstractC18290b1.m58769g(objArr2, j11, AbstractC18290b1.m58768f(objArr, j11));
            }
        }
        return objArr2;
    }

    /* renamed from: S */
    public final boolean m58737S(Object obj) {
        if (m58866m() == 0) {
            return m58738T(obj);
        }
        if (this.f53490k >= this.f53485f && this.f53489j <= this.f53488i) {
            int i11 = C18283b.f53496a[this.f53486g.ordinal()];
            if (i11 == 1) {
                return false;
            }
            if (i11 == 2) {
                return true;
            }
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        m58727I(obj);
        int i12 = this.f53490k + 1;
        this.f53490k = i12;
        if (i12 > this.f53485f) {
            m58725F();
        }
        if (m58734P() > this.f53484e) {
            m58741W(this.f53488i + 1, this.f53489j, m58729K(), m58733O());
        }
        return true;
    }

    /* renamed from: T */
    public final boolean m58738T(Object obj) {
        if (this.f53484e == 0) {
            return true;
        }
        m58727I(obj);
        int i11 = this.f53490k + 1;
        this.f53490k = i11;
        if (i11 > this.f53484e) {
            m58725F();
        }
        this.f53489j = m58730L() + this.f53490k;
        return true;
    }

    /* renamed from: U */
    public final long m58739U(C18293c1 c18293c1) {
        long j11 = c18293c1.f53506a;
        if (j11 >= m58729K() && (this.f53485f > 0 || j11 > m58730L() || this.f53491l == 0)) {
            return -1L;
        }
        return j11;
    }

    /* renamed from: V */
    public final Object m58740V(C18293c1 c18293c1) {
        Object obj;
        Continuation[] continuationArrM58742X = AbstractC18320b.f53554a;
        synchronized (this) {
            try {
                long jM58739U = m58739U(c18293c1);
                if (jM58739U < 0) {
                    obj = AbstractC18290b1.f53504a;
                } else {
                    long j11 = c18293c1.f53506a;
                    Object objM58732N = m58732N(jM58739U);
                    c18293c1.f53506a = jM58739U + 1;
                    continuationArrM58742X = m58742X(j11);
                    obj = objM58732N;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrM58742X) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
            }
        }
        return obj;
    }

    /* renamed from: W */
    public final void m58741W(long j11, long j12, long j13, long j14) {
        long jMin = Math.min(j12, j11);
        for (long jM58730L = m58730L(); jM58730L < jMin; jM58730L++) {
            Object[] objArr = this.f53487h;
            Intrinsics.checkNotNull(objArr);
            AbstractC18290b1.m58769g(objArr, jM58730L, null);
        }
        this.f53488i = j11;
        this.f53489j = j12;
        this.f53490k = (int) (j13 - jMin);
        this.f53491l = (int) (j14 - j13);
    }

    /* renamed from: X */
    public final Continuation[] m58742X(long j11) {
        long j12;
        long j13;
        long j14;
        AbstractC18321c[] abstractC18321cArr;
        if (j11 > this.f53489j) {
            return AbstractC18320b.f53554a;
        }
        long jM58730L = m58730L();
        long j15 = this.f53490k + jM58730L;
        if (this.f53485f == 0 && this.f53491l > 0) {
            j15++;
        }
        if (this.f53551b != 0 && (abstractC18321cArr = this.f53550a) != null) {
            for (AbstractC18321c abstractC18321c : abstractC18321cArr) {
                if (abstractC18321c != null) {
                    long j16 = ((C18293c1) abstractC18321c).f53506a;
                    if (j16 >= 0 && j16 < j15) {
                        j15 = j16;
                    }
                }
            }
        }
        if (j15 <= this.f53489j) {
            return AbstractC18320b.f53554a;
        }
        long jM58729K = m58729K();
        int iMin = m58866m() > 0 ? Math.min(this.f53491l, this.f53485f - ((int) (jM58729K - j15))) : this.f53491l;
        Continuation[] continuationArr = AbstractC18320b.f53554a;
        long j17 = this.f53491l + jM58729K;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.f53487h;
            Intrinsics.checkNotNull(objArr);
            j14 = 1;
            long j18 = jM58729K;
            int i11 = 0;
            while (true) {
                if (jM58729K >= j17) {
                    j12 = jM58730L;
                    j13 = j15;
                    jM58729K = j18;
                    break;
                }
                Object objM58768f = AbstractC18290b1.m58768f(objArr, jM58729K);
                j12 = jM58730L;
                C18394c0 c18394c0 = AbstractC18290b1.f53504a;
                if (objM58768f != c18394c0) {
                    Intrinsics.checkNotNull(objM58768f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    C18282a c18282a = (C18282a) objM58768f;
                    int i12 = i11 + 1;
                    j13 = j15;
                    continuationArr[i11] = c18282a.f53495d;
                    AbstractC18290b1.m58769g(objArr, jM58729K, c18394c0);
                    AbstractC18290b1.m58769g(objArr, j18, c18282a.f53494c);
                    long j19 = j18 + 1;
                    if (i12 >= iMin) {
                        jM58729K = j19;
                        break;
                    }
                    i11 = i12;
                    j18 = j19;
                } else {
                    j13 = j15;
                }
                jM58729K++;
                jM58730L = j12;
                j15 = j13;
            }
        } else {
            j12 = jM58730L;
            j13 = j15;
            j14 = 1;
        }
        Continuation[] continuationArr2 = continuationArr;
        int i13 = (int) (jM58729K - j12);
        long j21 = m58866m() == 0 ? jM58729K : j13;
        long jMax = Math.max(this.f53488i, jM58729K - Math.min(this.f53484e, i13));
        if (this.f53485f == 0 && jMax < j17) {
            Object[] objArr2 = this.f53487h;
            Intrinsics.checkNotNull(objArr2);
            if (Intrinsics.areEqual(AbstractC18290b1.m58768f(objArr2, jMax), AbstractC18290b1.f53504a)) {
                jM58729K += j14;
                jMax += j14;
            }
        }
        m58741W(jMax, j21, jM58729K, j17);
        m58721A();
        return !(continuationArr2.length == 0) ? m58728J(continuationArr2) : continuationArr2;
    }

    /* renamed from: Y */
    public final long m58743Y() {
        long j11 = this.f53488i;
        if (j11 < this.f53489j) {
            this.f53489j = j11;
        }
        return j11;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18287a1, kotlinx.coroutines.flow.InterfaceC18294d
    /* renamed from: a */
    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
        return m58709B(this, interfaceC18297e, continuation);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18367v0
    /* renamed from: b */
    public boolean mo58744b(Object obj) {
        int i11;
        boolean z11;
        Continuation[] continuationArrM58728J = AbstractC18320b.f53554a;
        synchronized (this) {
            if (m58737S(obj)) {
                continuationArrM58728J = m58728J(continuationArrM58728J);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        for (Continuation continuation : continuationArrM58728J) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
            }
        }
        return z11;
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC18327i
    /* renamed from: d */
    public InterfaceC18294d mo58745d(CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow) {
        return AbstractC18290b1.m58767e(this, coroutineContext, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18367v0, kotlinx.coroutines.flow.InterfaceC18297e
    public Object emit(Object obj, Continuation continuation) {
        return m58710G(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC18367v0
    /* renamed from: f */
    public void mo58746f() throws Throwable {
        synchronized (this) {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                m58741W(m58729K(), this.f53489j, m58729K(), m58733O());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    /* renamed from: y */
    public final Object m58749y(C18293c1 c18293c1, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        synchronized (this) {
            try {
                if (m58739U(c18293c1) < 0) {
                    c18293c1.f53507b = c18451o;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    c18451o.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    /* renamed from: z */
    public final void m58750z(C18282a c18282a) {
        synchronized (this) {
            if (c18282a.f53493b < m58730L()) {
                return;
            }
            Object[] objArr = this.f53487h;
            Intrinsics.checkNotNull(objArr);
            if (AbstractC18290b1.m58768f(objArr, c18282a.f53493b) != c18282a) {
                return;
            }
            AbstractC18290b1.m58769g(objArr, c18282a.f53493b, AbstractC18290b1.f53504a);
            m58721A();
            Unit unit = Unit.INSTANCE;
        }
    }
}
