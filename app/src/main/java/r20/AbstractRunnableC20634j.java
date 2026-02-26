package r20;

import i10.C15270j;

/* renamed from: r20.j */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC20634j implements Runnable {

    /* renamed from: a */
    public final C15270j f60756a;

    public AbstractRunnableC20634j() {
        this.f60756a = null;
    }

    /* renamed from: a */
    public abstract void mo40428a();

    /* renamed from: b */
    public final C15270j m66027b() {
        return this.f60756a;
    }

    /* renamed from: c */
    public final void m66028c(Exception exc) {
        C15270j c15270j = this.f60756a;
        if (c15270j != null) {
            c15270j.m53170d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo40428a();
        } catch (Exception e11) {
            m66028c(e11);
        }
    }

    public AbstractRunnableC20634j(C15270j c15270j) {
        this.f60756a = c15270j;
    }
}
