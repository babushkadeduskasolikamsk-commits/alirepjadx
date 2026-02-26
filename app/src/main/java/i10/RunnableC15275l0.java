package i10;

import java.util.concurrent.Callable;

/* renamed from: i10.l0 */
/* loaded from: classes5.dex */
public final class RunnableC15275l0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15273k0 f45196a;

    /* renamed from: b */
    public final /* synthetic */ Callable f45197b;

    public RunnableC15275l0(C15273k0 c15273k0, Callable callable) {
        this.f45196a = c15273k0;
        this.f45197b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f45196a.m53175t(this.f45197b.call());
        } catch (Exception e11) {
            this.f45196a.m53177v(e11);
        } catch (Throwable th2) {
            this.f45196a.m53177v(new RuntimeException(th2));
        }
    }
}
