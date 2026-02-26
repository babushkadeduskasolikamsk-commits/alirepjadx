package kotlinx.coroutines.selects;

import androidx.concurrent.futures.AbstractC1425a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.InterfaceC18439l;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.internal.AbstractC18430z;

/* loaded from: classes3.dex */
public class SelectImplementation implements InterfaceC18439l, InterfaceC18478c, InterfaceC18486k {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53709f = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state$volatile");

    /* renamed from: a */
    public final CoroutineContext f53710a;

    /* renamed from: c */
    public Object f53712c;
    private volatile /* synthetic */ Object state$volatile = AbstractC18487l.f53735b;

    /* renamed from: b */
    public List f53711b = new ArrayList(2);

    /* renamed from: d */
    public int f53713d = -1;

    /* renamed from: e */
    public Object f53714e = AbstractC18487l.f53738e;

    /* renamed from: kotlinx.coroutines.selects.SelectImplementation$a */
    public final class C18474a {

        /* renamed from: a */
        public final Object f53715a;

        /* renamed from: b */
        public final Function3 f53716b;

        /* renamed from: c */
        public final Function3 f53717c;

        /* renamed from: d */
        public final Object f53718d;

        /* renamed from: e */
        public final Object f53719e;

        /* renamed from: f */
        public final Function3 f53720f;

        /* renamed from: g */
        public Object f53721g;

        /* renamed from: h */
        public int f53722h = -1;

        public C18474a(Object obj, Function3 function3, Function3 function32, Object obj2, Object obj3, Function3 function33) {
            this.f53715a = obj;
            this.f53716b = function3;
            this.f53717c = function32;
            this.f53718d = obj2;
            this.f53719e = obj3;
            this.f53720f = function33;
        }

        /* renamed from: a */
        public final Function3 m59293a(InterfaceC18485j interfaceC18485j, Object obj) {
            Function3 function3 = this.f53720f;
            if (function3 != null) {
                return (Function3) function3.invoke(interfaceC18485j, this.f53718d, obj);
            }
            return null;
        }

        /* renamed from: b */
        public final void m59294b() {
            Object obj = this.f53721g;
            SelectImplementation selectImplementation = SelectImplementation.this;
            if (obj instanceof AbstractC18430z) {
                ((AbstractC18430z) obj).mo58568s(this.f53722h, null, selectImplementation.getContext());
                return;
            }
            InterfaceC18193b1 interfaceC18193b1 = obj instanceof InterfaceC18193b1 ? (InterfaceC18193b1) obj : null;
            if (interfaceC18193b1 != null) {
                interfaceC18193b1.mo8036a();
            }
        }

