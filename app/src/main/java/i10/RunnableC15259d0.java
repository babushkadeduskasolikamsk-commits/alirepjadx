package i10;

import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p315j$.util.Objects;

/* renamed from: i10.d0 */
/* loaded from: classes.dex */
public final class RunnableC15259d0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f45177a;

    /* renamed from: b */
    public final /* synthetic */ C15261e0 f45178b;

    public RunnableC15259d0(C15261e0 c15261e0, Task task) {
        this.f45177a = task;
        Objects.requireNonNull(c15261e0);
        this.f45178b = c15261e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskThen = this.f45178b.m53163c().then(this.f45177a.mo37729m());
            if (taskThen == null) {
                this.f45178b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            C15261e0 c15261e0 = this.f45178b;
            Executor executor = AbstractC15272k.f45189b;
            taskThen.mo37724h(executor, c15261e0);
            taskThen.mo37722f(executor, c15261e0);
            taskThen.mo37718b(executor, c15261e0);
        } catch (RuntimeExecutionException e11) {
            if (e11.getCause() instanceof Exception) {
                this.f45178b.onFailure((Exception) e11.getCause());
            } else {
                this.f45178b.onFailure(e11);
            }
        } catch (CancellationException unused) {
            this.f45178b.mo17536a();
        } catch (Exception e12) {
            this.f45178b.onFailure(e12);
        }
    }
}
