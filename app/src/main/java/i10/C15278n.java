package i10;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: i10.n */
/* loaded from: classes5.dex */
public final class C15278n implements InterfaceC15279o {

    /* renamed from: a */
    public final CountDownLatch f45200a = new CountDownLatch(1);

    public /* synthetic */ C15278n(byte[] bArr) {
    }

    @Override // i10.InterfaceC15258d
    /* renamed from: a */
    public final void mo17536a() {
        this.f45200a.countDown();
    }

    /* renamed from: b */
    public final void m53194b() throws InterruptedException {
        this.f45200a.await();
    }

    /* renamed from: c */
    public final boolean m53195c(long j11, TimeUnit timeUnit) {
        return this.f45200a.await(j11, timeUnit);
    }

    @Override // i10.InterfaceC15262f
    public final void onFailure(Exception exc) {
        this.f45200a.countDown();
    }

    @Override // i10.InterfaceC15264g
    public final void onSuccess(Object obj) {
        this.f45200a.countDown();
    }
}
