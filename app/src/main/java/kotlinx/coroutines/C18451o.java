package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractC1425a;
import com.p125uc.webview.export.extension.UCCore;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18439l;
import kotlinx.coroutines.internal.AbstractC18430z;
import kotlinx.coroutines.internal.C18394c0;
import kotlinx.coroutines.internal.C18403h;

/* renamed from: kotlinx.coroutines.o */
/* loaded from: classes3.dex */
public class C18451o extends AbstractC18515w0 implements InterfaceC18443m, CoroutineStackFrame, InterfaceC18190a3 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53669f = AtomicIntegerFieldUpdater.newUpdater(C18451o.class, "_decisionAndIndex$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53670g = AtomicReferenceFieldUpdater.newUpdater(C18451o.class, Object.class, "_state$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53671h = AtomicReferenceFieldUpdater.newUpdater(C18451o.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d */
    public final Continuation f53672d;

    /* renamed from: e */
    public final CoroutineContext f53673e;

    public C18451o(Continuation continuation, int i11) {
        super(i11);
        this.f53672d = continuation;
        this.f53673e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C18223d.f53375a;
    }

    /* renamed from: S */
    public static final Unit m59148S(Function1 function1, Throwable th2, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th2);
        return Unit.INSTANCE;
    }

    /* renamed from: U */
    public static /* synthetic */ void m59149U(C18451o c18451o, Object obj, int i11, Function3 function3, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i12 & 4) != 0) {
            function3 = null;
        }
        c18451o.m59165T(obj, i11, function3);
    }

    /* renamed from: W */
    private final boolean m59150W() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53669f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f53669f.compareAndSet(this, i11, UCCore.VERIFY_POLICY_QUICK + (536870911 & i11)));
        return true;
    }

    /* renamed from: Y */
    private final boolean m59151Y() {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53669f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f53669f.compareAndSet(this, i11, UCCore.VERIFY_POLICY_PAK_QUICK + (536870911 & i11)));
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: A */
    public Object mo59126A(Object obj, Object obj2, Function3 function3) {
        return m59167X(obj, obj2, function3);
    }

    /* renamed from: B */
    public final Object m59153B() {
        InterfaceC18512v1 interfaceC18512v1;
        boolean zM59160M = m59160M();
        if (m59151Y()) {
            if (m59179z() == null) {
                m59157J();
            }
            if (zM59160M) {
                m59163Q();
            }
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (zM59160M) {
            m59163Q();
        }
        Object objM59154C = m59154C();
        if (objM59154C instanceof C18192b0) {
            throw ((C18192b0) objM59154C).f53312a;
        }
        if (!AbstractC18519x0.m59410b(this.f53786c) || (interfaceC18512v1 = (InterfaceC18512v1) getContext().get(InterfaceC18512v1.f53781m0)) == null || interfaceC18512v1.isActive()) {
            return mo59170e(objM59154C);
        }
        CancellationException cancellationExceptionMo58269j = interfaceC18512v1.mo58269j();
        mo59168a(objM59154C, cancellationExceptionMo58269j);
        throw cancellationExceptionMo58269j;
    }

    /* renamed from: C */
    public final Object m59154C() {
        return f53670g.get(this);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: D */
    public void mo59127D(Object obj) {
        m59178v(this.f53786c);
    }

    /* renamed from: E */
    public final String m59155E() {
        Object objM59154C = m59154C();
        return objM59154C instanceof InterfaceC18379g2 ? "Active" : objM59154C instanceof C18463r ? "Cancelled" : "Completed";
    }

    /* renamed from: I */
    public void m59156I() {
        InterfaceC18193b1 interfaceC18193b1M59157J = m59157J();
        if (interfaceC18193b1M59157J != null && mo59128h()) {
            interfaceC18193b1M59157J.mo8036a();
            f53671h.set(this, C18236f2.f53394a);
        }
    }

    /* renamed from: J */
    public final InterfaceC18193b1 m59157J() {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) getContext().get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 == null) {
            return null;
        }
        InterfaceC18193b1 interfaceC18193b1M58210m = JobKt__JobKt.m58210m(interfaceC18512v1, false, new C18467s(this), 1, null);
        AbstractC1425a.m5639a(f53671h, this, null, interfaceC18193b1M58210m);
        return interfaceC18193b1M58210m;
    }

    /* renamed from: K */
    public final void m59158K(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53670g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C18223d) {
                if (AbstractC1425a.m5639a(f53670g, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC18439l) || (obj2 instanceof AbstractC18430z)) {
                m59161N(obj, obj2);
            } else {
                if (obj2 instanceof C18192b0) {
                    C18192b0 c18192b0 = (C18192b0) obj2;
                    if (!c18192b0.m58323c()) {
                        m59161N(obj, obj2);
                    }
                    if (obj2 instanceof C18463r) {
                        Throwable th2 = c18192b0.f53312a;
                        if (obj instanceof InterfaceC18439l) {
                            m59172k((InterfaceC18439l) obj, th2);
                            return;
                        } else {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m59174r((AbstractC18430z) obj, th2);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof C18187a0) {
                    C18187a0 c18187a0 = (C18187a0) obj2;
                    if (c18187a0.f53305b != null) {
                        m59161N(obj, obj2);
                    }
                    if (obj instanceof AbstractC18430z) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC18439l interfaceC18439l = (InterfaceC18439l) obj;
                    if (c18187a0.m58318c()) {
                        m59172k(interfaceC18439l, c18187a0.f53308e);
                        return;
                    } else {
                        if (AbstractC1425a.m5639a(f53670g, this, obj2, C18187a0.m58316b(c18187a0, null, interfaceC18439l, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof AbstractC18430z) {
                        return;
                    }
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (AbstractC1425a.m5639a(f53670g, this, obj2, new C18187a0(obj2, (InterfaceC18439l) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: L */
    public final void m59159L(InterfaceC18439l interfaceC18439l) {
        m59158K(interfaceC18439l);
    }

    /* renamed from: M */
    public final boolean m59160M() {
        if (!AbstractC18519x0.m59411c(this.f53786c)) {
            return false;
        }
        Continuation continuation = this.f53672d;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C18403h) continuation).m59024s();
    }

    /* renamed from: N */
    public final void m59161N(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* renamed from: O */
    public String mo58287O() {
        return "CancellableContinuation";
    }

    /* renamed from: P */
    public final void m59162P(Throwable th2) {
        if (m59175s(th2)) {
            return;
        }
        mo59133q(th2);
        m59177u();
    }

    /* renamed from: Q */
    public final void m59163Q() {
        Throwable thM59027v;
        Continuation continuation = this.f53672d;
        C18403h c18403h = continuation instanceof C18403h ? (C18403h) continuation : null;
        if (c18403h == null || (thM59027v = c18403h.m59027v(this)) == null) {
            return;
        }
        m59176t();
        mo59133q(thM59027v);
    }

    /* renamed from: R */
    public final boolean m59164R() {
        Object obj = f53670g.get(this);
        if ((obj instanceof C18187a0) && ((C18187a0) obj).f53307d != null) {
            m59176t();
            return false;
        }
        f53669f.set(this, 536870911);
        f53670g.set(this, C18223d.f53375a);
        return true;
    }

    /* renamed from: T */
    public final void m59165T(Object obj, int i11, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53670g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC18379g2)) {
                Object obj3 = obj;
                Function3 function32 = function3;
                if (obj2 instanceof C18463r) {
                    C18463r c18463r = (C18463r) obj2;
                    if (c18463r.m59212e()) {
                        if (function32 != null) {
                            m59173m(function32, c18463r.f53312a, obj3);
                            return;
                        }
                        return;
                    }
                }
                m59171j(obj3);
                throw new KotlinNothingValueException();
            }
            Object obj4 = obj;
            int i12 = i11;
            Function3 function33 = function3;
            if (AbstractC1425a.m5639a(f53670g, this, obj2, m59166V((InterfaceC18379g2) obj2, obj4, i12, function33, null))) {
                m59177u();
                m59178v(i12);
                return;
            } else {
                obj = obj4;
                i11 = i12;
                function3 = function33;
            }
        }
    }

    /* renamed from: V */
    public final Object m59166V(InterfaceC18379g2 interfaceC18379g2, Object obj, int i11, Function3 function3, Object obj2) {
        if (obj instanceof C18192b0) {
            return obj;
        }
        if ((AbstractC18519x0.m59410b(i11) || obj2 != null) && !(function3 == null && !(interfaceC18379g2 instanceof InterfaceC18439l) && obj2 == null)) {
            return new C18187a0(obj, interfaceC18379g2 instanceof InterfaceC18439l ? (InterfaceC18439l) interfaceC18379g2 : null, function3, obj2, null, 16, null);
        }
        return obj;
    }

    /* renamed from: X */
    public final C18394c0 m59167X(Object obj, Object obj2, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53670g;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC18379g2)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C18187a0) && obj4 != null && ((C18187a0) obj3).f53307d == obj4) {
                    return AbstractC18455p.f53674a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            Function3 function32 = function3;
            if (AbstractC1425a.m5639a(f53670g, this, obj3, m59166V((InterfaceC18379g2) obj3, obj5, this.f53786c, function32, obj6))) {
                m59177u();
                return AbstractC18455p.f53674a;
            }
            obj = obj5;
            function3 = function32;
            obj2 = obj6;
        }
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: a */
    public void mo59168a(Object obj, Throwable th2) {
        Throwable th3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53670g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC18379g2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C18192b0) {
                return;
            }
            if (obj2 instanceof C18187a0) {
                C18187a0 c18187a0 = (C18187a0) obj2;
                if (c18187a0.m58318c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th4 = th2;
                th3 = th4;
                if (AbstractC1425a.m5639a(f53670g, this, obj2, C18187a0.m58316b(c18187a0, null, null, null, null, th4, 15, null))) {
                    c18187a0.m58319d(this, th3);
                    return;
                }
            } else {
                th3 = th2;
                if (AbstractC1425a.m5639a(f53670g, this, obj2, new C18187a0(obj2, null, null, null, th3, 14, null))) {
                    return;
                }
            }
            th2 = th3;
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18190a3
    /* renamed from: b */
    public void mo58320b(AbstractC18430z abstractC18430z, int i11) {
        int i12;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53669f;
        do {
            i12 = atomicIntegerFieldUpdater.get(this);
            if ((i12 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i12, ((i12 >> 29) << 29) + i11));
        m59158K(abstractC18430z);
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: c */
    public final Continuation mo59018c() {
        return this.f53672d;
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: d */
    public Throwable mo59169d(Object obj) {
        Throwable thMo59169d = super.mo59169d(obj);
        if (thMo59169d != null) {
            return thMo59169d;
        }
        return null;
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: e */
    public Object mo59170e(Object obj) {
        return obj instanceof C18187a0 ? ((C18187a0) obj).f53304a : obj;
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: g */
    public Object mo59019g() {
        return m59154C();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53672d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.f53673e;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: h */
    public boolean mo59128h() {
        return !(m59154C() instanceof InterfaceC18379g2);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    public boolean isActive() {
        return m59154C() instanceof InterfaceC18379g2;
    }

    /* renamed from: j */
    public final Void m59171j(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    /* renamed from: k */
    public final void m59172k(InterfaceC18439l interfaceC18439l, Throwable th2) {
        try {
            interfaceC18439l.mo58328c(th2);
        } catch (Throwable th3) {
            AbstractC18436k0.m59122a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: l */
    public void mo59129l(Function1 function1) {
        AbstractC18459q.m59200c(this, new InterfaceC18439l.a(function1));
    }

    /* renamed from: m */
    public final void m59173m(Function3 function3, Throwable th2, Object obj) {
        try {
            function3.invoke(th2, obj, getContext());
        } catch (Throwable th3) {
            AbstractC18436k0.m59122a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: n */
    public Object mo59130n(Throwable th2) {
        return m59167X(new C18192b0(th2, false, 2, null), null, null);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: o */
    public void mo59131o(AbstractC18385i0 abstractC18385i0, Throwable th2) {
        Continuation continuation = this.f53672d;
        C18403h c18403h = continuation instanceof C18403h ? (C18403h) continuation : null;
        m59149U(this, new C18192b0(th2, false, 2, null), (c18403h != null ? c18403h.f53605d : null) == abstractC18385i0 ? 4 : this.f53786c, null, 4, null);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: p */
    public void mo59132p(Object obj, final Function1 function1) {
        m59165T(obj, this.f53786c, function1 != null ? new Function3() { // from class: kotlinx.coroutines.n
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return C18451o.m59148S(function1, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        } : null);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: q */
    public boolean mo59133q(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53670g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC18379g2)) {
                return false;
            }
        } while (!AbstractC1425a.m5639a(f53670g, this, obj, new C18463r(this, th2, (obj instanceof InterfaceC18439l) || (obj instanceof AbstractC18430z))));
        InterfaceC18379g2 interfaceC18379g2 = (InterfaceC18379g2) obj;
        if (interfaceC18379g2 instanceof InterfaceC18439l) {
            m59172k((InterfaceC18439l) obj, th2);
        } else if (interfaceC18379g2 instanceof AbstractC18430z) {
            m59174r((AbstractC18430z) obj, th2);
        }
        m59177u();
        m59178v(this.f53786c);
        return true;
    }

    /* renamed from: r */
    public final void m59174r(AbstractC18430z abstractC18430z, Throwable th2) {
        int i11 = f53669f.get(this) & 536870911;
        if (i11 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC18430z.mo58568s(i11, th2, getContext());
        } catch (Throwable th3) {
            AbstractC18436k0.m59122a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        m59149U(this, AbstractC18197c0.m58327c(obj, this), this.f53786c, null, 4, null);
    }

    /* renamed from: s */
    public final boolean m59175s(Throwable th2) {
        if (!m59160M()) {
            return false;
        }
        Continuation continuation = this.f53672d;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C18403h) continuation).m59025t(th2);
    }

    /* renamed from: t */
    public final void m59176t() {
        InterfaceC18193b1 interfaceC18193b1M59179z = m59179z();
        if (interfaceC18193b1M59179z == null) {
            return;
        }
        interfaceC18193b1M59179z.mo8036a();
        f53671h.set(this, C18236f2.f53394a);
    }

    public String toString() {
        return mo58287O() + '(' + AbstractC18456p0.m59196c(this.f53672d) + "){" + m59155E() + "}@" + AbstractC18456p0.m59195b(this);
    }

    /* renamed from: u */
    public final void m59177u() {
        if (m59160M()) {
            return;
        }
        m59176t();
    }

    /* renamed from: v */
    public final void m59178v(int i11) {
        if (m59150W()) {
            return;
        }
        AbstractC18519x0.m59409a(this, i11);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: w */
    public void mo59134w(Object obj, Function3 function3) {
        m59165T(obj, this.f53786c, function3);
    }

    @Override // kotlinx.coroutines.InterfaceC18443m
    /* renamed from: x */
    public void mo59135x(AbstractC18385i0 abstractC18385i0, Object obj) {
        Continuation continuation = this.f53672d;
        C18403h c18403h = continuation instanceof C18403h ? (C18403h) continuation : null;
        m59149U(this, obj, (c18403h != null ? c18403h.f53605d : null) == abstractC18385i0 ? 4 : this.f53786c, null, 4, null);
    }

    /* renamed from: y */
    public Throwable mo58288y(InterfaceC18512v1 interfaceC18512v1) {
        return interfaceC18512v1.mo58269j();
    }

    /* renamed from: z */
    public final InterfaceC18193b1 m59179z() {
        return (InterfaceC18193b1) f53671h.get(this);
    }
}
