package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18456p0;
import kotlinx.coroutines.AbstractC18459q;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18190a3;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.internal.AbstractC18430z;
import kotlinx.coroutines.selects.InterfaceC18485j;
import kotlinx.coroutines.selects.InterfaceC18486k;
import kotlinx.coroutines.sync.C18497f;

/* renamed from: kotlinx.coroutines.sync.f */
/* loaded from: classes3.dex */
public class C18497f extends SemaphoreAndMutexImpl implements InterfaceC18492a {

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53763i = AtomicReferenceFieldUpdater.newUpdater(C18497f.class, Object.class, "owner$volatile");

    /* renamed from: h */
    public final Function3 f53764h;
    private volatile /* synthetic */ Object owner$volatile;

    /* renamed from: kotlinx.coroutines.sync.f$a */
    public final class a implements InterfaceC18443m, InterfaceC18190a3 {

        /* renamed from: a */
        public final C18451o f53765a;

        /* renamed from: b */
        public final Object f53766b;

        public a(C18451o c18451o, Object obj) {
            this.f53765a = c18451o;
            this.f53766b = obj;
        }

        /* renamed from: f */
        public static final Unit m59376f(C18497f c18497f, a aVar, Throwable th2) {
            c18497f.mo12826h(aVar.f53766b);
            return Unit.INSTANCE;
        }

