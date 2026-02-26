package i10;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* renamed from: i10.e0 */
/* loaded from: classes.dex */
public final class C15261e0 implements InterfaceC15264g, InterfaceC15262f, InterfaceC15258d, InterfaceC15263f0 {

    /* renamed from: a */
    public final Executor f45179a;

    /* renamed from: b */
    public final InterfaceC15268i f45180b;

    /* renamed from: c */
    public final C15273k0 f45181c;

    public C15261e0(Executor executor, InterfaceC15268i interfaceC15268i, C15273k0 c15273k0) {
        this.f45179a = executor;
        this.f45180b = interfaceC15268i;
        this.f45181c = c15273k0;
    }

    @Override // i10.InterfaceC15258d
    /* renamed from: a */
    public final void mo17536a() {
        this.f45181c.m53179x();
    }

    @Override // i10.InterfaceC15263f0
    /* renamed from: b */
    public final void mo53157b(Task task) {
        this.f45179a.execute(new RunnableC15259d0(this, task));
    }

    /* renamed from: c */
    public final /* synthetic */ InterfaceC15268i m53163c() {
        return this.f45180b;
    }

    @Override // i10.InterfaceC15262f
    public final void onFailure(Exception exc) {
        this.f45181c.m53177v(exc);
    }

    @Override // i10.InterfaceC15264g
    public final void onSuccess(Object obj) {
        this.f45181c.m53175t(obj);
    }
}
