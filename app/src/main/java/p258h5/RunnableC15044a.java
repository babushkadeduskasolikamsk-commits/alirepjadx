package p258h5;

import anet.channel.AbstractC3021h;
import java.util.concurrent.TimeUnit;
import p544r5.AbstractC20664b;

/* renamed from: h5.a */
/* loaded from: classes.dex */
public class RunnableC15044a implements InterfaceC15047d, Runnable {

    /* renamed from: a */
    public AbstractC3021h f44560a = null;

    /* renamed from: b */
    public volatile boolean f44561b = false;

    @Override // p258h5.InterfaceC15047d
    /* renamed from: a */
    public void mo52590a(AbstractC3021h abstractC3021h) {
        if (abstractC3021h == null) {
            throw new NullPointerException("session is null");
        }
        this.f44560a = abstractC3021h;
        run();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f44561b) {
            return;
        }
        this.f44560a.ping(true);
        AbstractC20664b.m66112h(this, 45000L, TimeUnit.MILLISECONDS);
    }

    @Override // p258h5.InterfaceC15047d
    public void stop() {
        this.f44561b = true;
    }

    @Override // p258h5.InterfaceC15047d
    /* renamed from: b */
    public void mo52591b() {
    }
}
