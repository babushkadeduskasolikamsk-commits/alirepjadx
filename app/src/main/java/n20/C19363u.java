package n20;

/* renamed from: n20.u */
/* loaded from: classes5.dex */
public final class C19363u extends AbstractRunnableC19359q {

    /* renamed from: b */
    public final /* synthetic */ C19342a0 f56768b;

    public C19363u(C19342a0 c19342a0) {
        this.f56768b = c19342a0;
    }

    @Override // n20.AbstractRunnableC19359q
    /* renamed from: a */
    public final void mo40406a() {
        synchronized (this.f56768b.f56737f) {
            try {
                if (this.f56768b.f56742k.get() > 0 && this.f56768b.f56742k.decrementAndGet() > 0) {
                    this.f56768b.f56733b.m62098c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C19342a0 c19342a0 = this.f56768b;
                if (c19342a0.f56744m != null) {
                    c19342a0.f56733b.m62098c("Unbind from service.", new Object[0]);
                    C19342a0 c19342a02 = this.f56768b;
                    c19342a02.f56732a.unbindService(c19342a02.f56743l);
                    this.f56768b.f56738g = false;
                    this.f56768b.f56744m = null;
                    this.f56768b.f56743l = null;
                }
                this.f56768b.m62082w();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
