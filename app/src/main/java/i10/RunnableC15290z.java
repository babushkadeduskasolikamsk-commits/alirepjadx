package i10;

import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: i10.z */
/* loaded from: classes5.dex */
public final class RunnableC15290z implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f45229a;

    /* renamed from: b */
    public final /* synthetic */ C15253a0 f45230b;

    public RunnableC15290z(C15253a0 c15253a0, Task task) {
        this.f45229a = task;
        Objects.requireNonNull(c15253a0);
        this.f45230b = c15253a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15253a0 c15253a0 = this.f45230b;
        synchronized (c15253a0.m53156a()) {
            try {
                if (c15253a0.m53158c() != null) {
                    c15253a0.m53158c().onFailure((Exception) AbstractC13910m.m49335l(this.f45229a.mo37728l()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
