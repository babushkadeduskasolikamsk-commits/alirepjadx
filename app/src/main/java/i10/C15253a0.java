package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.a0 */
/* loaded from: classes.dex */
public final class C15253a0 implements InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45168a;

    /* renamed from: b */
    public final Object f45169b = new Object();

    /* renamed from: c */
    public InterfaceC15262f f45170c;

    public C15253a0(Executor executor, InterfaceC15262f interfaceC15262f) {
        this.f45168a = executor;
        this.f45170c = interfaceC15262f;
    }

    /* renamed from: a */
    public final /* synthetic */ Object m53156a() {
        return this.f45169b;
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        if (task.mo37733q() || task.mo37731o()) {
            return;
        }
        synchronized (this.f45169b) {
            try {
                if (this.f45170c == null) {
                    return;
                }
                this.f45168a.execute(new RunnableC15290z(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public final /* synthetic */ InterfaceC15262f m53158c() {
        return this.f45170c;
    }
}
