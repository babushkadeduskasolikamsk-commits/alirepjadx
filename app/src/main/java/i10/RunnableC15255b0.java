package i10;

import com.google.android.gms.tasks.Task;
import p315j$.util.Objects;

/* renamed from: i10.b0 */
/* loaded from: classes.dex */
public final class RunnableC15255b0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f45172a;

    /* renamed from: b */
    public final /* synthetic */ C15257c0 f45173b;

    public RunnableC15255b0(C15257c0 c15257c0, Task task) {
        this.f45172a = task;
        Objects.requireNonNull(c15257c0);
        this.f45173b = c15257c0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15257c0 c15257c0 = this.f45173b;
        synchronized (c15257c0.m53161a()) {
            try {
                if (c15257c0.m53162c() != null) {
                    c15257c0.m53162c().onSuccess(this.f45172a.mo37729m());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
