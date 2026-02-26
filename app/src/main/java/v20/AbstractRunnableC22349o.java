package v20;

import i10.C15270j;

/* renamed from: v20.o */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC22349o implements Runnable {

    /* renamed from: a */
    public final C15270j f66387a;

    public AbstractRunnableC22349o() {
        this.f66387a = null;
    }

    /* renamed from: a */
    public void mo64320a(Exception exc) {
        C15270j c15270j = this.f66387a;
        if (c15270j != null) {
            c15270j.m53170d(exc);
        }
    }

    /* renamed from: b */
    public abstract void mo64321b();

    /* renamed from: c */
    public final C15270j m71257c() {
        return this.f66387a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo64321b();
        } catch (Exception e11) {
            mo64320a(e11);
        }
    }

    public AbstractRunnableC22349o(C15270j c15270j) {
        this.f66387a = c15270j;
    }
}
