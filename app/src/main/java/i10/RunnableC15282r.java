package i10;

import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import p315j$.util.Objects;

/* renamed from: i10.r */
/* loaded from: classes.dex */
public final class RunnableC15282r implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f45210a;

    /* renamed from: b */
    public final /* synthetic */ C15283s f45211b;

    public RunnableC15282r(C15283s c15283s, Task task) {
        this.f45210a = task;
        Objects.requireNonNull(c15283s);
        this.f45211b = c15283s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task task = this.f45210a;
        if (task.mo37731o()) {
            this.f45211b.m53199c().m53179x();
            return;
        }
        try {
            this.f45211b.m53199c().m53175t(this.f45211b.m53198a().mo34356a(task));
        } catch (RuntimeExecutionException e11) {
            if (!(e11.getCause() instanceof Exception)) {
                this.f45211b.m53199c().m53177v(e11);
                return;
            }
            C15283s c15283s = this.f45211b;
            c15283s.m53199c().m53177v((Exception) e11.getCause());
        } catch (Exception e12) {
            this.f45211b.m53199c().m53177v(e12);
        }
    }
}
