package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.selects.InterfaceC18485j;

/* loaded from: classes3.dex */
public class JobSupport implements InterfaceC18512v1, InterfaceC18510v, InterfaceC18383h2 {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53288a = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53289b = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: kotlinx.coroutines.JobSupport$a */
    public static final class C18181a extends C18451o {

        /* renamed from: i */
        public final JobSupport f53290i;

        public C18181a(Continuation continuation, JobSupport jobSupport) {
            super(continuation, 1);
            this.f53290i = jobSupport;
        }

        @Override // kotlinx.coroutines.C18451o
        /* renamed from: O */
        public String mo58287O() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.C18451o
        /* renamed from: y */
        public Throwable mo58288y(InterfaceC18512v1 interfaceC18512v1) {
            Throwable thM58298e;
            Object objM58276o0 = this.f53290i.m58276o0();
            return (!(objM58276o0 instanceof C18183c) || (thM58298e = ((C18183c) objM58276o0).m58298e()) == null) ? objM58276o0 instanceof C18192b0 ? ((C18192b0) objM58276o0).f53312a : interfaceC18512v1.mo58269j() : thM58298e;
        }
    }

    /* renamed from: kotlinx.coroutines.JobSupport$b */
    public static final class C18182b extends AbstractC18524y1 {

        /* renamed from: e */
        public final JobSupport f53291e;

        /* renamed from: f */
        public final C18183c f53292f;

        /* renamed from: g */
        public final C18506u f53293g;

        /* renamed from: h */
        public final Object f53294h;

