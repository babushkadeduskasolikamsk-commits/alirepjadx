package i10;

import com.google.android.gms.tasks.Task;
import p315j$.util.Objects;

/* renamed from: i10.x */
/* loaded from: classes.dex */
public final class RunnableC15288x implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f45224a;

    /* renamed from: b */
    public final /* synthetic */ C15289y f45225b;

    public RunnableC15288x(C15289y c15289y, Task task) {
        this.f45224a = task;
        Objects.requireNonNull(c15289y);
        this.f45225b = c15289y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15289y c15289y = this.f45225b;
        synchronized (c15289y.m53204a()) {
            try {
                if (c15289y.m53205c() != null) {
                    c15289y.m53205c().onComplete(this.f45224a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
