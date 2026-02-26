package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.s */
/* loaded from: classes.dex */
public final class C15283s implements InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45212a;

    /* renamed from: b */
    public final InterfaceC15256c f45213b;

    /* renamed from: c */
    public final C15273k0 f45214c;

    public C15283s(Executor executor, InterfaceC15256c interfaceC15256c, C15273k0 c15273k0) {
        this.f45212a = executor;
        this.f45213b = interfaceC15256c;
        this.f45214c = c15273k0;
    }

    /* renamed from: a */
    public final /* synthetic */ InterfaceC15256c m53198a() {
        return this.f45213b;
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        this.f45212a.execute(new RunnableC15282r(this, task));
    }

    /* renamed from: c */
    public final /* synthetic */ C15273k0 m53199c() {
        return this.f45214c;
    }
}
