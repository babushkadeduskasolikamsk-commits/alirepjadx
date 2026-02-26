package kotlinx.coroutines.channels;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.time.DurationKt;
import kotlinx.coroutines.AbstractC18459q;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18190a3;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.internal.AbstractC18390a0;
import kotlinx.coroutines.internal.AbstractC18391b;
import kotlinx.coroutines.internal.AbstractC18392b0;
import kotlinx.coroutines.internal.AbstractC18393c;
import kotlinx.coroutines.internal.AbstractC18407j;
import kotlinx.coroutines.internal.AbstractC18426v;
import kotlinx.coroutines.internal.AbstractC18430z;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.C18483h;
import kotlinx.coroutines.selects.InterfaceC18482g;
import kotlinx.coroutines.selects.InterfaceC18485j;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import p252h.AbstractC14982b;

/* loaded from: classes3.dex */
public class BufferedChannel implements InterfaceC18210g {

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f53317d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f53318e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f53319f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f53320g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53321h = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53322i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53323j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53324k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");

    /* renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53325l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a */
    public final int f53326a;

    /* renamed from: b */
    public final Function1 f53327b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* renamed from: c */
    public final Function3 f53328c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* renamed from: kotlinx.coroutines.channels.BufferedChannel$a */
    /* loaded from: classes6.dex */
    public final class C18201a implements ChannelIterator, InterfaceC18190a3 {

        /* renamed from: a */
        public Object f53329a = BufferedChannelKt.f53347p;

        /* renamed from: b */
        public C18451o f53330b;

