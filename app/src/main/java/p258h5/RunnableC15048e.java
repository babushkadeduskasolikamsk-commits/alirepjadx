package p258h5;

import anet.channel.AbstractC3021h;
import java.util.concurrent.TimeUnit;
import p544r5.AbstractC20664b;

/* renamed from: h5.e */
/* loaded from: classes3.dex */
public class RunnableC15048e implements InterfaceC15047d, Runnable {

    /* renamed from: a */
    public AbstractC3021h f44566a = null;

    /* renamed from: b */
    public volatile boolean f44567b = false;

    /* renamed from: c */
    public volatile long f44568c = System.currentTimeMillis();

    @Override // p258h5.InterfaceC15047d
    /* renamed from: a */
    public void mo52590a(AbstractC3021h abstractC3021h) {
        if (abstractC3021h == null) {
            throw new NullPointerException("session is null");
        }
        this.f44566a = abstractC3021h;
        this.f44568c = System.currentTimeMillis() + 45000;
        AbstractC20664b.m66112h(this, 45000L, TimeUnit.MILLISECONDS);
    }

    @Override // p258h5.InterfaceC15047d
    /* renamed from: b */
    public void mo52591b() {
        this.f44568c = System.currentTimeMillis() + 45000;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f44567b) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f44568c - 1000) {
            AbstractC20664b.m66112h(this, this.f44568c - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
        } else {
            this.f44566a.close(false);
        }
    }

    @Override // p258h5.InterfaceC15047d
    public void stop() {
        this.f44567b = true;
    }
}