        /* renamed from: j */
        public static final Unit m59377j(C18497f c18497f, a aVar, Throwable th2, Unit unit, CoroutineContext coroutineContext) {
            C18497f.m59362B().set(c18497f, aVar.f53766b);
            c18497f.mo12826h(aVar.f53766b);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: D */
        public void mo59127D(Object obj) {
            this.f53765a.mo59127D(obj);
        }

        @Override // kotlinx.coroutines.InterfaceC18190a3
        /* renamed from: b */
        public void mo58320b(AbstractC18430z abstractC18430z, int i11) {
            this.f53765a.mo58320b(abstractC18430z, i11);
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo59132p(Unit unit, Function1 function1) {
            this.f53765a.mo59132p(unit, function1);
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo59134w(Unit unit, Function3 function3) {
            C18497f.m59362B().set(C18497f.this, this.f53766b);
            C18451o c18451o = this.f53765a;
            final C18497f c18497f = C18497f.this;
            c18451o.mo59132p(unit, new Function1() { // from class: kotlinx.coroutines.sync.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C18497f.a.m59376f(c18497f, this, (Throwable) obj);
                }
            });
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo59135x(AbstractC18385i0 abstractC18385i0, Unit unit) {
            this.f53765a.mo59135x(abstractC18385i0, unit);
        }

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return this.f53765a.getContext();
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: h */
        public boolean mo59128h() {
            return this.f53765a.mo59128h();
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object mo59126A(Unit unit, Object obj, Function3 function3) {
            final C18497f c18497f = C18497f.this;
            Object objMo59126A = this.f53765a.mo59126A(unit, obj, new Function3() { // from class: kotlinx.coroutines.sync.d
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return C18497f.a.m59377j(c18497f, this, (Throwable) obj2, (Unit) obj3, (CoroutineContext) obj4);
                }
            });
            if (objMo59126A != null) {
                C18497f.m59362B().set(C18497f.this, this.f53766b);
            }
            return objMo59126A;
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        public boolean isActive() {
            return this.f53765a.isActive();
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: l */
        public void mo59129l(Function1 function1) {
            this.f53765a.mo59129l(function1);
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: n */
        public Object mo59130n(Throwable th2) {
            return this.f53765a.mo59130n(th2);
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: o */
        public void mo59131o(AbstractC18385i0 abstractC18385i0, Throwable th2) {
            this.f53765a.mo59131o(abstractC18385i0, th2);
        }

        @Override // kotlinx.coroutines.InterfaceC18443m
        /* renamed from: q */
        public boolean mo59133q(Throwable th2) {
            return this.f53765a.mo59133q(th2);
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            this.f53765a.resumeWith(obj);
        }
    }

    /* renamed from: kotlinx.coroutines.sync.f$b */
    /* loaded from: classes6.dex */
    public final class b implements InterfaceC18486k {

        /* renamed from: a */
        public final InterfaceC18486k f53768a;

        /* renamed from: b */
        public final Object f53769b;

        public b(InterfaceC18486k interfaceC18486k, Object obj) {
            this.f53768a = interfaceC18486k;
            this.f53769b = obj;
        }

        @Override // kotlinx.coroutines.InterfaceC18190a3
        /* renamed from: b */
        public void mo58320b(AbstractC18430z abstractC18430z, int i11) {
            this.f53768a.mo58320b(abstractC18430z, i11);
        }

        @Override // kotlinx.coroutines.selects.InterfaceC18485j
        /* renamed from: d */
        public void mo59279d(Object obj) {
            C18497f.m59362B().set(C18497f.this, this.f53769b);
            this.f53768a.mo59279d(obj);
        }

        @Override // kotlinx.coroutines.selects.InterfaceC18485j
        /* renamed from: e */
        public void mo59280e(InterfaceC18193b1 interfaceC18193b1) {
            this.f53768a.mo59280e(interfaceC18193b1);
        }

        @Override // kotlinx.coroutines.selects.InterfaceC18485j
        /* renamed from: f */
        public boolean mo59281f(Object obj, Object obj2) {
            boolean zMo59281f = this.f53768a.mo59281f(obj, obj2);
            C18497f c18497f = C18497f.this;
            if (zMo59281f) {
                C18497f.m59362B().set(c18497f, this.f53769b);
            }
            return zMo59281f;
        }

        @Override // kotlinx.coroutines.selects.InterfaceC18485j
        public CoroutineContext getContext() {
            return this.f53768a.getContext();
        }
    }

    public C18497f(boolean z11) {
        super(1, z11 ? 1 : 0);
        this.owner$volatile = z11 ? null : MutexKt.f53741a;
        this.f53764h = new Function3() { // from class: kotlinx.coroutines.sync.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C18497f.m59364I(this.f53756a, (InterfaceC18485j) obj, obj2, obj3);
            }
        };
    }

    /* renamed from: B */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m59362B() {
        return f53763i;
    }

    /* renamed from: E */
    public static /* synthetic */ Object m59363E(C18497f c18497f, Object obj, Continuation continuation) {
        if (c18497f.mo12823c(obj)) {
            return Unit.INSTANCE;
        }
        Object objM59370F = c18497f.m59370F(obj, continuation);
        return objM59370F == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59370F : Unit.INSTANCE;
    }

    /* renamed from: I */
    public static final Function3 m59364I(final C18497f c18497f, InterfaceC18485j interfaceC18485j, final Object obj, Object obj2) {
        return new Function3() { // from class: kotlinx.coroutines.sync.c
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C18497f.m59365J(this.f53757a, obj, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* renamed from: J */
    public static final Unit m59365J(C18497f c18497f, Object obj, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        c18497f.mo12826h(obj);
        return Unit.INSTANCE;
    }

    /* renamed from: C */
    public boolean m59368C(Object obj) {
        return m59369D(obj) == 1;
    }

    /* renamed from: D */
    public final int m59369D(Object obj) {
        while (mo12824e()) {
            Object obj2 = f53763i.get(this);
            if (obj2 != MutexKt.f53741a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    /* renamed from: F */
    public final Object m59370F(Object obj, Continuation continuation) {
        C18451o c18451oM59199b = AbstractC18459q.m59199b(IntrinsicsKt.intercepted(continuation));
        try {
            m59338j(new a(c18451oM59199b, obj));
            Object objM59153B = c18451oM59199b.m59153B();
            if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM59153B : Unit.INSTANCE;
        } catch (Throwable th2) {
            c18451oM59199b.m59163Q();
            throw th2;
        }
    }

    /* renamed from: G */
    public Object m59371G(Object obj, Object obj2) {
        if (!Intrinsics.areEqual(obj2, MutexKt.f53742b)) {
            return this;
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    /* renamed from: H */
    public void m59372H(InterfaceC18485j interfaceC18485j, Object obj) {
        if (obj != null && m59368C(obj)) {
            interfaceC18485j.mo59279d(MutexKt.f53742b);
        } else {
            Intrinsics.checkNotNull(interfaceC18485j, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
            m59343t(new b((InterfaceC18486k) interfaceC18485j, obj), obj);
        }
    }

    /* renamed from: K */
    public final int m59373K(Object obj) {
        while (!m59344v()) {
            if (obj == null) {
                return 1;
            }
            int iM59369D = m59369D(obj);
            if (iM59369D == 1) {
                return 2;
            }
            if (iM59369D == 2) {
                return 1;
            }
        }
        f53763i.set(this, obj);
        return 0;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: c */
    public boolean mo12823c(Object obj) {
        int iM59373K = m59373K(obj);
        if (iM59373K == 0) {
            return true;
        }
        if (iM59373K == 1) {
            return false;
        }
        if (iM59373K != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: e */
    public boolean mo12824e() {
        return m59336b() == 0;
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: g */
    public Object mo12825g(Object obj, Continuation continuation) {
        return m59363E(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.sync.InterfaceC18492a
    /* renamed from: h */
    public void mo12826h(Object obj) {
        while (mo12824e()) {
            Object obj2 = f53763i.get(this);
            if (obj2 != MutexKt.f53741a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (AbstractC1425a.m5639a(f53763i, this, obj2, MutexKt.f53741a)) {
                    m59335a();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + AbstractC18456p0.m59195b(this) + "[isLocked=" + mo12824e() + ",owner=" + f53763i.get(this) + ']';
    }
}