        /* renamed from: c */
        public final Object m59295c(Object obj, Continuation continuation) {
            Object obj2 = this.f53719e;
            if (this.f53718d == AbstractC18487l.m59314i()) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((Function1) obj2).invoke(continuation);
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) obj2).invoke(obj, continuation);
        }

        /* renamed from: d */
        public final Object m59296d(Object obj) {
            return this.f53717c.invoke(this.f53715a, this.f53718d, obj);
        }

        /* renamed from: e */
        public final boolean m59297e(SelectImplementation selectImplementation) {
            this.f53716b.invoke(this.f53715a, selectImplementation, this.f53718d);
            return selectImplementation.f53714e == AbstractC18487l.f53738e;
        }
    }

    public SelectImplementation(CoroutineContext coroutineContext) {
        this.f53710a = coroutineContext;
    }

    /* renamed from: q */
    public static /* synthetic */ Object m59272q(SelectImplementation selectImplementation, Continuation continuation) {
        return selectImplementation.m59274u() ? selectImplementation.m59285o(continuation) : selectImplementation.m59287r(continuation);
    }

    /* renamed from: u */
    private final boolean m59274u() {
        return f53709f.get(this) instanceof C18474a;
    }

    /* renamed from: x */
    public static /* synthetic */ void m59275x(SelectImplementation selectImplementation, C18474a c18474a, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        selectImplementation.m59290w(c18474a, z11);
    }

    /* renamed from: A */
    public final int m59276A(Object obj, Object obj2) {
        while (true) {
            Object obj3 = f53709f.get(this);
            if (obj3 instanceof InterfaceC18443m) {
                C18474a c18474aM59288s = m59288s(obj);
                if (c18474aM59288s == null) {
                    continue;
                } else {
                    Function3 function3M59293a = c18474aM59288s.m59293a(this, obj2);
                    if (AbstractC1425a.m5639a(f53709f, this, obj3, c18474aM59288s)) {
                        this.f53714e = obj2;
                        if (AbstractC18487l.m59315j((InterfaceC18443m) obj3, function3M59293a)) {
                            return 0;
                        }
                        this.f53714e = AbstractC18487l.f53738e;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.areEqual(obj3, AbstractC18487l.f53736c) || (obj3 instanceof C18474a)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, AbstractC18487l.f53737d)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, AbstractC18487l.f53735b)) {
                    if (AbstractC1425a.m5639a(f53709f, this, obj3, CollectionsKt.listOf(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (AbstractC1425a.m5639a(f53709f, this, obj3, CollectionsKt.plus((Collection<? extends Object>) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r0 = r0.m59153B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m59277B(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            kotlinx.coroutines.o r0 = new kotlinx.coroutines.o
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)
            r2 = 1
            r0.<init>(r1, r2)
            r0.m59156I()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = m59269j()
        L11:
            java.lang.Object r2 = r1.get(r5)
            kotlinx.coroutines.internal.c0 r3 = kotlinx.coroutines.selects.AbstractC18487l.m59312g()
            if (r2 != r3) goto L29
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = m59269j()
            boolean r2 = androidx.concurrent.futures.AbstractC1425a.m5639a(r3, r5, r2, r0)
            if (r2 == 0) goto L11
            kotlinx.coroutines.AbstractC18459q.m59200c(r0, r5)
            goto L62
        L29:
            boolean r3 = r2 instanceof java.util.List
            if (r3 == 0) goto L4f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = m59269j()
            kotlinx.coroutines.internal.c0 r4 = kotlinx.coroutines.selects.AbstractC18487l.m59312g()
            boolean r3 = androidx.concurrent.futures.AbstractC1425a.m5639a(r3, r5, r2, r4)
            if (r3 == 0) goto L11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L41:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L11
            java.lang.Object r3 = r2.next()
            m59271l(r5, r3)
            goto L41
        L4f:
            boolean r1 = r2 instanceof kotlinx.coroutines.selects.SelectImplementation.C18474a
            if (r1 == 0) goto L79
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            kotlinx.coroutines.selects.SelectImplementation$a r2 = (kotlinx.coroutines.selects.SelectImplementation.C18474a) r2
            java.lang.Object r3 = m59268i(r5)
            kotlin.jvm.functions.Function3 r2 = r2.m59293a(r5, r3)
            r0.mo59134w(r1, r2)
        L62:
            java.lang.Object r0 = r0.m59153B()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L6f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L6f:
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r6) goto L76
            return r0
        L76:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L79:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unexpected state: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.m59277B(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18478c
    /* renamed from: a */
    public void mo59278a(InterfaceC18480e interfaceC18480e, Function1 function1) {
        m59275x(this, new C18474a(interfaceC18480e.mo59305d(), interfaceC18480e.mo59302a(), interfaceC18480e.mo59304c(), AbstractC18487l.m59314i(), function1, interfaceC18480e.mo59303b()), false, 1, null);
    }

    @Override // kotlinx.coroutines.InterfaceC18190a3
    /* renamed from: b */
    public void mo58320b(AbstractC18430z abstractC18430z, int i11) {
        this.f53712c = abstractC18430z;
        this.f53713d = i11;
    }

    @Override // kotlinx.coroutines.InterfaceC18439l
    /* renamed from: c */
    public void mo58328c(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53709f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC18487l.f53736c) {
                return;
            }
        } while (!AbstractC1425a.m5639a(atomicReferenceFieldUpdater, this, obj, AbstractC18487l.f53737d));
        List list = this.f53711b;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C18474a) it.next()).m59294b();
        }
        this.f53714e = AbstractC18487l.f53738e;
        this.f53711b = null;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18485j
    /* renamed from: d */
    public void mo59279d(Object obj) {
        this.f53714e = obj;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18485j
    /* renamed from: e */
    public void mo59280e(InterfaceC18193b1 interfaceC18193b1) {
        this.f53712c = interfaceC18193b1;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18485j
    /* renamed from: f */
    public boolean mo59281f(Object obj, Object obj2) {
        return m59276A(obj, obj2) == 0;
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18478c
    /* renamed from: g */
    public void mo59282g(InterfaceC18482g interfaceC18482g, Function2 function2) {
        m59275x(this, new C18474a(interfaceC18482g.mo59305d(), interfaceC18482g.mo59302a(), interfaceC18482g.mo59304c(), null, function2, interfaceC18482g.mo59303b()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.InterfaceC18485j
    public CoroutineContext getContext() {
        return this.f53710a;
    }

    /* renamed from: m */
    public final void m59283m(Object obj) {
        List list = this.f53711b;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((C18474a) it.next()).f53715a == obj) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
            }
        }
    }

    /* renamed from: n */
    public final void m59284n(C18474a c18474a) {
        List<C18474a> list = this.f53711b;
        if (list == null) {
            return;
        }
        for (C18474a c18474a2 : list) {
            if (c18474a2 != c18474a) {
                c18474a2.m59294b();
            }
        }
        f53709f.set(this, AbstractC18487l.f53736c);
        this.f53714e = AbstractC18487l.f53738e;
        this.f53711b = null;
    }

    /* renamed from: o */
    public final Object m59285o(Continuation continuation) {
        Object obj = f53709f.get(this);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C18474a c18474a = (C18474a) obj;
        Object obj2 = this.f53714e;
        m59284n(c18474a);
        return c18474a.m59295c(c18474a.m59296d(obj2), continuation);
    }

    /* renamed from: p */
    public Object m59286p(Continuation continuation) {
        return m59272q(this, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m59287r(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.m59277B(r0)
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r2 = r5
        L4b:
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r2.m59285o(r0)
            if (r6 != r1) goto L57
        L56:
            return r1
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.m59287r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: s */
    public final C18474a m59288s(Object obj) {
        List list = this.f53711b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C18474a) next).f53715a == obj) {
                obj2 = next;
                break;
            }
        }
        C18474a c18474a = (C18474a) obj2;
        if (c18474a != null) {
            return c18474a;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m59289v(kotlinx.coroutines.selects.SelectImplementation.C18474a r5, java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.selects.C18475xf491fb2a
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = (kotlinx.coroutines.selects.C18475xf491fb2a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r6 = r5.m59296d(r6)
            r0.label = r3
            java.lang.Object r5 = r5.m59295c(r6, r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.m59289v(kotlinx.coroutines.selects.SelectImplementation$a, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: w */
    public final void m59290w(C18474a c18474a, boolean z11) {
        if (f53709f.get(this) instanceof C18474a) {
            return;
        }
        if (!z11) {
            m59283m(c18474a.f53715a);
        }
        if (!c18474a.m59297e(this)) {
            f53709f.set(this, c18474a);
            return;
        }
        if (!z11) {
            List list = this.f53711b;
            Intrinsics.checkNotNull(list);
            list.add(c18474a);
        }
        c18474a.f53721g = this.f53712c;
        c18474a.f53722h = this.f53713d;
        this.f53712c = null;
        this.f53713d = -1;
    }

    /* renamed from: y */
    public final void m59291y(Object obj) {
        C18474a c18474aM59288s = m59288s(obj);
        Intrinsics.checkNotNull(c18474aM59288s);
        c18474aM59288s.f53721g = null;
        c18474aM59288s.f53722h = -1;
        m59290w(c18474aM59288s, true);
    }

    /* renamed from: z */
    public final TrySelectDetailedResult m59292z(Object obj, Object obj2) {
        return AbstractC18487l.m59306a(m59276A(obj, obj2));
    }
}
