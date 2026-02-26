package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.internal.AbstractC18405i;

/* renamed from: kotlinx.coroutines.y0 */
/* loaded from: classes3.dex */
public final class ExecutorC18523y0 implements Executor {

    /* renamed from: a */
    public final AbstractC18385i0 f53790a;

    public ExecutorC18523y0(AbstractC18385i0 abstractC18385i0) {
        this.f53790a = abstractC18385i0;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        AbstractC18385i0 abstractC18385i0 = this.f53790a;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (AbstractC18405i.m59031d(abstractC18385i0, emptyCoroutineContext)) {
            AbstractC18405i.m59030c(this.f53790a, emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f53790a.toString();
    }
}
