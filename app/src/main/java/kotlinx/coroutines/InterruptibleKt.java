package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public abstract class InterruptibleKt {
    /* renamed from: b */
    public static final Object m58195b(CoroutineContext coroutineContext, Function0 function0, Continuation continuation) {
        return AbstractC18380h.m58946g(coroutineContext, new InterruptibleKt$runInterruptible$2(function0, null), continuation);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m58196c(CoroutineContext coroutineContext, Function0 function0, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return m58195b(coroutineContext, function0, continuation);
    }

    /* renamed from: d */
    public static final Object m58197d(CoroutineContext coroutineContext, Function0 function0) throws Throwable {
        try {
            C18513v2 c18513v2 = new C18513v2();
            c18513v2.m59403B(AbstractC18520x1.m59424k(coroutineContext));
            try {
                return function0.invoke();
            } finally {
                c18513v2.m59404y();
            }
        } catch (InterruptedException e11) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e11);
        }
    }
}
