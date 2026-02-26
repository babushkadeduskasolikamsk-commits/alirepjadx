package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractC1425a;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18197c0;
import kotlinx.coroutines.AbstractC18235f1;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18456p0;
import kotlinx.coroutines.AbstractC18515w0;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.C18462q2;
import kotlinx.coroutines.InterfaceC18443m;

/* renamed from: kotlinx.coroutines.internal.h */
/* loaded from: classes3.dex */
public final class C18403h extends AbstractC18515w0 implements CoroutineStackFrame, Continuation {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53604h = AtomicReferenceFieldUpdater.newUpdater(C18403h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d */
    public final AbstractC18385i0 f53605d;

    /* renamed from: e */
    public final Continuation f53606e;

    /* renamed from: f */
    public Object f53607f;

    /* renamed from: g */
    public final Object f53608g;

    public C18403h(AbstractC18385i0 abstractC18385i0, Continuation continuation) {
        super(-1);
        this.f53605d = abstractC18385i0;
        this.f53606e = continuation;
        this.f53607f = AbstractC18405i.f53609a;
        this.f53608g = AbstractC18408j0.m59042g(get$context());
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: c */
    public Continuation mo59018c() {
        return this;
    }

    @Override // kotlinx.coroutines.AbstractC18515w0
    /* renamed from: g */
    public Object mo59019g() {
        Object obj = this.f53607f;
        this.f53607f = AbstractC18405i.f53609a;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f53606e;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    /* renamed from: getContext */
    public CoroutineContext get$context() {
        return this.f53606e.get$context();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* renamed from: i */
    public final void m59020i() {
        while (f53604h.get(this) == AbstractC18405i.f53610b) {
        }
    }

    /* renamed from: j */
    public final C18451o m59021j() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53604h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f53604h.set(this, AbstractC18405i.f53610b);
                return null;
            }
            if (obj instanceof C18451o) {
                if (AbstractC1425a.m5639a(f53604h, this, obj, AbstractC18405i.f53610b)) {
                    return (C18451o) obj;
                }
            } else if (obj != AbstractC18405i.f53610b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* renamed from: k */
    public final void m59022k(CoroutineContext coroutineContext, Object obj) {
        this.f53607f = obj;
        this.f53786c = 1;
        this.f53605d.mo58952q0(coroutineContext, this);
    }

    /* renamed from: m */
    public final C18451o m59023m() {
        Object obj = f53604h.get(this);
        if (obj instanceof C18451o) {
            return (C18451o) obj;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        Object objM58326b = AbstractC18197c0.m58326b(obj);
        if (AbstractC18405i.m59031d(this.f53605d, get$context())) {
            this.f53607f = objM58326b;
            this.f53786c = 0;
            AbstractC18405i.m59030c(this.f53605d, get$context(), this);
            return;
        }
        AbstractC18235f1 abstractC18235f1M59208b = C18462q2.f53679a.m59208b();
        if (abstractC18235f1M59208b.m58623W0()) {
            this.f53607f = objM58326b;
            this.f53786c = 0;
            abstractC18235f1M59208b.m58620F0(this);
            return;
        }
        abstractC18235f1M59208b.m58622Q0(true);
        try {
            CoroutineContext context = get$context();
            Object objM59044i = AbstractC18408j0.m59044i(context, this.f53608g);
            try {
                this.f53606e.resumeWith(obj);
                Unit unit = Unit.INSTANCE;
                while (abstractC18235f1M59208b.m58626f1()) {
                }
            } finally {
                AbstractC18408j0.m59041f(context, objM59044i);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: s */
    public final boolean m59024s() {
        return f53604h.get(this) != null;
    }

    /* renamed from: t */
    public final boolean m59025t(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53604h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C18394c0 c18394c0 = AbstractC18405i.f53610b;
            if (Intrinsics.areEqual(obj, c18394c0)) {
                if (AbstractC1425a.m5639a(f53604h, this, c18394c0, th2)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (AbstractC1425a.m5639a(f53604h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f53605d + AVFSCacheConstants.COMMA_SEP + AbstractC18456p0.m59196c(this.f53606e) + ']';
    }

    /* renamed from: u */
    public final void m59026u() {
        m59020i();
        C18451o c18451oM59023m = m59023m();
        if (c18451oM59023m != null) {
            c18451oM59023m.m59176t();
        }
    }

    /* renamed from: v */
    public final Throwable m59027v(InterfaceC18443m interfaceC18443m) {
        C18394c0 c18394c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53604h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c18394c0 = AbstractC18405i.f53610b;
            if (obj != c18394c0) {
                if (obj instanceof Throwable) {
                    if (AbstractC1425a.m5639a(f53604h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!AbstractC1425a.m5639a(f53604h, this, c18394c0, interfaceC18443m));
        return null;
    }
}
