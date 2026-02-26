package i10;

import p315j$.util.Objects;

/* renamed from: i10.v */
/* loaded from: classes5.dex */
public final class RunnableC15286v implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15287w f45220a;

    public RunnableC15286v(C15287w c15287w) {
        Objects.requireNonNull(c15287w);
        this.f45220a = c15287w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15287w c15287w = this.f45220a;
        synchronized (c15287w.m53202a()) {
            try {
                if (c15287w.m53203c() != null) {
                    c15287w.m53203c().mo17536a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
