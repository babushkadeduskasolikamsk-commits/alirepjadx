package kotlinx.coroutines;

import kotlin.ExceptionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.AbstractC18401g;

/* renamed from: kotlinx.coroutines.k0 */
/* loaded from: classes6.dex */
public abstract class AbstractC18436k0 {
    /* renamed from: a */
    public static final void m59122a(CoroutineContext coroutineContext, Throwable th2) {
        if (th2 instanceof DispatchException) {
            th2 = ((DispatchException) th2).getCause();
        }
        try {
            InterfaceC18432j0 interfaceC18432j0 = (InterfaceC18432j0) coroutineContext.get(InterfaceC18432j0.f53654l0);
            if (interfaceC18432j0 != null) {
                interfaceC18432j0.mo16075N(coroutineContext, th2);
            } else {
                AbstractC18401g.m59016a(coroutineContext, th2);
            }
        } catch (Throwable th3) {
            AbstractC18401g.m59016a(coroutineContext, m59123b(th2, th3));
        }
    }

    /* renamed from: b */
    public static final Throwable m59123b(Throwable th2, Throwable th3) {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        ExceptionsKt.addSuppressed(runtimeException, th2);
        return runtimeException;
    }
}
