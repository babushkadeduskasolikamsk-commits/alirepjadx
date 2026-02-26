package kotlinx.coroutines;

import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class JobKt__JobKt {
    /* renamed from: a */
    public static final InterfaceC18526z m58198a(InterfaceC18512v1 interfaceC18512v1) {
        return new C18516w1(interfaceC18512v1);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC18526z m58199b(InterfaceC18512v1 interfaceC18512v1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC18512v1 = null;
        }
        return AbstractC18520x1.m59414a(interfaceC18512v1);
    }

    /* renamed from: c */
    public static final void m58200c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) coroutineContext.get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            interfaceC18512v1.mo58259b(cancellationException);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m58201d(CoroutineContext coroutineContext, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        AbstractC18520x1.m59416c(coroutineContext, cancellationException);
    }

    /* renamed from: e */
    public static final Object m58202e(InterfaceC18512v1 interfaceC18512v1, Continuation continuation) {
        InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        Object objMo58242S = interfaceC18512v1.mo58242S(continuation);
        return objMo58242S == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo58242S : Unit.INSTANCE;
    }

    /* renamed from: f */
    public static final void m58203f(CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence sequenceMo58257a;
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) coroutineContext.get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 == null || (sequenceMo58257a = interfaceC18512v1.mo58257a()) == null) {
            return;
        }
        Iterator it = sequenceMo58257a.iterator();
        while (it.hasNext()) {
            ((InterfaceC18512v1) it.next()).mo58259b(cancellationException);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m58204g(CoroutineContext coroutineContext, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        AbstractC18520x1.m59419f(coroutineContext, cancellationException);
    }

    /* renamed from: h */
    public static final InterfaceC18193b1 m58205h(InterfaceC18512v1 interfaceC18512v1, InterfaceC18193b1 interfaceC18193b1) {
        return m58210m(interfaceC18512v1, false, new C18225d1(interfaceC18193b1), 1, null);
    }

    /* renamed from: i */
    public static final void m58206i(CoroutineContext coroutineContext) {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) coroutineContext.get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            AbstractC18520x1.m59423j(interfaceC18512v1);
        }
    }

    /* renamed from: j */
    public static final void m58207j(InterfaceC18512v1 interfaceC18512v1) {
        if (!interfaceC18512v1.isActive()) {
            throw interfaceC18512v1.mo58269j();
        }
    }

    /* renamed from: k */
    public static final InterfaceC18512v1 m58208k(CoroutineContext coroutineContext) {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) coroutineContext.get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            return interfaceC18512v1;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + coroutineContext).toString());
    }

    /* renamed from: l */
    public static final InterfaceC18193b1 m58209l(InterfaceC18512v1 interfaceC18512v1, boolean z11, AbstractC18524y1 abstractC18524y1) {
        return interfaceC18512v1 instanceof JobSupport ? ((JobSupport) interfaceC18512v1).m58281u0(z11, abstractC18524y1) : interfaceC18512v1.mo58267i(abstractC18524y1.mo58289v(), z11, new JobKt__JobKt$invokeOnCompletion$1(abstractC18524y1));
    }

    /* renamed from: m */
    public static /* synthetic */ InterfaceC18193b1 m58210m(InterfaceC18512v1 interfaceC18512v1, boolean z11, AbstractC18524y1 abstractC18524y1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return AbstractC18520x1.m59425l(interfaceC18512v1, z11, abstractC18524y1);
    }

    /* renamed from: n */
    public static final boolean m58211n(CoroutineContext coroutineContext) {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) coroutineContext.get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            return interfaceC18512v1.isActive();
        }
        return true;
    }
}
