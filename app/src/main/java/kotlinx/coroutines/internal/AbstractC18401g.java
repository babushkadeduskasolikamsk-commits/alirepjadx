package kotlinx.coroutines.internal;

import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractC18436k0;
import kotlinx.coroutines.InterfaceC18432j0;

/* renamed from: kotlinx.coroutines.internal.g */
/* loaded from: classes6.dex */
public abstract class AbstractC18401g {
    /* renamed from: a */
    public static final void m59016a(CoroutineContext coroutineContext, Throwable th2) {
        Iterator it = AbstractC18399f.m59008a().iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC18432j0) it.next()).mo16075N(coroutineContext, th2);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th3) {
                AbstractC18399f.m59009b(AbstractC18436k0.m59123b(th2, th3));
            }
        }
        try {
            ExceptionsKt.addSuppressed(th2, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused2) {
        }
        AbstractC18399f.m59009b(th2);
    }
}
