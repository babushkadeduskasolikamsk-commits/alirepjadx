package i10;

import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import p315j$.util.Objects;

/* renamed from: i10.t */
/* loaded from: classes.dex */
public final class RunnableC15284t implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f45215a;

    /* renamed from: b */
    public final /* synthetic */ C15285u f45216b;

    public RunnableC15284t(C15285u c15285u, Task task) {
        this.f45215a = task;
        Objects.requireNonNull(c15285u);
        this.f45216b = c15285u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.f45216b.m53200c().mo34356a(this.f45215a);
            if (task == null) {
                this.f45216b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            C15285u c15285u = this.f45216b;
            Executor executor = AbstractC15272k.f45189b;
            task.mo37724h(executor, c15285u);
            task.mo37722f(executor, c15285u);
            task.mo37718b(executor, c15285u);
        } catch (RuntimeExecutionException e11) {
            if (!(e11.getCause() instanceof Exception)) {
                this.f45216b.m53201d().m53177v(e11);
                return;
            }
            C15285u c15285u2 = this.f45216b;
            c15285u2.m53201d().m53177v((Exception) e11.getCause());
        } catch (Exception e12) {
            this.f45216b.m53201d().m53177v(e12);
        }
    }
}