        public C18201a() {
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        /* renamed from: a */
        public Object mo58464a(Continuation continuation) throws Throwable {
            C18214k c18214kM58427f0;
            boolean zM58466g = true;
            if (this.f53329a == BufferedChannelKt.f53347p || this.f53329a == BufferedChannelKt.m58498z()) {
                BufferedChannel bufferedChannel = BufferedChannel.this;
                C18214k c18214k = (C18214k) BufferedChannel.m58365o0().get(bufferedChannel);
                while (!bufferedChannel.m58382C0()) {
                    long andIncrement = BufferedChannel.m58367p0().getAndIncrement(bufferedChannel);
                    int i11 = BufferedChannelKt.f53333b;
                    long j11 = andIncrement / i11;
                    int i12 = (int) (andIncrement % i11);
                    if (c18214k.f53653c != j11) {
                        c18214kM58427f0 = bufferedChannel.m58427f0(j11, c18214k);
                        if (c18214kM58427f0 == null) {
                            continue;
                        }
                    } else {
                        c18214kM58427f0 = c18214k;
                    }
                    Object objM58456x1 = bufferedChannel.m58456x1(c18214kM58427f0, i12, andIncrement, null);
                    if (objM58456x1 == BufferedChannelKt.f53344m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM58456x1 == BufferedChannelKt.f53346o) {
                        if (andIncrement < bufferedChannel.m58449u0()) {
                            c18214kM58427f0.m58985b();
                        }
                        c18214k = c18214kM58427f0;
                    } else {
                        if (objM58456x1 == BufferedChannelKt.f53345n) {
                            return m58465f(c18214kM58427f0, i12, andIncrement, continuation);
                        }
                        c18214kM58427f0.m58985b();
                        this.f53329a = objM58456x1;
                    }
                }
                zM58466g = m58466g();
            }
            return Boxing.boxBoolean(zM58466g);
        }

        @Override // kotlinx.coroutines.InterfaceC18190a3
        /* renamed from: b */
        public void mo58320b(AbstractC18430z abstractC18430z, int i11) {
            C18451o c18451o = this.f53330b;
            if (c18451o != null) {
                c18451o.mo58320b(abstractC18430z, i11);
            }
        }

        /* renamed from: f */
        public final Object m58465f(C18214k c18214k, int i11, long j11, Continuation continuation) throws Throwable {
            Boolean boolBoxBoolean;
            Function1 function1;
            C18214k c18214kM58427f0;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            C18451o c18451oM59199b = AbstractC18459q.m59199b(IntrinsicsKt.intercepted(continuation));
            try {
                this.f53330b = c18451oM59199b;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                Object objM58456x1 = bufferedChannel.m58456x1(c18214k, i11, j11, this);
                if (objM58456x1 == BufferedChannelKt.f53344m) {
                    bufferedChannel.m58414Z0(this, c18214k, i11);
                } else {
                    Function3 function3M58398Q = null;
                    if (objM58456x1 == BufferedChannelKt.f53346o) {
                        if (j11 < bufferedChannel.m58449u0()) {
                            c18214k.m58985b();
                        }
                        C18214k c18214k2 = (C18214k) BufferedChannel.m58365o0().get(bufferedChannel);
                        while (true) {
                            if (bufferedChannel.m58382C0()) {
                                m58467h();
                                break;
                            }
                            long andIncrement = BufferedChannel.m58367p0().getAndIncrement(bufferedChannel);
                            int i12 = BufferedChannelKt.f53333b;
                            long j12 = andIncrement / i12;
                            int i13 = (int) (andIncrement % i12);
                            if (c18214k2.f53653c != j12) {
                                c18214kM58427f0 = bufferedChannel.m58427f0(j12, c18214k2);
                                if (c18214kM58427f0 == null) {
                                }
                            } else {
                                c18214kM58427f0 = c18214k2;
                            }
                            objM58456x1 = bufferedChannel.m58456x1(c18214kM58427f0, i13, andIncrement, this);
                            if (objM58456x1 == BufferedChannelKt.f53344m) {
                                bufferedChannel.m58414Z0(this, c18214kM58427f0, i13);
                                break;
                            }
                            if (objM58456x1 == BufferedChannelKt.f53346o) {
                                if (andIncrement < bufferedChannel.m58449u0()) {
                                    c18214kM58427f0.m58985b();
                                }
                                c18214k2 = c18214kM58427f0;
                            } else {
                                if (objM58456x1 == BufferedChannelKt.f53345n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c18214kM58427f0.m58985b();
                                this.f53329a = objM58456x1;
                                this.f53330b = null;
                                boolBoxBoolean = Boxing.boxBoolean(true);
                                function1 = bufferedChannel.f53327b;
                                if (function1 != null) {
                                }
                            }
                        }
                        c18451oM59199b.mo59134w(boolBoxBoolean, function3M58398Q);
                    } else {
                        c18214k.m58985b();
                        this.f53329a = objM58456x1;
                        this.f53330b = null;
                        boolBoxBoolean = Boxing.boxBoolean(true);
                        function1 = bufferedChannel.f53327b;
                        if (function1 != null) {
                            function3M58398Q = bufferedChannel.m58398Q(function1, objM58456x1);
                        }
                        c18451oM59199b.mo59134w(boolBoxBoolean, function3M58398Q);
                    }
                }
                Object objM59153B = c18451oM59199b.m59153B();
                if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return objM59153B;
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                c18451oM59199b.m59163Q();
                throw th4;
            }
        }

        /* renamed from: g */
        public final boolean m58466g() throws Throwable {
            this.f53329a = BufferedChannelKt.m58498z();
            Throwable thM58433k0 = BufferedChannel.this.m58433k0();
            if (thM58433k0 == null) {
                return false;
            }
            throw AbstractC18392b0.m58981a(thM58433k0);
        }

        /* renamed from: h */
        public final void m58467h() {
            C18451o c18451o = this.f53330b;
            Intrinsics.checkNotNull(c18451o);
            this.f53330b = null;
            this.f53329a = BufferedChannelKt.m58498z();
            Throwable thM58433k0 = BufferedChannel.this.m58433k0();
            if (thM58433k0 == null) {
                Result.Companion companion = Result.INSTANCE;
                c18451o.resumeWith(Result.m74317constructorimpl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                c18451o.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(thM58433k0)));
            }
        }

        /* renamed from: i */
        public final boolean m58468i(Object obj) {
            C18451o c18451o = this.f53330b;
            Intrinsics.checkNotNull(c18451o);
            this.f53330b = null;
            this.f53329a = obj;
            Boolean bool = Boolean.TRUE;
            BufferedChannel bufferedChannel = BufferedChannel.this;
            Function1 function1 = bufferedChannel.f53327b;
            return BufferedChannelKt.m58471B(c18451o, bool, function1 != null ? bufferedChannel.m58398Q(function1, obj) : null);
        }

        /* renamed from: j */
        public final void m58469j() {
            C18451o c18451o = this.f53330b;
            Intrinsics.checkNotNull(c18451o);
            this.f53330b = null;
            this.f53329a = BufferedChannelKt.m58498z();
            Throwable thM58433k0 = BufferedChannel.this.m58433k0();
            if (thM58433k0 == null) {
                Result.Companion companion = Result.INSTANCE;
                c18451o.resumeWith(Result.m74317constructorimpl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                c18451o.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(thM58433k0)));
            }
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public Object next() throws Throwable {
            Object obj = this.f53329a;
            if (obj == BufferedChannelKt.f53347p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f53329a = BufferedChannelKt.f53347p;
            if (obj != BufferedChannelKt.m58498z()) {
                return obj;
            }
            throw AbstractC18392b0.m58981a(BufferedChannel.this.m58437n0());
        }
    }

    public BufferedChannel(int i11, Function1 function1) {
        this.f53326a = i11;
        this.f53327b = function1;
        if (i11 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i11 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.m58470A(i11);
        this.completedExpandBuffersAndPauseFlag$volatile = m58430i0();
        C18214k c18214k = new C18214k(0L, null, this, 3);
        this.sendSegment$volatile = c18214k;
        this.receiveSegment$volatile = c18214k;
        if (m58388G0()) {
            c18214k = BufferedChannelKt.f53332a;
            Intrinsics.checkNotNull(c18214k, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c18214k;
        this.f53328c = function1 != null ? new Function3() { // from class: kotlinx.coroutines.channels.d
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BufferedChannel.m58347X0(this.f53355a, (InterfaceC18485j) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = BufferedChannelKt.f53350s;
    }

    /* renamed from: S */
    public static final Unit m58346S(Function1 function1, Object obj, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        AbstractC18426v.m59102a(function1, obj, coroutineContext);
        return Unit.INSTANCE;
    }

    /* renamed from: X0 */
    public static final Function3 m58347X0(final BufferedChannel bufferedChannel, final InterfaceC18485j interfaceC18485j, Object obj, final Object obj2) {
        return new Function3() { // from class: kotlinx.coroutines.channels.f
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return BufferedChannel.m58348Y0(obj2, bufferedChannel, interfaceC18485j, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* renamed from: Y0 */
    public static final Unit m58348Y0(Object obj, BufferedChannel bufferedChannel, InterfaceC18485j interfaceC18485j, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        if (obj != BufferedChannelKt.m58498z()) {
            AbstractC18426v.m59102a(bufferedChannel.f53327b, obj, interfaceC18485j.getContext());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: f1 */
    public static /* synthetic */ Object m58350f1(BufferedChannel bufferedChannel, Continuation continuation) throws Throwable {
        C18214k c18214k;
        C18214k c18214k2 = (C18214k) m58365o0().get(bufferedChannel);
        while (!bufferedChannel.m58382C0()) {
            long andIncrement = m58367p0().getAndIncrement(bufferedChannel);
            int i11 = BufferedChannelKt.f53333b;
            long j11 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c18214k2.f53653c != j11) {
                C18214k c18214kM58427f0 = bufferedChannel.m58427f0(j11, c18214k2);
                if (c18214kM58427f0 == null) {
                    continue;
                } else {
                    c18214k = c18214kM58427f0;
                }
            } else {
                c18214k = c18214k2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object objM58456x1 = bufferedChannel2.m58456x1(c18214k, i12, andIncrement, null);
            if (objM58456x1 == BufferedChannelKt.f53344m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM58456x1 != BufferedChannelKt.f53346o) {
                if (objM58456x1 == BufferedChannelKt.f53345n) {
                    return bufferedChannel2.m58431i1(c18214k, i12, andIncrement, continuation);
                }
                c18214k.m58985b();
                return objM58456x1;
            }
            if (andIncrement < bufferedChannel2.m58449u0()) {
                c18214k.m58985b();
            }
            bufferedChannel = bufferedChannel2;
            c18214k2 = c18214k;
        }
        throw AbstractC18392b0.m58981a(bufferedChannel.m58437n0());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: g1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m58352g1(kotlinx.coroutines.channels.BufferedChannel r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            boolean r0 = r14 instanceof kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            if (r0 == 0) goto L14
            r0 = r14
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.channels.j r14 = (kotlinx.coroutines.channels.C18213j) r14
            java.lang.Object r13 = r14.m58556k()
            return r13
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = m58364o()
            java.lang.Object r14 = r14.get(r13)
            kotlinx.coroutines.channels.k r14 = (kotlinx.coroutines.channels.C18214k) r14
        L46:
            boolean r1 = r13.m58382C0()
            if (r1 == 0) goto L57
            kotlinx.coroutines.channels.j$b r14 = kotlinx.coroutines.channels.C18213j.f53365b
            java.lang.Throwable r13 = r13.m58433k0()
            java.lang.Object r13 = r14.m58557a(r13)
            return r13
        L57:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = m58366p()
            long r4 = r1.getAndIncrement(r13)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.f53333b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.f53653c
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L77
            kotlinx.coroutines.channels.k r1 = m58359l(r13, r7, r14)
            if (r1 != 0) goto L75
            goto L46
        L75:
            r8 = r1
            goto L78
        L77:
            r8 = r14
        L78:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = m58344O(r7, r8, r9, r10, r12)
            r1 = r7
            kotlinx.coroutines.internal.c0 r14 = kotlinx.coroutines.channels.BufferedChannelKt.m58490r()
            if (r13 == r14) goto Lb6
            kotlinx.coroutines.internal.c0 r14 = kotlinx.coroutines.channels.BufferedChannelKt.m58480h()
            if (r13 != r14) goto L9b
            long r13 = r1.m58449u0()
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 >= 0) goto L98
            r8.m58985b()
        L98:
            r13 = r1
            r14 = r8
            goto L46
        L9b:
            kotlinx.coroutines.internal.c0 r14 = kotlinx.coroutines.channels.BufferedChannelKt.m58491s()
            if (r13 != r14) goto Lac
            r6.label = r2
            r2 = r8
            java.lang.Object r13 = r1.m58429h1(r2, r3, r4, r6)
            if (r13 != r0) goto Lab
            return r0
        Lab:
            return r13
        Lac:
            r8.m58985b()
            kotlinx.coroutines.channels.j$b r14 = kotlinx.coroutines.channels.C18213j.f53365b
            java.lang.Object r13 = r14.m58559c(r13)
            return r13
        Lb6:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m58352g1(kotlinx.coroutines.channels.BufferedChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: o0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m58365o0() {
        return f53322i;
    }

    /* renamed from: p0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m58367p0() {
        return f53318e;
    }

    /* renamed from: p1 */
    public static /* synthetic */ Object m58368p1(BufferedChannel bufferedChannel, Object obj, Continuation continuation) {
        C18214k c18214k;
        C18214k c18214k2 = (C18214k) m58371s0().get(bufferedChannel);
        while (true) {
            long andIncrement = m58372t0().getAndIncrement(bufferedChannel);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zM58386E0 = bufferedChannel.m58386E0(andIncrement);
            int i11 = BufferedChannelKt.f53333b;
            long j12 = j11 / i11;
            int i12 = (int) (j11 % i11);
            if (c18214k2.f53653c != j12) {
                C18214k c18214kM58428g0 = bufferedChannel.m58428g0(j12, c18214k2);
                if (c18214kM58428g0 != null) {
                    c18214k = c18214kM58428g0;
                } else if (zM58386E0) {
                    Object objM58404T0 = bufferedChannel.m58404T0(obj, continuation);
                    if (objM58404T0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objM58404T0;
                    }
                }
            } else {
                c18214k = c18214k2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object obj2 = obj;
            int iM58460z1 = bufferedChannel2.m58460z1(c18214k, i12, obj2, j11, null, zM58386E0);
            if (iM58460z1 == 0) {
                c18214k.m58985b();
                break;
            }
            if (iM58460z1 == 1) {
                break;
            }
            if (iM58460z1 != 2) {
                if (iM58460z1 == 3) {
                    Object objM58441q1 = bufferedChannel2.m58441q1(c18214k, i12, obj2, j11, continuation);
                    if (objM58441q1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objM58441q1;
                    }
                } else if (iM58460z1 != 4) {
                    if (iM58460z1 == 5) {
                        c18214k.m58985b();
                    }
                    bufferedChannel = bufferedChannel2;
                    c18214k2 = c18214k;
                    obj = obj2;
                } else {
                    if (j11 < bufferedChannel2.m58440q0()) {
                        c18214k.m58985b();
                    }
                    Object objM58404T02 = bufferedChannel2.m58404T0(obj2, continuation);
                    if (objM58404T02 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objM58404T02;
                    }
                }
            } else if (zM58386E0) {
                c18214k.m59111t();
                Object objM58404T03 = bufferedChannel2.m58404T0(obj2, continuation);
                if (objM58404T03 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objM58404T03;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: s0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m58371s0() {
        return f53321h;
    }

    /* renamed from: t0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m58372t0() {
        return f53317d;
    }

    /* renamed from: y0 */
    public static /* synthetic */ void m58376y0(BufferedChannel bufferedChannel, long j11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i11 & 1) != 0) {
            j11 = 1;
        }
        bufferedChannel.m58455x0(j11);
    }

    /* renamed from: A0 */
    public final boolean m58377A0(C18214k c18214k, int i11, long j11) {
        Object objM58561B;
        do {
            objM58561B = c18214k.m58561B(i11);
            if (objM58561B != null && objM58561B != BufferedChannelKt.f53336e) {
                if (objM58561B == BufferedChannelKt.f53335d) {
                    return true;
                }
                if (objM58561B == BufferedChannelKt.f53341j || objM58561B == BufferedChannelKt.m58498z() || objM58561B == BufferedChannelKt.f53340i || objM58561B == BufferedChannelKt.f53339h) {
                    return false;
                }
                if (objM58561B == BufferedChannelKt.f53338g) {
                    return true;
                }
                return objM58561B != BufferedChannelKt.f53337f && j11 == m58440q0();
            }
        } while (!c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53339h));
        m58422d0();
        return false;
    }

    /* renamed from: A1 */
    public final int m58378A1(C18214k c18214k, int i11, Object obj, long j11, Object obj2, boolean z11) {
        while (true) {
            Object objM58561B = c18214k.m58561B(i11);
            if (objM58561B == null) {
                if (!m58405U(j11) || z11) {
                    if (z11) {
                        if (c18214k.m58569v(i11, null, BufferedChannelKt.f53341j)) {
                            c18214k.m58562C(i11, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c18214k.m58569v(i11, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c18214k.m58569v(i11, null, BufferedChannelKt.f53335d)) {
                    return 1;
                }
            } else {
                if (objM58561B != BufferedChannelKt.f53336e) {
                    if (objM58561B == BufferedChannelKt.f53342k) {
                        c18214k.m58570w(i11);
                        return 5;
                    }
                    if (objM58561B == BufferedChannelKt.f53339h) {
                        c18214k.m58570w(i11);
                        return 5;
                    }
                    if (objM58561B == BufferedChannelKt.m58498z()) {
                        c18214k.m58570w(i11);
                        m58418b0();
                        return 4;
                    }
                    c18214k.m58570w(i11);
                    if (objM58561B instanceof C18222s) {
                        objM58561B = ((C18222s) objM58561B).f53374a;
                    }
                    if (m58445s1(objM58561B, obj)) {
                        c18214k.m58565F(i11, BufferedChannelKt.f53340i);
                        m58408V0();
                        return 0;
                    }
                    if (c18214k.m58571x(i11, BufferedChannelKt.f53342k) != BufferedChannelKt.f53342k) {
                        c18214k.m58562C(i11, true);
                    }
                    return 5;
                }
                if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53335d)) {
                    return 1;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: B */
    public Object mo11151B(Object obj, Continuation continuation) {
        return m58368p1(this, obj, continuation);
    }

    /* renamed from: B0 */
    public final boolean m58379B0(long j11, boolean z11) {
        int i11 = (int) (j11 >> 60);
        if (i11 == 0 || i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            m58415a0(j11 & 1152921504606846975L);
            return (z11 && m58453w0()) ? false : true;
        }
        if (i11 == 3) {
            m58413Z(j11 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i11).toString());
    }

    /* renamed from: B1 */
    public final void m58380B1(long j11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53318e;
        while (true) {
            long j12 = atomicLongFieldUpdater.get(this);
            if (j12 >= j11) {
                return;
            }
            long j13 = j11;
            if (f53318e.compareAndSet(this, j12, j13)) {
                return;
            } else {
                j11 = j13;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: C */
    public boolean mo58381C() {
        return m58386E0(f53317d.get(this));
    }

    /* renamed from: C0 */
    public boolean m58382C0() {
        return m58384D0(f53317d.get(this));
    }

    /* renamed from: C1 */
    public final void m58383C1(long j11) {
        long j12;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53317d;
        do {
            j12 = atomicLongFieldUpdater.get(this);
            j13 = 1152921504606846975L & j12;
            if (j13 >= j11) {
                return;
            }
        } while (!f53317d.compareAndSet(this, j12, BufferedChannelKt.m58495w(j13, (int) (j12 >> 60))));
    }

    /* renamed from: D0 */
    public final boolean m58384D0(long j11) {
        return m58379B0(j11, true);
    }

    /* renamed from: D1 */
    public final void m58385D1(long j11) {
        BufferedChannel bufferedChannel = this;
        if (bufferedChannel.m58388G0()) {
            return;
        }
        while (bufferedChannel.m58430i0() <= j11) {
            bufferedChannel = this;
        }
        int i11 = BufferedChannelKt.f53334c;
        for (int i12 = 0; i12 < i11; i12++) {
            long jM58430i0 = bufferedChannel.m58430i0();
            if (jM58430i0 == (DurationKt.MAX_MILLIS & f53320g.get(bufferedChannel)) && jM58430i0 == bufferedChannel.m58430i0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53320g;
        while (true) {
            long j12 = atomicLongFieldUpdater.get(bufferedChannel);
            if (atomicLongFieldUpdater.compareAndSet(bufferedChannel, j12, BufferedChannelKt.m58494v(j12 & DurationKt.MAX_MILLIS, true))) {
                break;
            } else {
                bufferedChannel = this;
            }
        }
        while (true) {
            long jM58430i02 = bufferedChannel.m58430i0();
            long j13 = f53320g.get(bufferedChannel);
            long j14 = j13 & DurationKt.MAX_MILLIS;
            boolean z11 = (4611686018427387904L & j13) != 0;
            if (jM58430i02 == j14 && jM58430i02 == bufferedChannel.m58430i0()) {
                break;
            }
            if (z11) {
                bufferedChannel = this;
            } else {
                bufferedChannel = this;
                f53320g.compareAndSet(bufferedChannel, j13, BufferedChannelKt.m58494v(j14, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f53320g;
        while (true) {
            long j15 = atomicLongFieldUpdater2.get(bufferedChannel);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j15, BufferedChannelKt.m58494v(j15 & DurationKt.MAX_MILLIS, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            bufferedChannel = this;
        }
    }

    /* renamed from: E0 */
    public final boolean m58386E0(long j11) {
        return m58379B0(j11, false);
    }

    /* renamed from: F0 */
    public boolean mo58387F0() {
        return false;
    }

    /* renamed from: G0 */
    public final boolean m58388G0() {
        long jM58430i0 = m58430i0();
        return jM58430i0 == 0 || jM58430i0 == LongCompanionObject.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        r9 = (kotlinx.coroutines.channels.C18214k) r9.m58990h();
     */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m58389H0(kotlinx.coroutines.channels.C18214k r9) {
        /*
            r8 = this;
        L0:
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.f53333b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3d
            long r3 = r9.f53653c
            int r5 = kotlinx.coroutines.channels.BufferedChannelKt.f53333b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r8.m58440q0()
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L1b
            return r1
        L1b:
            java.lang.Object r1 = r9.m58561B(r0)
            if (r1 == 0) goto L2d
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58483k()
            if (r1 != r2) goto L28
            goto L2d
        L28:
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.f53335d
            if (r1 != r2) goto L3a
            return r3
        L2d:
            kotlinx.coroutines.internal.c0 r2 = kotlinx.coroutines.channels.BufferedChannelKt.m58498z()
            boolean r1 = r9.m58569v(r0, r1, r2)
            if (r1 == 0) goto L1b
            r9.m59111t()
        L3a:
            int r0 = r0 + (-1)
            goto L4
        L3d:
            kotlinx.coroutines.internal.c r9 = r9.m58990h()
            kotlinx.coroutines.channels.k r9 = (kotlinx.coroutines.channels.C18214k) r9
            if (r9 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m58389H0(kotlinx.coroutines.channels.k):long");
    }

    /* renamed from: I0 */
    public final void m58390I0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53317d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (((int) (j11 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannelKt.m58495w(1152921504606846975L & j11, 1)));
    }

    /* renamed from: J0 */
    public final void m58391J0() {
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53317d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, BufferedChannelKt.m58495w(1152921504606846975L & j11, 3)));
    }

    /* renamed from: K0 */
    public final void m58392K0() {
        long j11;
        long jM58495w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f53317d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            int i11 = (int) (j11 >> 60);
            if (i11 == 0) {
                jM58495w = BufferedChannelKt.m58495w(1152921504606846975L & j11, 2);
            } else if (i11 != 1) {
                return;
            } else {
                jM58495w = BufferedChannelKt.m58495w(1152921504606846975L & j11, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, jM58495w));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m58393L0(long r6, kotlinx.coroutines.channels.C18214k r8) {
        /*
            r5 = this;
        L0:
            long r0 = r8.f53653c
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 >= 0) goto L11
            kotlinx.coroutines.internal.c r0 = r8.m58988f()
            kotlinx.coroutines.channels.k r0 = (kotlinx.coroutines.channels.C18214k) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r8 = r0
            goto L0
        L11:
            boolean r6 = r8.mo58991k()
            if (r6 == 0) goto L22
            kotlinx.coroutines.internal.c r6 = r8.m58988f()
            kotlinx.coroutines.channels.k r6 = (kotlinx.coroutines.channels.C18214k) r6
            if (r6 != 0) goto L20
            goto L22
        L20:
            r8 = r6
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = m58357j0()
        L26:
            java.lang.Object r7 = r6.get(r5)
            kotlinx.coroutines.internal.z r7 = (kotlinx.coroutines.internal.AbstractC18430z) r7
            long r0 = r7.f53653c
            long r2 = r8.f53653c
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L35
            return
        L35:
            boolean r0 = r8.m59112u()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = androidx.concurrent.futures.AbstractC1425a.m5639a(r6, r5, r7, r8)
            if (r0 == 0) goto L4c
            boolean r6 = r7.m59110p()
            if (r6 == 0) goto L4b
            r7.m58994n()
        L4b:
            return
        L4c:
            boolean r7 = r8.m59110p()
            if (r7 == 0) goto L26
            r8.m58994n()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m58393L0(long, kotlinx.coroutines.channels.k):void");
    }

    /* renamed from: M0 */
    public final void m58394M0(Throwable th2, Object obj, CoroutineContext coroutineContext) {
        Function1 function1 = this.f53327b;
        Intrinsics.checkNotNull(function1);
        Object objM58551f = C18213j.m58551f(obj);
        Intrinsics.checkNotNull(objM58551f);
        AbstractC18426v.m59102a(function1, objM58551f, coroutineContext);
    }

    /* renamed from: N0 */
    public final void m58395N0(Throwable th2, Object obj, CoroutineContext coroutineContext) {
        Function1 function1 = this.f53327b;
        Intrinsics.checkNotNull(function1);
        AbstractC18426v.m59102a(function1, obj, coroutineContext);
    }

    /* renamed from: O0 */
    public void m58396O0() {
    }

    /* renamed from: P0 */
    public final void m58397P0(InterfaceC18443m interfaceC18443m) {
        Result.Companion companion = Result.INSTANCE;
        interfaceC18443m.resumeWith(Result.m74317constructorimpl(C18213j.m58547b(C18213j.f53365b.m58557a(m58433k0()))));
    }

    /* renamed from: Q */
    public final Function3 m58398Q(final Function1 function1, final Object obj) {
        return new Function3() { // from class: kotlinx.coroutines.channels.e
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return BufferedChannel.m58346S(function1, obj, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        };
    }

    /* renamed from: Q0 */
    public final void m58399Q0(InterfaceC18443m interfaceC18443m) {
        Result.Companion companion = Result.INSTANCE;
        interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(m58437n0())));
    }

    /* renamed from: R */
    public final KFunction m58400R(Function1 function1) {
        return new BufferedChannel$bindCancellationFun$2(this);
    }

    /* renamed from: R0 */
    public final void m58401R0(InterfaceC18485j interfaceC18485j) {
        interfaceC18485j.mo59279d(BufferedChannelKt.m58498z());
    }

    /* renamed from: S0 */
    public final void m58402S0(Object obj, InterfaceC18485j interfaceC18485j) {
        Function1 function1 = this.f53327b;
        if (function1 != null) {
            AbstractC18426v.m59102a(function1, obj, interfaceC18485j.getContext());
        }
        interfaceC18485j.mo59279d(BufferedChannelKt.m58498z());
    }

    /* renamed from: T */
    public final KFunction m58403T(Function1 function1) {
        return new BufferedChannel$bindCancellationFunResult$1(this);
    }

    /* renamed from: T0 */
    public final Object m58404T0(Object obj, Continuation continuation) {
        UndeliveredElementException undeliveredElementExceptionM59104c;
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        Function1 function1 = this.f53327b;
        if (function1 == null || (undeliveredElementExceptionM59104c = AbstractC18426v.m59104c(function1, obj, null, 2, null)) == null) {
            Throwable thM58443r0 = m58443r0();
            Result.Companion companion = Result.INSTANCE;
            c18451o.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(thM58443r0)));
        } else {
            ExceptionsKt.addSuppressed(undeliveredElementExceptionM59104c, m58443r0());
            Result.Companion companion2 = Result.INSTANCE;
            c18451o.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(undeliveredElementExceptionM59104c)));
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    /* renamed from: U */
    public final boolean m58405U(long j11) {
        return j11 < m58430i0() || j11 < m58440q0() + ((long) this.f53326a);
    }

    /* renamed from: U0 */
    public final void m58406U0(Object obj, InterfaceC18443m interfaceC18443m) {
        Function1 function1 = this.f53327b;
        if (function1 != null) {
            AbstractC18426v.m59102a(function1, obj, interfaceC18443m.get$context());
        }
        Throwable thM58443r0 = m58443r0();
        Result.Companion companion = Result.INSTANCE;
        interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(thM58443r0)));
    }

    /* renamed from: V */
    public boolean m58407V(Throwable th2) {
        if (th2 == null) {
            th2 = new CancellationException("Channel was cancelled");
        }
        return m58412Y(th2, true);
    }

    /* renamed from: V0 */
    public void m58408V0() {
    }

    /* renamed from: W */
    public final void m58409W(C18214k c18214k, long j11) {
        Object objM59034b = AbstractC18407j.m59034b(null, 1, null);
        loop0: while (c18214k != null) {
            for (int i11 = BufferedChannelKt.f53333b - 1; -1 < i11; i11--) {
                if ((c18214k.f53653c * BufferedChannelKt.f53333b) + i11 < j11) {
                    break loop0;
                }
                while (true) {
                    Object objM58561B = c18214k.m58561B(i11);
                    if (objM58561B != null && objM58561B != BufferedChannelKt.f53336e) {
                        if (!(objM58561B instanceof C18222s)) {
                            if (!(objM58561B instanceof InterfaceC18190a3)) {
                                break;
                            }
                            if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.m58498z())) {
                                objM59034b = AbstractC18407j.m59035c(objM59034b, objM58561B);
                                c18214k.m58562C(i11, true);
                                break;
                            }
                        } else {
                            if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.m58498z())) {
                                objM59034b = AbstractC18407j.m59035c(objM59034b, ((C18222s) objM58561B).f53374a);
                                c18214k.m58562C(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.m58498z())) {
                            c18214k.m59111t();
                            break;
                        }
                    }
                }
            }
            c18214k = (C18214k) c18214k.m58990h();
        }
        if (objM59034b != null) {
            if (!(objM59034b instanceof ArrayList)) {
                m58436m1((InterfaceC18190a3) objM59034b);
                return;
            }
            Intrinsics.checkNotNull(objM59034b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM59034b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m58436m1((InterfaceC18190a3) arrayList.get(size));
            }
        }
    }

    /* renamed from: W0 */
    public void m58410W0() {
    }

    /* renamed from: X */
    public final C18214k m58411X() {
        Object obj = f53323j.get(this);
        C18214k c18214k = (C18214k) f53321h.get(this);
        if (c18214k.f53653c > ((C18214k) obj).f53653c) {
            obj = c18214k;
        }
        C18214k c18214k2 = (C18214k) f53322i.get(this);
        if (c18214k2.f53653c > ((C18214k) obj).f53653c) {
            obj = c18214k2;
        }
        return (C18214k) AbstractC18391b.m58979b((AbstractC18393c) obj);
    }

    /* renamed from: Y */
    public boolean m58412Y(Throwable th2, boolean z11) {
        if (z11) {
            m58390I0();
        }
        boolean zM5639a = AbstractC1425a.m5639a(f53324k, this, BufferedChannelKt.f53350s, th2);
        if (z11) {
            m58391J0();
        } else {
            m58392K0();
        }
        m58418b0();
        m58396O0();
        if (zM5639a) {
            m58459z0();
        }
        return zM5639a;
    }

    /* renamed from: Z */
    public final void m58413Z(long j11) {
        m58435l1(m58415a0(j11));
    }

    /* renamed from: Z0 */
    public final void m58414Z0(InterfaceC18190a3 interfaceC18190a3, C18214k c18214k, int i11) {
        m58410W0();
        interfaceC18190a3.mo58320b(c18214k, i11);
    }

    /* renamed from: a0 */
    public final C18214k m58415a0(long j11) {
        C18214k c18214kM58411X = m58411X();
        if (mo58387F0()) {
            long jM58389H0 = m58389H0(c18214kM58411X);
            if (jM58389H0 != -1) {
                m58420c0(jM58389H0);
            }
        }
        m58409W(c18214kM58411X, j11);
        return c18214kM58411X;
    }

    /* renamed from: a1 */
    public final void m58416a1(InterfaceC18190a3 interfaceC18190a3, C18214k c18214k, int i11) {
        interfaceC18190a3.mo58320b(c18214k, i11 + BufferedChannelKt.f53333b);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: b */
    public final void mo58417b(CancellationException cancellationException) {
        m58407V(cancellationException);
    }

    /* renamed from: b0 */
    public final void m58418b0() {
        mo58381C();
    }

    /* renamed from: b1 */
    public final Object m58419b1(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.m58498z()) {
            return obj2;
        }
        throw m58437n0();
    }

    /* renamed from: c0 */
    public final void m58420c0(long j11) {
        C18214k c18214kM58427f0;
        UndeliveredElementException undeliveredElementExceptionM59104c;
        C18214k c18214k = (C18214k) f53322i.get(this);
        while (true) {
            long j12 = f53318e.get(this);
            if (j11 < Math.max(this.f53326a + j12, m58430i0())) {
                return;
            }
            if (f53318e.compareAndSet(this, j12, 1 + j12)) {
                int i11 = BufferedChannelKt.f53333b;
                long j13 = j12 / i11;
                int i12 = (int) (j12 % i11);
                if (c18214k.f53653c != j13) {
                    c18214kM58427f0 = m58427f0(j13, c18214k);
                    if (c18214kM58427f0 == null) {
                        continue;
                    }
                } else {
                    c18214kM58427f0 = c18214k;
                }
                Object objM58456x1 = m58456x1(c18214kM58427f0, i12, j12, null);
                if (objM58456x1 != BufferedChannelKt.f53346o) {
                    c18214kM58427f0.m58985b();
                    Function1 function1 = this.f53327b;
                    if (function1 != null && (undeliveredElementExceptionM59104c = AbstractC18426v.m59104c(function1, objM58456x1, null, 2, null)) != null) {
                        throw undeliveredElementExceptionM59104c;
                    }
                } else if (j12 < m58449u0()) {
                    c18214kM58427f0.m58985b();
                }
                c18214k = c18214kM58427f0;
            }
        }
    }

    /* renamed from: c1 */
    public final Object m58421c1(Object obj, Object obj2) {
        return C18213j.m58547b(obj2 == BufferedChannelKt.m58498z() ? C18213j.f53365b.m58557a(m58433k0()) : C18213j.f53365b.m58559c(obj2));
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: d */
    public void mo11153d(Function1 function1) {
        if (AbstractC1425a.m5639a(f53325l, this, null, function1)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53325l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != BufferedChannelKt.f53348q) {
                if (obj == BufferedChannelKt.f53349r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!AbstractC1425a.m5639a(f53325l, this, BufferedChannelKt.f53348q, BufferedChannelKt.f53349r));
        function1.invoke(m58433k0());
    }

    /* renamed from: d0 */
    public final void m58422d0() {
        if (m58388G0()) {
            return;
        }
        C18214k c18214k = (C18214k) f53323j.get(this);
        while (true) {
            long andIncrement = f53319f.getAndIncrement(this);
            int i11 = BufferedChannelKt.f53333b;
            long j11 = andIncrement / i11;
            if (m58449u0() <= andIncrement) {
                if (c18214k.f53653c < j11 && c18214k.m58988f() != null) {
                    m58393L0(j11, c18214k);
                }
                m58376y0(this, 0L, 1, null);
                return;
            }
            if (c18214k.f53653c != j11) {
                C18214k c18214kM58424e0 = m58424e0(j11, c18214k, andIncrement);
                if (c18214kM58424e0 == null) {
                    continue;
                } else {
                    c18214k = c18214kM58424e0;
                }
            }
            if (m58452v1(c18214k, (int) (andIncrement % i11), andIncrement)) {
                m58376y0(this, 0L, 1, null);
                return;
            }
            m58376y0(this, 0L, 1, null);
        }
    }

    /* renamed from: d1 */
    public final Object m58423d1(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.m58498z()) {
            return obj2;
        }
        if (m58433k0() == null) {
            return null;
        }
        throw m58437n0();
    }

    /* renamed from: e0 */
    public final C18214k m58424e0(long j11, C18214k c18214k, long j12) {
        Object objM58980c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53323j;
        Function2 function2 = (Function2) BufferedChannelKt.m58497y();
        loop0: while (true) {
            objM58980c = AbstractC18391b.m58980c(c18214k, j11, function2);
            if (!AbstractC18390a0.m58977c(objM58980c)) {
                AbstractC18430z abstractC18430zM58976b = AbstractC18390a0.m58976b(objM58980c);
                while (true) {
                    AbstractC18430z abstractC18430z = (AbstractC18430z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC18430z.f53653c >= abstractC18430zM58976b.f53653c) {
                        break loop0;
                    }
                    if (!abstractC18430zM58976b.m59112u()) {
                        break;
                    }
                    if (AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, abstractC18430z, abstractC18430zM58976b)) {
                        if (abstractC18430z.m59110p()) {
                            abstractC18430z.m58994n();
                        }
                    } else if (abstractC18430zM58976b.m59110p()) {
                        abstractC18430zM58976b.m58994n();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC18390a0.m58977c(objM58980c)) {
            m58418b0();
            m58393L0(j11, c18214k);
            m58376y0(this, 0L, 1, null);
            return null;
        }
        C18214k c18214k2 = (C18214k) AbstractC18390a0.m58976b(objM58980c);
        if (c18214k2.f53653c <= j11) {
            return c18214k2;
        }
        long j13 = c18214k2.f53653c;
        int i11 = BufferedChannelKt.f53333b;
        if (f53319f.compareAndSet(this, j12 + 1, j13 * i11)) {
            m58455x0((c18214k2.f53653c * i11) - j12);
        } else {
            m58376y0(this, 0L, 1, null);
        }
        return null;
    }

    /* renamed from: e1 */
    public final Object m58425e1(Object obj, Object obj2) throws Throwable {
        if (obj2 != BufferedChannelKt.m58498z()) {
            return this;
        }
        throw m58443r0();
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: f */
    public Object mo58426f(Object obj) {
        C18214k c18214kM58428g0;
        long j11;
        BufferedChannel bufferedChannel;
        if (m58444r1(f53317d.get(this))) {
            return C18213j.f53365b.m58558b();
        }
        Object obj2 = BufferedChannelKt.f53341j;
        C18214k c18214k = (C18214k) m58371s0().get(this);
        while (true) {
            long andIncrement = m58372t0().getAndIncrement(this);
            long j12 = 1152921504606846975L & andIncrement;
            boolean zM58386E0 = m58386E0(andIncrement);
            int i11 = BufferedChannelKt.f53333b;
            long j13 = j12 / i11;
            int i12 = (int) (j12 % i11);
            if (c18214k.f53653c != j13) {
                c18214kM58428g0 = m58428g0(j13, c18214k);
                if (c18214kM58428g0 != null) {
                    bufferedChannel = this;
                    j11 = j12;
                } else if (zM58386E0) {
                    return C18213j.f53365b.m58557a(m58443r0());
                }
            } else {
                c18214kM58428g0 = c18214k;
                j11 = j12;
                bufferedChannel = this;
            }
            Object obj3 = obj;
            int iM58460z1 = bufferedChannel.m58460z1(c18214kM58428g0, i12, obj3, j11, obj2, zM58386E0);
            c18214k = c18214kM58428g0;
            if (iM58460z1 == 0) {
                c18214k.m58985b();
                return C18213j.f53365b.m58559c(Unit.INSTANCE);
            }
            if (iM58460z1 == 1) {
                return C18213j.f53365b.m58559c(Unit.INSTANCE);
            }
            if (iM58460z1 == 2) {
                if (zM58386E0) {
                    c18214k.m59111t();
                    return C18213j.f53365b.m58557a(m58443r0());
                }
                InterfaceC18190a3 interfaceC18190a3 = obj2 instanceof InterfaceC18190a3 ? (InterfaceC18190a3) obj2 : null;
                if (interfaceC18190a3 != null) {
                    m58416a1(interfaceC18190a3, c18214k, i12);
                }
                c18214k.m59111t();
                return C18213j.f53365b.m58558b();
            }
            if (iM58460z1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM58460z1 == 4) {
                if (j11 < m58440q0()) {
                    c18214k.m58985b();
                }
                return C18213j.f53365b.m58557a(m58443r0());
            }
            if (iM58460z1 == 5) {
                c18214k.m58985b();
            }
            obj = obj3;
        }
    }

    /* renamed from: f0 */
    public final C18214k m58427f0(long j11, C18214k c18214k) {
        Object objM58980c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53322i;
        Function2 function2 = (Function2) BufferedChannelKt.m58497y();
        loop0: while (true) {
            objM58980c = AbstractC18391b.m58980c(c18214k, j11, function2);
            if (!AbstractC18390a0.m58977c(objM58980c)) {
                AbstractC18430z abstractC18430zM58976b = AbstractC18390a0.m58976b(objM58980c);
                while (true) {
                    AbstractC18430z abstractC18430z = (AbstractC18430z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC18430z.f53653c >= abstractC18430zM58976b.f53653c) {
                        break loop0;
                    }
                    if (!abstractC18430zM58976b.m59112u()) {
                        break;
                    }
                    if (AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, abstractC18430z, abstractC18430zM58976b)) {
                        if (abstractC18430z.m59110p()) {
                            abstractC18430z.m58994n();
                        }
                    } else if (abstractC18430zM58976b.m59110p()) {
                        abstractC18430zM58976b.m58994n();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC18390a0.m58977c(objM58980c)) {
            m58418b0();
            if (c18214k.f53653c * BufferedChannelKt.f53333b < m58449u0()) {
                c18214k.m58985b();
            }
            return null;
        }
        C18214k c18214k2 = (C18214k) AbstractC18390a0.m58976b(objM58980c);
        if (!m58388G0() && j11 <= m58430i0() / BufferedChannelKt.f53333b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f53323j;
            while (true) {
                AbstractC18430z abstractC18430z2 = (AbstractC18430z) atomicReferenceFieldUpdater2.get(this);
                if (abstractC18430z2.f53653c >= c18214k2.f53653c || !c18214k2.m59112u()) {
                    break;
                }
                if (AbstractC1425a.m5639a(atomicReferenceFieldUpdater2, this, abstractC18430z2, c18214k2)) {
                    if (abstractC18430z2.m59110p()) {
                        abstractC18430z2.m58994n();
                    }
                } else if (c18214k2.m59110p()) {
                    c18214k2.m58994n();
                }
            }
        }
        long j12 = c18214k2.f53653c;
        if (j12 <= j11) {
            return c18214k2;
        }
        int i11 = BufferedChannelKt.f53333b;
        m58380B1(j12 * i11);
        if (c18214k2.f53653c * i11 < m58449u0()) {
            c18214k2.m58985b();
        }
        return null;
    }

    /* renamed from: g0 */
    public final C18214k m58428g0(long j11, C18214k c18214k) {
        Object objM58980c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53321h;
        Function2 function2 = (Function2) BufferedChannelKt.m58497y();
        loop0: while (true) {
            objM58980c = AbstractC18391b.m58980c(c18214k, j11, function2);
            if (!AbstractC18390a0.m58977c(objM58980c)) {
                AbstractC18430z abstractC18430zM58976b = AbstractC18390a0.m58976b(objM58980c);
                while (true) {
                    AbstractC18430z abstractC18430z = (AbstractC18430z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC18430z.f53653c >= abstractC18430zM58976b.f53653c) {
                        break loop0;
                    }
                    if (!abstractC18430zM58976b.m59112u()) {
                        break;
                    }
                    if (AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, abstractC18430z, abstractC18430zM58976b)) {
                        if (abstractC18430z.m59110p()) {
                            abstractC18430z.m58994n();
                        }
                    } else if (abstractC18430zM58976b.m59110p()) {
                        abstractC18430zM58976b.m58994n();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC18390a0.m58977c(objM58980c)) {
            m58418b0();
            if (c18214k.f53653c * BufferedChannelKt.f53333b < m58440q0()) {
                c18214k.m58985b();
            }
            return null;
        }
        C18214k c18214k2 = (C18214k) AbstractC18390a0.m58976b(objM58980c);
        long j12 = c18214k2.f53653c;
        if (j12 <= j11) {
            return c18214k2;
        }
        int i11 = BufferedChannelKt.f53333b;
        m58383C1(j12 * i11);
        if (c18214k2.f53653c * i11 < m58440q0()) {
            c18214k2.m58985b();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m58429h1(kotlinx.coroutines.channels.C18214k r11, int r12, long r13, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m58429h1(kotlinx.coroutines.channels.k, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i0 */
    public final long m58430i0() {
        return f53319f.get(this);
    }

    /* renamed from: i1 */
    public final Object m58431i1(C18214k c18214k, int i11, long j11, Continuation continuation) {
        C18214k c18214k2;
        C18451o c18451oM59199b = AbstractC18459q.m59199b(IntrinsicsKt.intercepted(continuation));
        try {
            Object objM58456x1 = m58456x1(c18214k, i11, j11, c18451oM59199b);
            if (objM58456x1 == BufferedChannelKt.f53344m) {
                m58414Z0(c18451oM59199b, c18214k, i11);
            } else {
                KFunction kFunctionM58400R = null;
                kFunctionM58400R = null;
                if (objM58456x1 == BufferedChannelKt.f53346o) {
                    if (j11 < m58449u0()) {
                        c18214k.m58985b();
                    }
                    C18214k c18214k3 = (C18214k) m58365o0().get(this);
                    while (true) {
                        if (m58382C0()) {
                            m58399Q0(c18451oM59199b);
                            break;
                        }
                        long andIncrement = m58367p0().getAndIncrement(this);
                        int i12 = BufferedChannelKt.f53333b;
                        long j12 = andIncrement / i12;
                        int i13 = (int) (andIncrement % i12);
                        if (c18214k3.f53653c != j12) {
                            C18214k c18214kM58427f0 = m58427f0(j12, c18214k3);
                            if (c18214kM58427f0 != null) {
                                c18214k2 = c18214kM58427f0;
                            }
                        } else {
                            c18214k2 = c18214k3;
                        }
                        objM58456x1 = m58456x1(c18214k2, i13, andIncrement, c18451oM59199b);
                        C18214k c18214k4 = c18214k2;
                        if (objM58456x1 == BufferedChannelKt.f53344m) {
                            C18451o c18451o = AbstractC14982b.m52392a(c18451oM59199b) ? c18451oM59199b : null;
                            if (c18451o != null) {
                                m58414Z0(c18451o, c18214k4, i13);
                            }
                        } else if (objM58456x1 == BufferedChannelKt.f53346o) {
                            if (andIncrement < m58449u0()) {
                                c18214k4.m58985b();
                            }
                            c18214k3 = c18214k4;
                        } else {
                            if (objM58456x1 == BufferedChannelKt.f53345n) {
                                throw new IllegalStateException("unexpected");
                            }
                            c18214k4.m58985b();
                            Function1 function1 = this.f53327b;
                            if (function1 != null) {
                                kFunctionM58400R = m58400R(function1);
                            }
                        }
                    }
                } else {
                    c18214k.m58985b();
                    Function1 function12 = this.f53327b;
                    if (function12 != null) {
                        kFunctionM58400R = m58400R(function12);
                    }
                }
                c18451oM59199b.mo59134w(objM58456x1, (Function3) kFunctionM58400R);
            }
            Object objM59153B = c18451oM59199b.m59153B();
            if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objM59153B;
        } catch (Throwable th2) {
            c18451oM59199b.m59163Q();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public ChannelIterator iterator() {
        return new C18201a();
    }

    /* renamed from: j1 */
    public final void m58432j1(InterfaceC18485j interfaceC18485j, Object obj) {
        C18214k c18214k;
        C18214k c18214k2 = (C18214k) m58365o0().get(this);
        while (!m58382C0()) {
            long andIncrement = m58367p0().getAndIncrement(this);
            int i11 = BufferedChannelKt.f53333b;
            long j11 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c18214k2.f53653c != j11) {
                C18214k c18214kM58427f0 = m58427f0(j11, c18214k2);
                if (c18214kM58427f0 == null) {
                    continue;
                } else {
                    c18214k = c18214kM58427f0;
                }
            } else {
                c18214k = c18214k2;
            }
            InterfaceC18485j interfaceC18485j2 = interfaceC18485j;
            Object objM58456x1 = m58456x1(c18214k, i12, andIncrement, interfaceC18485j2);
            c18214k2 = c18214k;
            if (objM58456x1 == BufferedChannelKt.f53344m) {
                InterfaceC18190a3 interfaceC18190a3 = interfaceC18485j2 instanceof InterfaceC18190a3 ? (InterfaceC18190a3) interfaceC18485j2 : null;
                if (interfaceC18190a3 != null) {
                    m58414Z0(interfaceC18190a3, c18214k2, i12);
                    return;
                }
                return;
            }
            if (objM58456x1 != BufferedChannelKt.f53346o) {
                if (objM58456x1 == BufferedChannelKt.f53345n) {
                    throw new IllegalStateException("unexpected");
                }
                c18214k2.m58985b();
                interfaceC18485j2.mo59279d(objM58456x1);
                return;
            }
            if (andIncrement < m58449u0()) {
                c18214k2.m58985b();
            }
            interfaceC18485j = interfaceC18485j2;
        }
        m58401R0(interfaceC18485j);
    }

    /* renamed from: k0 */
    public final Throwable m58433k0() {
        return (Throwable) f53324k.get(this);
    }

    /* renamed from: k1 */
    public void mo58434k1(InterfaceC18485j interfaceC18485j, Object obj) {
        C18214k c18214k;
        C18214k c18214k2 = (C18214k) m58371s0().get(this);
        while (true) {
            long andIncrement = m58372t0().getAndIncrement(this);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zM58386E0 = m58386E0(andIncrement);
            int i11 = BufferedChannelKt.f53333b;
            long j12 = j11 / i11;
            int i12 = (int) (j11 % i11);
            if (c18214k2.f53653c != j12) {
                C18214k c18214kM58428g0 = m58428g0(j12, c18214k2);
                if (c18214kM58428g0 != null) {
                    c18214k = c18214kM58428g0;
                } else if (zM58386E0) {
                    m58402S0(obj, interfaceC18485j);
                    return;
                }
            } else {
                c18214k = c18214k2;
            }
            InterfaceC18485j interfaceC18485j2 = interfaceC18485j;
            Object obj2 = obj;
            int iM58460z1 = m58460z1(c18214k, i12, obj2, j11, interfaceC18485j2, zM58386E0);
            c18214k2 = c18214k;
            if (iM58460z1 == 0) {
                c18214k2.m58985b();
                interfaceC18485j2.mo59279d(Unit.INSTANCE);
                return;
            }
            if (iM58460z1 == 1) {
                interfaceC18485j2.mo59279d(Unit.INSTANCE);
                return;
            }
            if (iM58460z1 == 2) {
                if (zM58386E0) {
                    c18214k2.m59111t();
                    m58402S0(obj2, interfaceC18485j2);
                    return;
                } else {
                    InterfaceC18190a3 interfaceC18190a3 = interfaceC18485j2 instanceof InterfaceC18190a3 ? (InterfaceC18190a3) interfaceC18485j2 : null;
                    if (interfaceC18190a3 != null) {
                        m58416a1(interfaceC18190a3, c18214k2, i12);
                        return;
                    }
                    return;
                }
            }
            if (iM58460z1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM58460z1 == 4) {
                if (j11 < m58440q0()) {
                    c18214k2.m58985b();
                }
                m58402S0(obj2, interfaceC18485j2);
                return;
            } else {
                if (iM58460z1 == 5) {
                    c18214k2.m58985b();
                }
                obj = obj2;
                interfaceC18485j = interfaceC18485j2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        r13 = (kotlinx.coroutines.channels.C18214k) r13.m58990h();
     */
    /* renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m58435l1(kotlinx.coroutines.channels.C18214k r13) {
        /*
            r12 = this;
            kotlin.jvm.functions.Function1 r0 = r12.f53327b
            r1 = 0
            r2 = 1
            java.lang.Object r3 = kotlinx.coroutines.internal.AbstractC18407j.m59034b(r1, r2, r1)
        L8:
            int r4 = kotlinx.coroutines.channels.BufferedChannelKt.f53333b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb4
            long r6 = r13.f53653c
            int r8 = kotlinx.coroutines.channels.BufferedChannelKt.f53333b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L17:
            java.lang.Object r8 = r13.m58561B(r4)
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58478f()
            if (r8 == r9) goto Lbc
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.f53335d
            if (r8 != r9) goto L49
            long r9 = r12.m58440q0()
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 < 0) goto Lbc
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58498z()
            boolean r8 = r13.m58569v(r4, r8, r9)
            if (r8 == 0) goto L17
            if (r0 == 0) goto L41
            java.lang.Object r5 = r13.m58560A(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = kotlinx.coroutines.internal.AbstractC18426v.m59103b(r0, r5, r1)
        L41:
            r13.m58570w(r4)
            r13.m59111t()
            goto Lb0
        L49:
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58483k()
            if (r8 == r9) goto La3
            if (r8 != 0) goto L52
            goto La3
        L52:
            boolean r9 = r8 instanceof kotlinx.coroutines.InterfaceC18190a3
            if (r9 != 0) goto L6f
            boolean r9 = r8 instanceof kotlinx.coroutines.channels.C18222s
            if (r9 == 0) goto L5b
            goto L6f
        L5b:
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58488p()
            if (r8 == r9) goto Lbc
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58489q()
            if (r8 != r9) goto L68
            goto Lbc
        L68:
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58488p()
            if (r8 == r9) goto L17
            goto Lb0
        L6f:
            long r9 = r12.m58440q0()
            int r11 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r11 < 0) goto Lbc
            boolean r9 = r8 instanceof kotlinx.coroutines.channels.C18222s
            if (r9 == 0) goto L81
            r9 = r8
            kotlinx.coroutines.channels.s r9 = (kotlinx.coroutines.channels.C18222s) r9
            kotlinx.coroutines.a3 r9 = r9.f53374a
            goto L84
        L81:
            r9 = r8
            kotlinx.coroutines.a3 r9 = (kotlinx.coroutines.InterfaceC18190a3) r9
        L84:
            kotlinx.coroutines.internal.c0 r10 = kotlinx.coroutines.channels.BufferedChannelKt.m58498z()
            boolean r8 = r13.m58569v(r4, r8, r10)
            if (r8 == 0) goto L17
            if (r0 == 0) goto L98
            java.lang.Object r5 = r13.m58560A(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = kotlinx.coroutines.internal.AbstractC18426v.m59103b(r0, r5, r1)
        L98:
            java.lang.Object r3 = kotlinx.coroutines.internal.AbstractC18407j.m59035c(r3, r9)
            r13.m58570w(r4)
            r13.m59111t()
            goto Lb0
        La3:
            kotlinx.coroutines.internal.c0 r9 = kotlinx.coroutines.channels.BufferedChannelKt.m58498z()
            boolean r8 = r13.m58569v(r4, r8, r9)
            if (r8 == 0) goto L17
            r13.m59111t()
        Lb0:
            int r4 = r4 + (-1)
            goto Lb
        Lb4:
            kotlinx.coroutines.internal.c r13 = r13.m58990h()
            kotlinx.coroutines.channels.k r13 = (kotlinx.coroutines.channels.C18214k) r13
            if (r13 != 0) goto L8
        Lbc:
            if (r3 == 0) goto Le2
            boolean r13 = r3 instanceof java.util.ArrayList
            if (r13 != 0) goto Lc8
            kotlinx.coroutines.a3 r3 = (kotlinx.coroutines.InterfaceC18190a3) r3
            r12.m58438n1(r3)
            goto Le2
        Lc8:
            java.lang.String r13 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r13)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r13 = r3.size()
            int r13 = r13 - r2
        Ld4:
            if (r5 >= r13) goto Le2
            java.lang.Object r0 = r3.get(r13)
            kotlinx.coroutines.a3 r0 = (kotlinx.coroutines.InterfaceC18190a3) r0
            r12.m58438n1(r0)
            int r13 = r13 + (-1)
            goto Ld4
        Le2:
            if (r1 != 0) goto Le5
            return
        Le5:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m58435l1(kotlinx.coroutines.channels.k):void");
    }

    /* renamed from: m1 */
    public final void m58436m1(InterfaceC18190a3 interfaceC18190a3) {
        m58439o1(interfaceC18190a3, true);
    }

    /* renamed from: n0 */
    public final Throwable m58437n0() {
        Throwable thM58433k0 = m58433k0();
        return thM58433k0 == null ? new ClosedReceiveChannelException("Channel was closed") : thM58433k0;
    }

    /* renamed from: n1 */
    public final void m58438n1(InterfaceC18190a3 interfaceC18190a3) {
        m58439o1(interfaceC18190a3, false);
    }

    /* renamed from: o1 */
    public final void m58439o1(InterfaceC18190a3 interfaceC18190a3, boolean z11) {
        if (interfaceC18190a3 instanceof InterfaceC18443m) {
            Continuation continuation = (Continuation) interfaceC18190a3;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(z11 ? m58437n0() : m58443r0())));
        } else if (interfaceC18190a3 instanceof C18220q) {
            C18451o c18451o = ((C18220q) interfaceC18190a3).f53373a;
            Result.Companion companion2 = Result.INSTANCE;
            c18451o.resumeWith(Result.m74317constructorimpl(C18213j.m58547b(C18213j.f53365b.m58557a(m58433k0()))));
        } else if (interfaceC18190a3 instanceof C18201a) {
            ((C18201a) interfaceC18190a3).m58469j();
        } else {
            if (interfaceC18190a3 instanceof InterfaceC18485j) {
                ((InterfaceC18485j) interfaceC18190a3).mo59281f(this, BufferedChannelKt.m58498z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC18190a3).toString());
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    public boolean offer(Object obj) {
        return InterfaceC18210g.a.m58540a(this, obj);
    }

    /* renamed from: q0 */
    public final long m58440q0() {
        return f53318e.get(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0101  */
    /* renamed from: q1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m58441q1(kotlinx.coroutines.channels.C18214k r17, int r18, java.lang.Object r19, long r20, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.m58441q1(kotlinx.coroutines.channels.k, int, java.lang.Object, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: r */
    public InterfaceC18482g mo58442r() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$1, 3);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        Intrinsics.checkNotNull(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new C18483h(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceive$2, 3), this.f53328c);
    }

    /* renamed from: r0 */
    public final Throwable m58443r0() {
        Throwable thM58433k0 = m58433k0();
        return thM58433k0 == null ? new ClosedSendChannelException("Channel was closed") : thM58433k0;
    }

    /* renamed from: r1 */
    public final boolean m58444r1(long j11) {
        if (m58386E0(j11)) {
            return false;
        }
        return !m58405U(j11 & 1152921504606846975L);
    }

    /* renamed from: s1 */
    public final boolean m58445s1(Object obj, Object obj2) {
        if (obj instanceof InterfaceC18485j) {
            return ((InterfaceC18485j) obj).mo59281f(this, obj2);
        }
        if (obj instanceof C18220q) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C18451o c18451o = ((C18220q) obj).f53373a;
            C18213j c18213jM58547b = C18213j.m58547b(C18213j.f53365b.m58559c(obj2));
            Function1 function1 = this.f53327b;
            return BufferedChannelKt.m58471B(c18451o, c18213jM58547b, (Function3) (function1 != null ? m58403T(function1) : null));
        }
        if (obj instanceof C18201a) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((C18201a) obj).m58468i(obj2);
        }
        if (obj instanceof InterfaceC18443m) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC18443m interfaceC18443m = (InterfaceC18443m) obj;
            Function1 function12 = this.f53327b;
            return BufferedChannelKt.m58471B(interfaceC18443m, obj2, (Function3) (function12 != null ? m58400R(function12) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: t */
    public InterfaceC18482g mo58446t() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$1, 3);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        Intrinsics.checkNotNull(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new C18483h(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bufferedChannel$onReceiveCatching$2, 3), this.f53328c);
    }

    /* renamed from: t1 */
    public final boolean m58447t1(Object obj, C18214k c18214k, int i11) {
        if (obj instanceof InterfaceC18443m) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return BufferedChannelKt.m58472C((InterfaceC18443m) obj, Unit.INSTANCE, null, 2, null);
        }
        if (!(obj instanceof InterfaceC18485j)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        TrySelectDetailedResult trySelectDetailedResultM59292z = ((SelectImplementation) obj).m59292z(this, Unit.INSTANCE);
        if (trySelectDetailedResultM59292z == TrySelectDetailedResult.REREGISTER) {
            c18214k.m58570w(i11);
        }
        return trySelectDetailedResultM59292z == TrySelectDetailedResult.SUCCESSFUL;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d7, code lost:
    
        r3 = (kotlinx.coroutines.channels.C18214k) r3.m58988f();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel.toString():java.lang.String");
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: u */
    public Object mo58448u() {
        C18214k c18214kM58427f0;
        long j11 = f53318e.get(this);
        long j12 = f53317d.get(this);
        if (m58384D0(j12)) {
            return C18213j.f53365b.m58557a(m58433k0());
        }
        if (j11 >= (j12 & 1152921504606846975L)) {
            return C18213j.f53365b.m58558b();
        }
        Object obj = BufferedChannelKt.f53342k;
        C18214k c18214k = (C18214k) m58365o0().get(this);
        while (!m58382C0()) {
            long andIncrement = m58367p0().getAndIncrement(this);
            int i11 = BufferedChannelKt.f53333b;
            long j13 = andIncrement / i11;
            int i12 = (int) (andIncrement % i11);
            if (c18214k.f53653c != j13) {
                c18214kM58427f0 = m58427f0(j13, c18214k);
                if (c18214kM58427f0 == null) {
                    continue;
                }
            } else {
                c18214kM58427f0 = c18214k;
            }
            Object objM58456x1 = m58456x1(c18214kM58427f0, i12, andIncrement, obj);
            if (objM58456x1 == BufferedChannelKt.f53344m) {
                InterfaceC18190a3 interfaceC18190a3 = obj instanceof InterfaceC18190a3 ? (InterfaceC18190a3) obj : null;
                if (interfaceC18190a3 != null) {
                    m58414Z0(interfaceC18190a3, c18214kM58427f0, i12);
                }
                m58385D1(andIncrement);
                c18214kM58427f0.m59111t();
                return C18213j.f53365b.m58558b();
            }
            if (objM58456x1 != BufferedChannelKt.f53346o) {
                if (objM58456x1 == BufferedChannelKt.f53345n) {
                    throw new IllegalStateException("unexpected");
                }
                c18214kM58427f0.m58985b();
                return C18213j.f53365b.m58559c(objM58456x1);
            }
            if (andIncrement < m58449u0()) {
                c18214kM58427f0.m58985b();
            }
            c18214k = c18214kM58427f0;
        }
        return C18213j.f53365b.m58557a(m58433k0());
    }

    /* renamed from: u0 */
    public final long m58449u0() {
        return f53317d.get(this) & 1152921504606846975L;
    }

    /* renamed from: u1 */
    public final Object m58450u1(Object obj) {
        C18214k c18214kM58428g0;
        int i11;
        BufferedChannel bufferedChannel;
        Object obj2 = BufferedChannelKt.f53335d;
        C18214k c18214k = (C18214k) m58371s0().get(this);
        while (true) {
            long andIncrement = m58372t0().getAndIncrement(this);
            long j11 = 1152921504606846975L & andIncrement;
            boolean zM58386E0 = m58386E0(andIncrement);
            int i12 = BufferedChannelKt.f53333b;
            long j12 = j11 / i12;
            int i13 = (int) (j11 % i12);
            if (c18214k.f53653c != j12) {
                c18214kM58428g0 = m58428g0(j12, c18214k);
                if (c18214kM58428g0 != null) {
                    bufferedChannel = this;
                    i11 = i13;
                } else if (zM58386E0) {
                    return C18213j.f53365b.m58557a(m58443r0());
                }
            } else {
                c18214kM58428g0 = c18214k;
                i11 = i13;
                bufferedChannel = this;
            }
            Object obj3 = obj;
            int iM58460z1 = bufferedChannel.m58460z1(c18214kM58428g0, i11, obj3, j11, obj2, zM58386E0);
            c18214k = c18214kM58428g0;
            if (iM58460z1 == 0) {
                c18214k.m58985b();
                return C18213j.f53365b.m58559c(Unit.INSTANCE);
            }
            if (iM58460z1 == 1) {
                return C18213j.f53365b.m58559c(Unit.INSTANCE);
            }
            if (iM58460z1 == 2) {
                if (zM58386E0) {
                    c18214k.m59111t();
                    return C18213j.f53365b.m58557a(m58443r0());
                }
                InterfaceC18190a3 interfaceC18190a3 = obj2 instanceof InterfaceC18190a3 ? (InterfaceC18190a3) obj2 : null;
                if (interfaceC18190a3 != null) {
                    m58416a1(interfaceC18190a3, c18214k, i11);
                }
                m58420c0((c18214k.f53653c * i12) + i11);
                return C18213j.f53365b.m58559c(Unit.INSTANCE);
            }
            if (iM58460z1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM58460z1 == 4) {
                if (j11 < m58440q0()) {
                    c18214k.m58985b();
                }
                return C18213j.f53365b.m58557a(m58443r0());
            }
            if (iM58460z1 == 5) {
                c18214k.m58985b();
            }
            obj = obj3;
        }
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: v */
    public Object mo58451v(Continuation continuation) {
        return m58352g1(this, continuation);
    }

    /* renamed from: v1 */
    public final boolean m58452v1(C18214k c18214k, int i11, long j11) {
        Object objM58561B = c18214k.m58561B(i11);
        if (!(objM58561B instanceof InterfaceC18190a3) || j11 < f53318e.get(this) || !c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53338g)) {
            return m58454w1(c18214k, i11, j11);
        }
        if (m58447t1(objM58561B, c18214k, i11)) {
            c18214k.m58565F(i11, BufferedChannelKt.f53335d);
            return true;
        }
        c18214k.m58565F(i11, BufferedChannelKt.f53341j);
        c18214k.m58562C(i11, false);
        return false;
    }

    /* renamed from: w0 */
    public final boolean m58453w0() {
        while (true) {
            C18214k c18214kM58427f0 = (C18214k) f53322i.get(this);
            long jM58440q0 = m58440q0();
            if (m58449u0() <= jM58440q0) {
                return false;
            }
            int i11 = BufferedChannelKt.f53333b;
            long j11 = jM58440q0 / i11;
            if (c18214kM58427f0.f53653c == j11 || (c18214kM58427f0 = m58427f0(j11, c18214kM58427f0)) != null) {
                c18214kM58427f0.m58985b();
                if (m58377A0(c18214kM58427f0, (int) (jM58440q0 % i11), jM58440q0)) {
                    return true;
                }
                f53318e.compareAndSet(this, jM58440q0, 1 + jM58440q0);
            } else if (((C18214k) f53322i.get(this)).f53653c < j11) {
                return false;
            }
        }
    }

    /* renamed from: w1 */
    public final boolean m58454w1(C18214k c18214k, int i11, long j11) {
        while (true) {
            Object objM58561B = c18214k.m58561B(i11);
            if (objM58561B instanceof InterfaceC18190a3) {
                if (j11 < f53318e.get(this)) {
                    if (c18214k.m58569v(i11, objM58561B, new C18222s((InterfaceC18190a3) objM58561B))) {
                        return true;
                    }
                } else if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53338g)) {
                    if (m58447t1(objM58561B, c18214k, i11)) {
                        c18214k.m58565F(i11, BufferedChannelKt.f53335d);
                        return true;
                    }
                    c18214k.m58565F(i11, BufferedChannelKt.f53341j);
                    c18214k.m58562C(i11, false);
                    return false;
                }
            } else {
                if (objM58561B == BufferedChannelKt.f53341j) {
                    return false;
                }
                if (objM58561B == null) {
                    if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53336e)) {
                        return true;
                    }
                } else {
                    if (objM58561B == BufferedChannelKt.f53335d || objM58561B == BufferedChannelKt.f53339h || objM58561B == BufferedChannelKt.f53340i || objM58561B == BufferedChannelKt.f53342k || objM58561B == BufferedChannelKt.m58498z()) {
                        return true;
                    }
                    if (objM58561B != BufferedChannelKt.f53337f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM58561B).toString());
                    }
                }
            }
        }
    }

    /* renamed from: x0 */
    public final void m58455x0(long j11) {
        if ((f53320g.addAndGet(this, j11) & 4611686018427387904L) != 0) {
            while ((f53320g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* renamed from: x1 */
    public final Object m58456x1(C18214k c18214k, int i11, long j11, Object obj) {
        Object objM58561B = c18214k.m58561B(i11);
        if (objM58561B == null) {
            if (j11 >= (f53317d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return BufferedChannelKt.f53345n;
                }
                if (c18214k.m58569v(i11, objM58561B, obj)) {
                    m58422d0();
                    return BufferedChannelKt.f53344m;
                }
            }
        } else if (objM58561B == BufferedChannelKt.f53335d && c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53340i)) {
            m58422d0();
            return c18214k.m58563D(i11);
        }
        return m58458y1(c18214k, i11, j11, obj);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: y */
    public Object mo58457y(Continuation continuation) {
        return m58350f1(this, continuation);
    }

    /* renamed from: y1 */
    public final Object m58458y1(C18214k c18214k, int i11, long j11, Object obj) {
        while (true) {
            Object objM58561B = c18214k.m58561B(i11);
            if (objM58561B == null || objM58561B == BufferedChannelKt.f53336e) {
                if (j11 < (f53317d.get(this) & 1152921504606846975L)) {
                    if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53339h)) {
                        m58422d0();
                        return BufferedChannelKt.f53346o;
                    }
                } else {
                    if (obj == null) {
                        return BufferedChannelKt.f53345n;
                    }
                    if (c18214k.m58569v(i11, objM58561B, obj)) {
                        m58422d0();
                        return BufferedChannelKt.f53344m;
                    }
                }
            } else {
                if (objM58561B != BufferedChannelKt.f53335d) {
                    if (objM58561B != BufferedChannelKt.f53341j && objM58561B != BufferedChannelKt.f53339h) {
                        if (objM58561B == BufferedChannelKt.m58498z()) {
                            m58422d0();
                            return BufferedChannelKt.f53346o;
                        }
                        if (objM58561B != BufferedChannelKt.f53338g && c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53337f)) {
                            boolean z11 = objM58561B instanceof C18222s;
                            if (z11) {
                                objM58561B = ((C18222s) objM58561B).f53374a;
                            }
                            if (m58447t1(objM58561B, c18214k, i11)) {
                                c18214k.m58565F(i11, BufferedChannelKt.f53340i);
                                m58422d0();
                                return c18214k.m58563D(i11);
                            }
                            c18214k.m58565F(i11, BufferedChannelKt.f53341j);
                            c18214k.m58562C(i11, false);
                            if (z11) {
                                m58422d0();
                            }
                            return BufferedChannelKt.f53346o;
                        }
                    }
                    return BufferedChannelKt.f53346o;
                }
                if (c18214k.m58569v(i11, objM58561B, BufferedChannelKt.f53340i)) {
                    m58422d0();
                    return c18214k.m58563D(i11);
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.InterfaceC18221r
    /* renamed from: z */
    public boolean mo11154z(Throwable th2) {
        return m58412Y(th2, false);
    }

    /* renamed from: z0 */
    public final void m58459z0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53325l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, obj, obj == null ? BufferedChannelKt.f53348q : BufferedChannelKt.f53349r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m58433k0());
    }

    /* renamed from: z1 */
    public final int m58460z1(C18214k c18214k, int i11, Object obj, long j11, Object obj2, boolean z11) {
        c18214k.m58566G(i11, obj);
        if (z11) {
            return m58378A1(c18214k, i11, obj, j11, obj2, z11);
        }
        Object objM58561B = c18214k.m58561B(i11);
        if (objM58561B == null) {
            if (m58405U(j11)) {
                if (c18214k.m58569v(i11, null, BufferedChannelKt.f53335d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c18214k.m58569v(i11, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM58561B instanceof InterfaceC18190a3) {
            c18214k.m58570w(i11);
            if (m58445s1(objM58561B, obj)) {
                c18214k.m58565F(i11, BufferedChannelKt.f53340i);
                m58408V0();
                return 0;
            }
            if (c18214k.m58571x(i11, BufferedChannelKt.f53342k) == BufferedChannelKt.f53342k) {
                return 5;
            }
            c18214k.m58562C(i11, true);
            return 5;
        }
        return m58378A1(c18214k, i11, obj, j11, obj2, z11);
    }
}
