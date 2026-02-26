package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.w */
/* loaded from: classes.dex */
public final class C15287w implements InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45221a;

    /* renamed from: b */
    public final Object f45222b = new Object();

    /* renamed from: c */
    public InterfaceC15258d f45223c;

    public C15287w(Executor executor, InterfaceC15258d interfaceC15258d) {
        this.f45221a = executor;
        this.f45223c = interfaceC15258d;
    }

    /* renamed from: a */
    public final /* synthetic */ Object m53202a() {
        return this.f45222b;
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        if (task.mo37731o()) {
            synchronized (this.f45222b) {
                try {
                    if (this.f45223c == null) {
                        return;
                    }
                    this.f45221a.execute(new RunnableC15286v(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: c */
    public final /* synthetic */ InterfaceC15258d m53203c() {
        return this.f45223c;
    }
}
