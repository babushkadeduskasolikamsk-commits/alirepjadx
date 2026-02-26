package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.y */
/* loaded from: classes.dex */
public final class C15289y implements InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45226a;

    /* renamed from: b */
    public final Object f45227b = new Object();

    /* renamed from: c */
    public InterfaceC15260e f45228c;

    public C15289y(Executor executor, InterfaceC15260e interfaceC15260e) {
        this.f45226a = executor;
        this.f45228c = interfaceC15260e;
    }

    /* renamed from: a */
    public final /* synthetic */ Object m53204a() {
        return this.f45227b;
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        synchronized (this.f45227b) {
            try {
                if (this.f45228c == null) {
                    return;
                }
                this.f45226a.execute(new RunnableC15288x(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public final /* synthetic */ InterfaceC15260e m53205c() {
        return this.f45228c;
    }
}