        public C18182b(JobSupport jobSupport, C18183c c18183c, C18506u c18506u, Object obj) {
            this.f53291e = jobSupport;
            this.f53292f = c18183c;
            this.f53293g = c18506u;
            this.f53294h = obj;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: v */
        public boolean mo58289v() {
            return false;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: w */
        public void mo58290w(Throwable th2) {
            this.f53291e.m58260b0(this.f53292f, this.f53293g, this.f53294h);
        }
    }

    /* renamed from: kotlinx.coroutines.JobSupport$c */
    public static final class C18183c implements InterfaceC18465r1 {

        /* renamed from: b */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f53295b = AtomicIntegerFieldUpdater.newUpdater(C18183c.class, "_isCompleting$volatile");

        /* renamed from: c */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f53296c = AtomicReferenceFieldUpdater.newUpdater(C18183c.class, Object.class, "_rootCause$volatile");

        /* renamed from: d */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f53297d = AtomicReferenceFieldUpdater.newUpdater(C18183c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* renamed from: a */
        public final C18226d2 f53298a;

        public C18183c(C18226d2 c18226d2, boolean z11, Throwable th2) {
            this.f53298a = c18226d2;
            this._isCompleting$volatile = z11 ? 1 : 0;
            this._rootCause$volatile = th2;
        }

        /* renamed from: a */
        public final void m58294a(Throwable th2) {
            Throwable thM58298e = m58298e();
            if (thM58298e == null) {
                m58305o(th2);
                return;
            }
            if (th2 == thM58298e) {
                return;
            }
            Object objM58297d = m58297d();
            if (objM58297d == null) {
                m58304n(th2);
                return;
            }
            if (objM58297d instanceof Throwable) {
                if (th2 == objM58297d) {
                    return;
                }
                ArrayList arrayListM58296c = m58296c();
                arrayListM58296c.add(objM58297d);
                arrayListM58296c.add(th2);
                m58304n(arrayListM58296c);
                return;
            }
            if (objM58297d instanceof ArrayList) {
                ((ArrayList) objM58297d).add(th2);
                return;
            }
            throw new IllegalStateException(("State is " + objM58297d).toString());
        }

        @Override // kotlinx.coroutines.InterfaceC18465r1
        /* renamed from: b */
        public C18226d2 mo58295b() {
            return this.f53298a;
        }

        /* renamed from: c */
        public final ArrayList m58296c() {
            return new ArrayList(4);
        }

        /* renamed from: d */
        public final Object m58297d() {
            return f53297d.get(this);
        }

        /* renamed from: e */
        public final Throwable m58298e() {
            return (Throwable) f53296c.get(this);
        }

        /* renamed from: i */
        public final boolean m58299i() {
            return m58298e() != null;
        }

        @Override // kotlinx.coroutines.InterfaceC18465r1
        public boolean isActive() {
            return m58298e() == null;
        }

        /* renamed from: j */
        public final boolean m58300j() {
            return f53295b.get(this) == 1;
        }

        /* renamed from: k */
        public final boolean m58301k() {
            return m58297d() == AbstractC18528z1.f53800e;
        }

        /* renamed from: l */
        public final List m58302l(Throwable th2) {
            ArrayList arrayListM58296c;
            Object objM58297d = m58297d();
            if (objM58297d == null) {
                arrayListM58296c = m58296c();
            } else if (objM58297d instanceof Throwable) {
                ArrayList arrayListM58296c2 = m58296c();
                arrayListM58296c2.add(objM58297d);
                arrayListM58296c = arrayListM58296c2;
            } else {
                if (!(objM58297d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM58297d).toString());
                }
                arrayListM58296c = (ArrayList) objM58297d;
            }
            Throwable thM58298e = m58298e();
            if (thM58298e != null) {
                arrayListM58296c.add(0, thM58298e);
            }
            if (th2 != null && !Intrinsics.areEqual(th2, thM58298e)) {
                arrayListM58296c.add(th2);
            }
            m58304n(AbstractC18528z1.f53800e);
            return arrayListM58296c;
        }

        /* renamed from: m */
        public final void m58303m(boolean z11) {
            f53295b.set(this, z11 ? 1 : 0);
        }

        /* renamed from: n */
        public final void m58304n(Object obj) {
            f53297d.set(this, obj);
        }

        /* renamed from: o */
        public final void m58305o(Throwable th2) {
            f53296c.set(this, th2);
        }

        public String toString() {
            return "Finishing[cancelling=" + m58299i() + ", completing=" + m58300j() + ", rootCause=" + m58298e() + ", exceptions=" + m58297d() + ", list=" + mo58295b() + ']';
        }
    }

    /* renamed from: kotlinx.coroutines.JobSupport$d */
    /* loaded from: classes6.dex */
    public final class C18184d extends AbstractC18524y1 {

        /* renamed from: e */
        public final InterfaceC18485j f53299e;

        public C18184d(InterfaceC18485j interfaceC18485j) {
            this.f53299e = interfaceC18485j;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: v */
        public boolean mo58289v() {
            return false;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: w */
        public void mo58290w(Throwable th2) {
            Object objM58276o0 = JobSupport.this.m58276o0();
            if (!(objM58276o0 instanceof C18192b0)) {
                objM58276o0 = AbstractC18528z1.m59446h(objM58276o0);
            }
            this.f53299e.mo59281f(JobSupport.this, objM58276o0);
        }
    }

    /* renamed from: kotlinx.coroutines.JobSupport$e */
    /* loaded from: classes6.dex */
    public final class C18185e extends AbstractC18524y1 {

        /* renamed from: e */
        public final InterfaceC18485j f53301e;

        public C18185e(InterfaceC18485j interfaceC18485j) {
            this.f53301e = interfaceC18485j;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: v */
        public boolean mo58289v() {
            return false;
        }

        @Override // kotlinx.coroutines.AbstractC18524y1
        /* renamed from: w */
        public void mo58290w(Throwable th2) {
            this.f53301e.mo59281f(JobSupport.this, Unit.INSTANCE);
        }
    }

    public JobSupport(boolean z11) {
        this._state$volatile = z11 ? AbstractC18528z1.f53802g : AbstractC18528z1.f53801f;
    }

    /* renamed from: T0 */
    public static /* synthetic */ CancellationException m58217T0(JobSupport jobSupport, Throwable th2, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i11 & 1) != 0) {
            str = null;
        }
        return jobSupport.m58243S0(th2, str);
    }

    /* renamed from: A0 */
    public final Object m58220A0(Object obj) {
        Object objM58252X0;
        do {
            objM58252X0 = m58252X0(m58276o0(), obj);
            if (objM58252X0 == AbstractC18528z1.f53796a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, m58266h0(obj));
            }
        } while (objM58252X0 == AbstractC18528z1.f53798c);
        return objM58252X0;
    }

    /* renamed from: B0 */
    public String mo58221B0() {
        return AbstractC18456p0.m59194a(this);
    }

    /* renamed from: C0 */
    public final C18506u m58222C0(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.mo58970q()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m58969m();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.m58968l();
            if (!lockFreeLinkedListNode.mo58970q()) {
                if (lockFreeLinkedListNode instanceof C18506u) {
                    return (C18506u) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof C18226d2) {
                    return null;
                }
            }
        }
    }

