package n20;

import i10.C15270j;

/* renamed from: n20.q */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC19359q implements Runnable {

    /* renamed from: a */
    public final C15270j f56761a;

    public AbstractRunnableC19359q() {
        this.f56761a = null;
    }

    /* renamed from: a */
    public abstract void mo40406a();

    /* renamed from: b */
    public final C15270j m62100b() {
        return this.f56761a;
    }

    /* renamed from: c */
    public final void m62101c(Exception exc) {
        C15270j c15270j = this.f56761a;
        if (c15270j != null) {
            c15270j.m53170d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo40406a();
        } catch (Exception e11) {
            m62101c(e11);
        }
    }

    public AbstractRunnableC19359q(C15270j c15270j) {
        this.f56761a = c15270j;
    }
}
