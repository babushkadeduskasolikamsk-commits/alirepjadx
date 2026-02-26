package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.u */
/* loaded from: classes.dex */
public final class C15285u implements InterfaceC15264g, InterfaceC15262f, InterfaceC15258d, InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45217a;

    /* renamed from: b */
    public final InterfaceC15256c f45218b;

    /* renamed from: c */
    public final C15273k0 f45219c;

    public C15285u(Executor executor, InterfaceC15256c interfaceC15256c, C15273k0 c15273k0) {
        this.f45217a = executor;
        this.f45218b = interfaceC15256c;
        this.f45219c = c15273k0;
    }

    @Override // i10.InterfaceC15258d
    /* renamed from: a */
    public final void mo17536a() {
        this.f45219c.m53179x();
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        this.f45217a.execute(new RunnableC15284t(this, task));
    }

    /* renamed from: c */
    public final /* synthetic */ InterfaceC15256c m53200c() {
        return this.f45218b;
    }

    /* renamed from: d */
    public final /* synthetic */ C15273k0 m53201d() {
        return this.f45219c;
    }

    @Override // i10.InterfaceC15262f
    public final void onFailure(Exception exc) {
        this.f45219c.m53177v(exc);
    }

    @Override // i10.InterfaceC15264g
    public final void onSuccess(Object obj) {
        this.f45219c.m53175t(obj);
    }
}
