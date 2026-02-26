package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.C18397e;
import kotlinx.coroutines.internal.C18429y;
import la0.AbstractC18905b;

/* renamed from: kotlinx.coroutines.o0 */
/* loaded from: classes3.dex */
public abstract class AbstractC18452o0 {
    /* renamed from: a */
    public static final InterfaceC18448n0 m59180a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(InterfaceC18512v1.f53781m0) == null) {
            coroutineContext = coroutineContext.plus(JobKt__JobKt.m58199b(null, 1, null));
        }
        return new C18397e(coroutineContext);
    }

    /* renamed from: b */
    public static final InterfaceC18448n0 m59181b() {
        return new C18397e(AbstractC18450n2.m59144b(null, 1, null).plus(C18527z0.m59438c()));
    }

    /* renamed from: c */
    public static final void m59182c(InterfaceC18448n0 interfaceC18448n0, String str, Throwable th2) {
        m59183d(interfaceC18448n0, AbstractC18437k1.m59124a(str, th2));
    }

    /* renamed from: d */
    public static final void m59183d(InterfaceC18448n0 interfaceC18448n0, CancellationException cancellationException) {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) interfaceC18448n0.getCoroutineContext().get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            interfaceC18512v1.mo58259b(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC18448n0).toString());
    }

    /* renamed from: e */
    public static /* synthetic */ void m59184e(InterfaceC18448n0 interfaceC18448n0, CancellationException cancellationException, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cancellationException = null;
        }
        m59183d(interfaceC18448n0, cancellationException);
    }

    /* renamed from: f */
    public static final Object m59185f(Function2 function2, Continuation continuation) {
        C18429y c18429y = new C18429y(continuation.get$context(), continuation);
        Object objM60775d = AbstractC18905b.m60775d(c18429y, c18429y, function2);
        if (objM60775d == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM60775d;
    }

    /* renamed from: g */
    public static final void m59186g(InterfaceC18448n0 interfaceC18448n0) {
        AbstractC18520x1.m59422i(interfaceC18448n0.getCoroutineContext());
    }

    /* renamed from: h */
    public static final boolean m59187h(InterfaceC18448n0 interfaceC18448n0) {
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) interfaceC18448n0.getCoroutineContext().get(InterfaceC18512v1.f53781m0);
        if (interfaceC18512v1 != null) {
            return interfaceC18512v1.isActive();
        }
        return true;
    }

    /* renamed from: i */
    public static final InterfaceC18448n0 m59188i(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext) {
        return new C18397e(interfaceC18448n0.getCoroutineContext().plus(coroutineContext));
    }
}
