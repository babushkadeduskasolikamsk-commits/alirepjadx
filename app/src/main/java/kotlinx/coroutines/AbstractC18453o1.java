package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: kotlinx.coroutines.o1 */
/* loaded from: classes3.dex */
public abstract class AbstractC18453o1 {
    /* renamed from: a */
    public static final Executor m59189a(AbstractC18385i0 abstractC18385i0) {
        Executor executorMo59138w0;
        AbstractC18445m1 abstractC18445m1 = abstractC18385i0 instanceof AbstractC18445m1 ? (AbstractC18445m1) abstractC18385i0 : null;
        return (abstractC18445m1 == null || (executorMo59138w0 = abstractC18445m1.mo59138w0()) == null) ? new ExecutorC18523y0(abstractC18385i0) : executorMo59138w0;
    }

    /* renamed from: b */
    public static final AbstractC18385i0 m59190b(Executor executor) {
        AbstractC18385i0 abstractC18385i0;
        ExecutorC18523y0 executorC18523y0 = executor instanceof ExecutorC18523y0 ? (ExecutorC18523y0) executor : null;
        return (executorC18523y0 == null || (abstractC18385i0 = executorC18523y0.f53790a) == null) ? new C18449n1(executor) : abstractC18385i0;
    }

    /* renamed from: c */
    public static final AbstractC18445m1 m59191c(ExecutorService executorService) {
        return new C18449n1(executorService);
    }
}