    /* renamed from: E0 */
    public final void m58223E0(C18226d2 c18226d2, Throwable th2) throws Throwable {
        m58227I0(th2);
        c18226d2.m58963g(4);
        Object objM58967k = c18226d2.m58967k();
        Intrinsics.checkNotNull(objM58967k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM58968l = (LockFreeLinkedListNode) objM58967k; !Intrinsics.areEqual(lockFreeLinkedListNodeM58968l, c18226d2); lockFreeLinkedListNodeM58968l = lockFreeLinkedListNodeM58968l.m58968l()) {
            if ((lockFreeLinkedListNodeM58968l instanceof AbstractC18524y1) && ((AbstractC18524y1) lockFreeLinkedListNodeM58968l).mo58289v()) {
                try {
                    ((AbstractC18524y1) lockFreeLinkedListNodeM58968l).mo58290w(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        ExceptionsKt.addSuppressed(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeM58968l + " for " + this, th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo58279s0(completionHandlerException);
        }
        m58251X(th2);
    }

    /* renamed from: F0 */
    public final void m58224F0(C18226d2 c18226d2, Throwable th2) throws Throwable {
        c18226d2.m58963g(1);
        Object objM58967k = c18226d2.m58967k();
        Intrinsics.checkNotNull(objM58967k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM58968l = (LockFreeLinkedListNode) objM58967k; !Intrinsics.areEqual(lockFreeLinkedListNodeM58968l, c18226d2); lockFreeLinkedListNodeM58968l = lockFreeLinkedListNodeM58968l.m58968l()) {
            if (lockFreeLinkedListNodeM58968l instanceof AbstractC18524y1) {
                try {
                    ((AbstractC18524y1) lockFreeLinkedListNodeM58968l).mo58290w(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        ExceptionsKt.addSuppressed(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + lockFreeLinkedListNodeM58968l + " for " + this, th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo58279s0(completionHandlerException);
        }
    }

    /* renamed from: G0 */
    public final Object m58225G0(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof C18192b0) {
            throw ((C18192b0) obj2).f53312a;
        }
        return obj2;
    }

    /* renamed from: H0 */
    public final void m58226H0(InterfaceC18485j interfaceC18485j, Object obj) {
        Object objM58276o0;
        do {
            objM58276o0 = m58276o0();
            if (!(objM58276o0 instanceof InterfaceC18465r1)) {
                if (!(objM58276o0 instanceof C18192b0)) {
                    objM58276o0 = AbstractC18528z1.m59446h(objM58276o0);
                }
                interfaceC18485j.mo59279d(objM58276o0);
                return;
            }
        } while (m58239Q0(objM58276o0) < 0);
        interfaceC18485j.mo59280e(JobKt__JobKt.m58210m(this, false, new C18184d(interfaceC18485j), 1, null));
    }

    /* renamed from: I0 */
    public void m58227I0(Throwable th2) {
    }

    /* renamed from: J0 */
    public void mo58228J0(Object obj) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // kotlinx.coroutines.InterfaceC18383h2
    /* renamed from: K */
    public CancellationException mo58229K() {
        CancellationException cancellationExceptionM58298e;
        Object objM58276o0 = m58276o0();
        if (objM58276o0 instanceof C18183c) {
            cancellationExceptionM58298e = ((C18183c) objM58276o0).m58298e();
        } else if (objM58276o0 instanceof C18192b0) {
            cancellationExceptionM58298e = ((C18192b0) objM58276o0).f53312a;
        } else {
            if (objM58276o0 instanceof InterfaceC18465r1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM58276o0).toString());
            }
            cancellationExceptionM58298e = null;
        }
        CancellationException cancellationException = cancellationExceptionM58298e instanceof CancellationException ? cancellationExceptionM58298e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + m58241R0(objM58276o0), cancellationExceptionM58298e, this);
    }

    /* renamed from: K0 */
    public void mo58230K0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.q1] */
    /* renamed from: L0 */
    public final void m58231L0(C18231e1 c18231e1) {
        C18226d2 c18226d2 = new C18226d2();
        if (!c18231e1.isActive()) {
            c18226d2 = new C18461q1(c18226d2);
        }
        AbstractC1425a.m5639a(f53288a, this, c18231e1, c18226d2);
    }

    /* renamed from: M0 */
    public final void m58232M0(AbstractC18524y1 abstractC18524y1) {
        abstractC18524y1.m58962f(new C18226d2());
        AbstractC1425a.m5639a(f53288a, this, abstractC18524y1, abstractC18524y1.m58968l());
    }

    /* renamed from: N0 */
    public final void m58233N0(InterfaceC18485j interfaceC18485j, Object obj) {
        if (m58283w0()) {
            interfaceC18485j.mo59280e(JobKt__JobKt.m58210m(this, false, new C18185e(interfaceC18485j), 1, null));
        } else {
            interfaceC18485j.mo59279d(Unit.INSTANCE);
        }
    }

    /* renamed from: O */
    public final void m58234O(Throwable th2, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th3 = (Throwable) it.next();
            if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                ExceptionsKt.addSuppressed(th2, th3);
            }
        }
    }

    /* renamed from: O0 */
    public final void m58235O0(AbstractC18524y1 abstractC18524y1) {
        Object objM58276o0;
        do {
            objM58276o0 = m58276o0();
            if (!(objM58276o0 instanceof AbstractC18524y1)) {
                if (!(objM58276o0 instanceof InterfaceC18465r1) || ((InterfaceC18465r1) objM58276o0).mo58295b() == null) {
                    return;
                }
                abstractC18524y1.m58971r();
                return;
            }
            if (objM58276o0 != abstractC18524y1) {
                return;
            }
        } while (!AbstractC1425a.m5639a(f53288a, this, objM58276o0, AbstractC18528z1.f53802g));
    }

    /* renamed from: P */
    public void mo58236P(Object obj) {
    }

    /* renamed from: P0 */
    public final void m58237P0(InterfaceC18502t interfaceC18502t) {
        f53289b.set(this, interfaceC18502t);
    }

    /* renamed from: Q */
    public final Object m58238Q(Continuation continuation) throws Throwable {
        Object objM58276o0;
        do {
            objM58276o0 = m58276o0();
            if (!(objM58276o0 instanceof InterfaceC18465r1)) {
                if (objM58276o0 instanceof C18192b0) {
                    throw ((C18192b0) objM58276o0).f53312a;
                }
                return AbstractC18528z1.m59446h(objM58276o0);
            }
        } while (m58239Q0(objM58276o0) < 0);
        return m58240R(continuation);
    }

    /* renamed from: Q0 */
    public final int m58239Q0(Object obj) {
        if (obj instanceof C18231e1) {
            if (((C18231e1) obj).isActive()) {
                return 0;
            }
            if (!AbstractC1425a.m5639a(f53288a, this, obj, AbstractC18528z1.f53802g)) {
                return -1;
            }
            mo58230K0();
            return 1;
        }
        if (!(obj instanceof C18461q1)) {
            return 0;
        }
        if (!AbstractC1425a.m5639a(f53288a, this, obj, ((C18461q1) obj).mo58295b())) {
            return -1;
        }
        mo58230K0();
        return 1;
    }

    /* renamed from: R */
    public final Object m58240R(Continuation continuation) {
        C18181a c18181a = new C18181a(IntrinsicsKt.intercepted(continuation), this);
        c18181a.m59156I();
        AbstractC18459q.m59198a(c18181a, JobKt__JobKt.m58210m(this, false, new C18387i2(c18181a), 1, null));
        Object objM59153B = c18181a.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: R0 */
    public final String m58241R0(Object obj) {
        if (!(obj instanceof C18183c)) {
            return obj instanceof InterfaceC18465r1 ? ((InterfaceC18465r1) obj).isActive() ? "Active" : "New" : obj instanceof C18192b0 ? "Cancelled" : "Completed";
        }
        C18183c c18183c = (C18183c) obj;
        return c18183c.m58299i() ? "Cancelling" : c18183c.m58300j() ? "Completing" : "Active";
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: S */
    public final Object mo58242S(Continuation continuation) {
        if (m58283w0()) {
            Object objM58284x0 = m58284x0(continuation);
            return objM58284x0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58284x0 : Unit.INSTANCE;
        }
        AbstractC18520x1.m59422i(continuation.get$context());
        return Unit.INSTANCE;
    }

    /* renamed from: S0 */
    public final CancellationException m58243S0(Throwable th2, String str) {
        CancellationException jobCancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = mo58253Y();
            }
            jobCancellationException = new JobCancellationException(str, th2, this);
        }
        return jobCancellationException;
    }

    /* renamed from: T */
    public final boolean m58244T(Throwable th2) {
        return m58245U(th2);
    }

    /* renamed from: U */
    public final boolean m58245U(Object obj) throws Throwable {
        Object objM58285y0 = AbstractC18528z1.f53796a;
        if (mo58271k0() && (objM58285y0 = m58249W(obj)) == AbstractC18528z1.f53797b) {
            return true;
        }
        if (objM58285y0 == AbstractC18528z1.f53796a) {
            objM58285y0 = m58285y0(obj);
        }
        if (objM58285y0 == AbstractC18528z1.f53796a || objM58285y0 == AbstractC18528z1.f53797b) {
            return true;
        }
        if (objM58285y0 == AbstractC18528z1.f53799d) {
            return false;
        }
        mo58236P(objM58285y0);
        return true;
    }

    /* renamed from: U0 */
    public final String m58246U0() {
        return mo58221B0() + '{' + m58241R0(m58276o0()) + '}';
    }

    /* renamed from: V */
    public void mo58247V(Throwable th2) throws Throwable {
        m58245U(th2);
    }

    /* renamed from: V0 */
    public final boolean m58248V0(InterfaceC18465r1 interfaceC18465r1, Object obj) throws Throwable {
        if (!AbstractC1425a.m5639a(f53288a, this, interfaceC18465r1, AbstractC18528z1.m59445g(obj))) {
            return false;
        }
        m58227I0(null);
        mo58228J0(obj);
        m58258a0(interfaceC18465r1, obj);
        return true;
    }

    /* renamed from: W */
    public final Object m58249W(Object obj) {
        Object objM58252X0;
        do {
            Object objM58276o0 = m58276o0();
            if (!(objM58276o0 instanceof InterfaceC18465r1) || ((objM58276o0 instanceof C18183c) && ((C18183c) objM58276o0).m58300j())) {
                return AbstractC18528z1.f53796a;
            }
            objM58252X0 = m58252X0(objM58276o0, new C18192b0(m58262e0(obj), false, 2, null));
        } while (objM58252X0 == AbstractC18528z1.f53798c);
        return objM58252X0;
    }

    /* renamed from: W0 */
    public final boolean m58250W0(InterfaceC18465r1 interfaceC18465r1, Throwable th2) throws Throwable {
        C18226d2 c18226d2M58272l0 = m58272l0(interfaceC18465r1);
        if (c18226d2M58272l0 == null) {
            return false;
        }
        if (!AbstractC1425a.m5639a(f53288a, this, interfaceC18465r1, new C18183c(c18226d2M58272l0, false, th2))) {
            return false;
        }
        m58223E0(c18226d2M58272l0, th2);
        return true;
    }

    /* renamed from: X */
    public final boolean m58251X(Throwable th2) {
        if (mo58282v0()) {
            return true;
        }
        boolean z11 = th2 instanceof CancellationException;
        InterfaceC18502t interfaceC18502tM58275n0 = m58275n0();
        return (interfaceC18502tM58275n0 == null || interfaceC18502tM58275n0 == C18236f2.f53394a) ? z11 : interfaceC18502tM58275n0.mo58629c(th2) || z11;
    }

    /* renamed from: X0 */
    public final Object m58252X0(Object obj, Object obj2) {
        return !(obj instanceof InterfaceC18465r1) ? AbstractC18528z1.f53796a : ((!(obj instanceof C18231e1) && !(obj instanceof AbstractC18524y1)) || (obj instanceof C18506u) || (obj2 instanceof C18192b0)) ? m58254Y0((InterfaceC18465r1) obj, obj2) : m58248V0((InterfaceC18465r1) obj, obj2) ? obj2 : AbstractC18528z1.f53798c;
    }

    /* renamed from: Y */
    public String mo58253Y() {
        return "Job was cancelled";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* renamed from: Y0 */
    public final Object m58254Y0(InterfaceC18465r1 interfaceC18465r1, Object obj) throws Throwable {
        C18226d2 c18226d2M58272l0 = m58272l0(interfaceC18465r1);
        if (c18226d2M58272l0 == null) {
            return AbstractC18528z1.f53798c;
        }
        C18183c c18183c = interfaceC18465r1 instanceof C18183c ? (C18183c) interfaceC18465r1 : null;
        if (c18183c == null) {
            c18183c = new C18183c(c18226d2M58272l0, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (c18183c) {
            if (c18183c.m58300j()) {
                return AbstractC18528z1.f53796a;
            }
            c18183c.m58303m(true);
            if (c18183c != interfaceC18465r1 && !AbstractC1425a.m5639a(f53288a, this, interfaceC18465r1, c18183c)) {
                return AbstractC18528z1.f53798c;
            }
            boolean zM58299i = c18183c.m58299i();
            C18192b0 c18192b0 = obj instanceof C18192b0 ? (C18192b0) obj : null;
            if (c18192b0 != null) {
                c18183c.m58294a(c18192b0.f53312a);
            }
            ?? M58298e = zM58299i ? 0 : c18183c.m58298e();
            objectRef.element = M58298e;
            Unit unit = Unit.INSTANCE;
            if (M58298e != 0) {
                m58223E0(c18226d2M58272l0, M58298e);
            }
            C18506u c18506uM58222C0 = m58222C0(c18226d2M58272l0);
            if (c18506uM58222C0 != null && m58256Z0(c18183c, c18506uM58222C0, obj)) {
                return AbstractC18528z1.f53797b;
            }
            c18226d2M58272l0.m58963g(2);
            C18506u c18506uM58222C02 = m58222C0(c18226d2M58272l0);
            return (c18506uM58222C02 == null || !m58256Z0(c18183c, c18506uM58222C02, obj)) ? m58263f0(c18183c, obj) : AbstractC18528z1.f53797b;
        }
    }

    /* renamed from: Z */
    public boolean mo58255Z(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return m58245U(th2) && mo58270j0();
    }

    /* renamed from: Z0 */
    public final boolean m58256Z0(C18183c c18183c, C18506u c18506u, Object obj) {
        while (AbstractC18520x1.m59425l(c18506u.f53778e, false, new C18182b(this, c18183c, c18506u, obj)) == C18236f2.f53394a) {
            c18506u = m58222C0(c18506u);
            if (c18506u == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: a */
    public final Sequence mo58257a() {
        return SequencesKt.sequence(new JobSupport$children$1(this, null));
    }

    /* renamed from: a0 */
    public final void m58258a0(InterfaceC18465r1 interfaceC18465r1, Object obj) throws Throwable {
        InterfaceC18502t interfaceC18502tM58275n0 = m58275n0();
        if (interfaceC18502tM58275n0 != null) {
            interfaceC18502tM58275n0.mo8036a();
            m58237P0(C18236f2.f53394a);
        }
        C18192b0 c18192b0 = obj instanceof C18192b0 ? (C18192b0) obj : null;
        Throwable th2 = c18192b0 != null ? c18192b0.f53312a : null;
        if (!(interfaceC18465r1 instanceof AbstractC18524y1)) {
            C18226d2 c18226d2Mo58295b = interfaceC18465r1.mo58295b();
            if (c18226d2Mo58295b != null) {
                m58224F0(c18226d2Mo58295b, th2);
                return;
            }
            return;
        }
        try {
            ((AbstractC18524y1) interfaceC18465r1).mo58290w(th2);
        } catch (Throwable th3) {
            mo58279s0(new CompletionHandlerException("Exception in completion handler " + interfaceC18465r1 + " for " + this, th3));
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: b */
    public void mo58259b(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(mo58253Y(), null, this);
        }
        mo58247V(cancellationException);
    }

    /* renamed from: b0 */
    public final void m58260b0(C18183c c18183c, C18506u c18506u, Object obj) {
        C18506u c18506uM58222C0 = m58222C0(c18506u);
        if (c18506uM58222C0 == null || !m58256Z0(c18183c, c18506uM58222C0, obj)) {
            c18183c.mo58295b().m58963g(2);
            C18506u c18506uM58222C02 = m58222C0(c18506u);
            if (c18506uM58222C02 == null || !m58256Z0(c18183c, c18506uM58222C02, obj)) {
                mo58236P(m58263f0(c18183c, obj));
            }
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: d0 */
    public final InterfaceC18502t mo58261d0(InterfaceC18510v interfaceC18510v) {
        C18506u c18506u = new C18506u(interfaceC18510v);
        c18506u.m59432x(this);
        while (true) {
            Object objM58276o0 = m58276o0();
            if (objM58276o0 instanceof C18231e1) {
                C18231e1 c18231e1 = (C18231e1) objM58276o0;
                if (!c18231e1.isActive()) {
                    m58231L0(c18231e1);
                } else if (AbstractC1425a.m5639a(f53288a, this, objM58276o0, c18506u)) {
                    return c18506u;
                }
            } else {
                if (!(objM58276o0 instanceof InterfaceC18465r1)) {
                    Object objM58276o02 = m58276o0();
                    C18192b0 c18192b0 = objM58276o02 instanceof C18192b0 ? (C18192b0) objM58276o02 : null;
                    c18506u.mo58290w(c18192b0 != null ? c18192b0.f53312a : null);
                    return C18236f2.f53394a;
                }
                C18226d2 c18226d2Mo58295b = ((InterfaceC18465r1) objM58276o0).mo58295b();
                if (c18226d2Mo58295b != null) {
                    if (!c18226d2Mo58295b.m58960d(c18506u, 7)) {
                        boolean zM58960d = c18226d2Mo58295b.m58960d(c18506u, 3);
                        Object objM58276o03 = m58276o0();
                        if (objM58276o03 instanceof C18183c) {
                            thM58298e = ((C18183c) objM58276o03).m58298e();
                        } else {
                            C18192b0 c18192b02 = objM58276o03 instanceof C18192b0 ? (C18192b0) objM58276o03 : null;
                            if (c18192b02 != null) {
                                thM58298e = c18192b02.f53312a;
                            }
                        }
                        c18506u.mo58290w(thM58298e);
                        if (!zM58960d) {
                            return C18236f2.f53394a;
                        }
                    }
                    return c18506u;
                }
                Intrinsics.checkNotNull(objM58276o0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m58232M0((AbstractC18524y1) objM58276o0);
            }
        }
    }

    /* renamed from: e0 */
    public final Throwable m58262e0(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new JobCancellationException(mo58253Y(), null, this) : th2;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC18383h2) obj).mo58229K();
    }

    /* renamed from: f0 */
    public final Object m58263f0(C18183c c18183c, Object obj) throws Throwable {
        boolean zM58299i;
        Throwable thM58268i0;
        C18192b0 c18192b0 = obj instanceof C18192b0 ? (C18192b0) obj : null;
        Throwable th2 = c18192b0 != null ? c18192b0.f53312a : null;
        synchronized (c18183c) {
            zM58299i = c18183c.m58299i();
            List listM58302l = c18183c.m58302l(th2);
            thM58268i0 = m58268i0(c18183c, listM58302l);
            if (thM58268i0 != null) {
                m58234O(thM58268i0, listM58302l);
            }
        }
        if (thM58268i0 != null && thM58268i0 != th2) {
            obj = new C18192b0(thM58268i0, false, 2, null);
        }
        if (thM58268i0 != null && (m58251X(thM58268i0) || mo58277r0(thM58268i0))) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C18192b0) obj).m58323c();
        }
        if (!zM58299i) {
            m58227I0(thM58268i0);
        }
        mo58228J0(obj);
        AbstractC1425a.m5639a(f53288a, this, c18183c, AbstractC18528z1.m59445g(obj));
        m58258a0(c18183c, obj);
        return obj;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return InterfaceC18512v1.a.m59397b(this, obj, function2);
    }

    /* renamed from: g0 */
    public final Object m58264g0() throws Throwable {
        Object objM58276o0 = m58276o0();
        if (objM58276o0 instanceof InterfaceC18465r1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objM58276o0 instanceof C18192b0) {
            throw ((C18192b0) objM58276o0).f53312a;
        }
        return AbstractC18528z1.m59446h(objM58276o0);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return InterfaceC18512v1.a.m59398c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return InterfaceC18512v1.f53781m0;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: h */
    public final boolean mo58265h() {
        return !(m58276o0() instanceof InterfaceC18465r1);
    }

    /* renamed from: h0 */
    public final Throwable m58266h0(Object obj) {
        C18192b0 c18192b0 = obj instanceof C18192b0 ? (C18192b0) obj : null;
        if (c18192b0 != null) {
            return c18192b0.f53312a;
        }
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: i */
    public final InterfaceC18193b1 mo58267i(boolean z11, boolean z12, Function1 function1) {
        return m58281u0(z12, z11 ? new C18504t1(function1) : new C18508u1(function1));
    }

    /* renamed from: i0 */
    public final Throwable m58268i0(C18183c c18183c, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (c18183c.m58299i()) {
                return new JobCancellationException(mo58253Y(), null, this);
            }
            return null;
        }
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) list.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th4 = (Throwable) next2;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    public boolean isActive() {
        Object objM58276o0 = m58276o0();
        return (objM58276o0 instanceof InterfaceC18465r1) && ((InterfaceC18465r1) objM58276o0).isActive();
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    public final boolean isCancelled() {
        Object objM58276o0 = m58276o0();
        if (objM58276o0 instanceof C18192b0) {
            return true;
        }
        return (objM58276o0 instanceof C18183c) && ((C18183c) objM58276o0).m58299i();
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: j */
    public final CancellationException mo58269j() {
        Object objM58276o0 = m58276o0();
        if (!(objM58276o0 instanceof C18183c)) {
            if (objM58276o0 instanceof InterfaceC18465r1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM58276o0 instanceof C18192b0) {
                return m58217T0(this, ((C18192b0) objM58276o0).f53312a, null, 1, null);
            }
            return new JobCancellationException(AbstractC18456p0.m59194a(this) + " has completed normally", null, this);
        }
        Throwable thM58298e = ((C18183c) objM58276o0).m58298e();
        if (thM58298e != null) {
            CancellationException cancellationExceptionM58243S0 = m58243S0(thM58298e, AbstractC18456p0.m59194a(this) + " is cancelling");
            if (cancellationExceptionM58243S0 != null) {
                return cancellationExceptionM58243S0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* renamed from: j0 */
    public boolean mo58270j0() {
        return true;
    }

    /* renamed from: k0 */
    public boolean mo58271k0() {
        return false;
    }

    /* renamed from: l0 */
    public final C18226d2 m58272l0(InterfaceC18465r1 interfaceC18465r1) {
        C18226d2 c18226d2Mo58295b = interfaceC18465r1.mo58295b();
        if (c18226d2Mo58295b != null) {
            return c18226d2Mo58295b;
        }
        if (interfaceC18465r1 instanceof C18231e1) {
            return new C18226d2();
        }
        if (interfaceC18465r1 instanceof AbstractC18524y1) {
            m58232M0((AbstractC18524y1) interfaceC18465r1);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC18465r1).toString());
    }

    @Override // kotlinx.coroutines.InterfaceC18510v
    /* renamed from: m */
    public final void mo58273m(InterfaceC18383h2 interfaceC18383h2) throws Throwable {
        m58245U(interfaceC18383h2);
    }

    /* renamed from: m0 */
    public InterfaceC18512v1 m58274m0() {
        InterfaceC18502t interfaceC18502tM58275n0 = m58275n0();
        if (interfaceC18502tM58275n0 != null) {
            return interfaceC18502tM58275n0.getParent();
        }
        return null;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return InterfaceC18512v1.a.m59399d(this, key);
    }

    /* renamed from: n0 */
    public final InterfaceC18502t m58275n0() {
        return (InterfaceC18502t) f53289b.get(this);
    }

    /* renamed from: o0 */
    public final Object m58276o0() {
        return f53288a.get(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return InterfaceC18512v1.a.m59400e(this, coroutineContext);
    }

    /* renamed from: r0 */
    public boolean mo58277r0(Throwable th2) {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    /* renamed from: s */
    public final InterfaceC18193b1 mo58278s(Function1 function1) {
        return m58281u0(true, new C18508u1(function1));
    }

    @Override // kotlinx.coroutines.InterfaceC18512v1
    public final boolean start() {
        int iM58239Q0;
        do {
            iM58239Q0 = m58239Q0(m58276o0());
            if (iM58239Q0 == 0) {
                return false;
            }
        } while (iM58239Q0 != 1);
        return true;
    }

    /* renamed from: t0 */
    public final void m58280t0(InterfaceC18512v1 interfaceC18512v1) {
        if (interfaceC18512v1 == null) {
            m58237P0(C18236f2.f53394a);
            return;
        }
        interfaceC18512v1.start();
        InterfaceC18502t interfaceC18502tMo58261d0 = interfaceC18512v1.mo58261d0(this);
        m58237P0(interfaceC18502tMo58261d0);
        if (mo58265h()) {
            interfaceC18502tMo58261d0.mo8036a();
            m58237P0(C18236f2.f53394a);
        }
    }

    public String toString() {
        return m58246U0() + '@' + AbstractC18456p0.m59195b(this);
    }

    /* renamed from: u0 */
    public final InterfaceC18193b1 m58281u0(boolean z11, AbstractC18524y1 abstractC18524y1) {
        boolean z12;
        boolean zM58960d;
        abstractC18524y1.m59432x(this);
        while (true) {
            Object objM58276o0 = m58276o0();
            z12 = true;
            if (!(objM58276o0 instanceof C18231e1)) {
                if (!(objM58276o0 instanceof InterfaceC18465r1)) {
                    z12 = false;
                    break;
                }
                InterfaceC18465r1 interfaceC18465r1 = (InterfaceC18465r1) objM58276o0;
                C18226d2 c18226d2Mo58295b = interfaceC18465r1.mo58295b();
                if (c18226d2Mo58295b == null) {
                    Intrinsics.checkNotNull(objM58276o0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m58232M0((AbstractC18524y1) objM58276o0);
                } else {
                    if (abstractC18524y1.mo58289v()) {
                        C18183c c18183c = interfaceC18465r1 instanceof C18183c ? (C18183c) interfaceC18465r1 : null;
                        Throwable thM58298e = c18183c != null ? c18183c.m58298e() : null;
                        if (thM58298e != null) {
                            if (z11) {
                                abstractC18524y1.mo58290w(thM58298e);
                            }
                            return C18236f2.f53394a;
                        }
                        zM58960d = c18226d2Mo58295b.m58960d(abstractC18524y1, 5);
                    } else {
                        zM58960d = c18226d2Mo58295b.m58960d(abstractC18524y1, 1);
                    }
                    if (zM58960d) {
                        break;
                    }
                }
            } else {
                C18231e1 c18231e1 = (C18231e1) objM58276o0;
                if (!c18231e1.isActive()) {
                    m58231L0(c18231e1);
                } else if (AbstractC1425a.m5639a(f53288a, this, objM58276o0, abstractC18524y1)) {
                    break;
                }
            }
        }
        if (z12) {
            return abstractC18524y1;
        }
        if (z11) {
            Object objM58276o02 = m58276o0();
            C18192b0 c18192b0 = objM58276o02 instanceof C18192b0 ? (C18192b0) objM58276o02 : null;
            abstractC18524y1.mo58290w(c18192b0 != null ? c18192b0.f53312a : null);
        }
        return C18236f2.f53394a;
    }

    /* renamed from: v0 */
    public boolean mo58282v0() {
        return false;
    }

    /* renamed from: w0 */
    public final boolean m58283w0() {
        Object objM58276o0;
        do {
            objM58276o0 = m58276o0();
            if (!(objM58276o0 instanceof InterfaceC18465r1)) {
                return false;
            }
        } while (m58239Q0(objM58276o0) < 0);
        return true;
    }

    /* renamed from: x0 */
    public final Object m58284x0(Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        AbstractC18459q.m59198a(c18451o, JobKt__JobKt.m58210m(this, false, new C18434j2(c18451o), 1, null));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
    }

    /* renamed from: y0 */
    public final Object m58285y0(Object obj) throws Throwable {
        Throwable thM58262e0 = null;
        while (true) {
            Object objM58276o0 = m58276o0();
            if (objM58276o0 instanceof C18183c) {
                synchronized (objM58276o0) {
                    if (((C18183c) objM58276o0).m58301k()) {
                        return AbstractC18528z1.f53799d;
                    }
                    boolean zM58299i = ((C18183c) objM58276o0).m58299i();
                    if (obj != null || !zM58299i) {
                        if (thM58262e0 == null) {
                            thM58262e0 = m58262e0(obj);
                        }
                        ((C18183c) objM58276o0).m58294a(thM58262e0);
                    }
                    Throwable thM58298e = zM58299i ? null : ((C18183c) objM58276o0).m58298e();
                    if (thM58298e != null) {
                        m58223E0(((C18183c) objM58276o0).mo58295b(), thM58298e);
                    }
                    return AbstractC18528z1.f53796a;
                }
            }
            if (!(objM58276o0 instanceof InterfaceC18465r1)) {
                return AbstractC18528z1.f53799d;
            }
            if (thM58262e0 == null) {
                thM58262e0 = m58262e0(obj);
            }
            InterfaceC18465r1 interfaceC18465r1 = (InterfaceC18465r1) objM58276o0;
            if (!interfaceC18465r1.isActive()) {
                Object objM58252X0 = m58252X0(objM58276o0, new C18192b0(thM58262e0, false, 2, null));
                if (objM58252X0 == AbstractC18528z1.f53796a) {
                    throw new IllegalStateException(("Cannot happen in " + objM58276o0).toString());
                }
                if (objM58252X0 != AbstractC18528z1.f53798c) {
                    return objM58252X0;
                }
            } else if (m58250W0(interfaceC18465r1, thM58262e0)) {
                return AbstractC18528z1.f53796a;
            }
        }
    }

    /* renamed from: z0 */
    public final boolean m58286z0(Object obj) {
        Object objM58252X0;
        do {
            objM58252X0 = m58252X0(m58276o0(), obj);
            if (objM58252X0 == AbstractC18528z1.f53796a) {
                return false;
            }
            if (objM58252X0 == AbstractC18528z1.f53797b) {
                return true;
            }
        } while (objM58252X0 == AbstractC18528z1.f53798c);
        mo58236P(objM58252X0);
        return true;
    }

    /* renamed from: s0 */
    public void mo58279s0(Throwable th2) throws Throwable {
        throw th2;
    }
}
