package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.c0 */
/* loaded from: classes.dex */
public final class C15257c0 implements InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45174a;

    /* renamed from: b */
    public final Object f45175b = new Object();

    /* renamed from: c */
    public InterfaceC15264g f45176c;

    public C15257c0(Executor executor, InterfaceC15264g interfaceC15264g) {
        this.f45174a = executor;
        this.f45176c = interfaceC15264g;
    }

    /* renamed from: a */
    public final /* synthetic */ Object m53161a() {
        return this.f45175b;
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        if (task.mo37733q()) {
            synchronized (this.f45175b) {
                try {
                    if (this.f45176c == null) {
                        return;
                    }
                    this.f45174a.execute(new RunnableC15255b0(this, task));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: c */
    public final /* synthetic */ InterfaceC15264g m53162c() {
        return this.f45176c;
    }
}
