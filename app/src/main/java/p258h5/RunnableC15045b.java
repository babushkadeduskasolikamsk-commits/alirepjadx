package p258h5;

import anet.channel.AbstractC3018e;
import anet.channel.AbstractC3021h;
import anet.channel.util.ALog;
import java.util.concurrent.TimeUnit;
import p544r5.AbstractC20664b;

/* renamed from: h5.b */
/* loaded from: classes3.dex */
public class RunnableC15045b implements InterfaceC15047d, Runnable {

    /* renamed from: a */
    public AbstractC3021h f44562a;

    /* renamed from: b */
    public volatile long f44563b = 0;

    /* renamed from: c */
    public volatile boolean f44564c = false;

    /* renamed from: d */
    public long f44565d = 0;

    @Override // p258h5.InterfaceC15047d
    /* renamed from: a */
    public void mo52590a(AbstractC3021h abstractC3021h) {
        if (abstractC3021h == null) {
            throw new NullPointerException("session is null");
        }
        this.f44562a = abstractC3021h;
        long heartbeat = abstractC3021h.getConnStrategy().getHeartbeat();
        this.f44565d = heartbeat;
        if (heartbeat <= 0) {
            this.f44565d = 45000L;
        }
        ALog.m14360f("awcn.DefaultHeartbeatImpl", "heartbeat start", abstractC3021h.mSeq, "session", abstractC3021h, "interval", Long.valueOf(this.f44565d));
        m52592c(this.f44565d);
    }

    @Override // p258h5.InterfaceC15047d
    /* renamed from: b */
    public void mo52591b() {
        this.f44563b = System.currentTimeMillis() + this.f44565d;
    }

    /* renamed from: c */
    public final void m52592c(long j11) {
        try {
            this.f44563b = System.currentTimeMillis() + j11;
            AbstractC20664b.m66112h(this, j11 + 50, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            ALog.m14358d("awcn.DefaultHeartbeatImpl", "Submit heartbeat task failed.", this.f44562a.mSeq, e11, new Object[0]);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f44564c) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f44563b - 1000) {
            m52592c(this.f44563b - jCurrentTimeMillis);
            return;
        }
        if (AbstractC3018e.m14185i()) {
            AbstractC3021h abstractC3021h = this.f44562a;
            ALog.m14359e("awcn.DefaultHeartbeatImpl", "close session in background", abstractC3021h.mSeq, "session", abstractC3021h);
            this.f44562a.close(false);
        } else {
            if (ALog.m14361g(1)) {
                AbstractC3021h abstractC3021h2 = this.f44562a;
                ALog.m14357c("awcn.DefaultHeartbeatImpl", "heartbeat", abstractC3021h2.mSeq, "session", abstractC3021h2);
            }
            this.f44562a.ping(true);
            m52592c(this.f44565d);
        }
    }

    @Override // p258h5.InterfaceC15047d
    public void stop() {
        AbstractC3021h abstractC3021h = this.f44562a;
        if (abstractC3021h == null) {
            return;
        }
        ALog.m14360f("awcn.DefaultHeartbeatImpl", "heartbeat stop", abstractC3021h.mSeq, "session", abstractC3021h);
        this.f44564c = true;
    }
}
