package p697w4;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p732x4.InterfaceExecutorC22903a;

/* renamed from: w4.p */
/* loaded from: classes.dex */
public class C22662p implements InterfaceExecutorC22903a {

    /* renamed from: b */
    public final Executor f67357b;

    /* renamed from: c */
    public Runnable f67358c;

    /* renamed from: a */
    public final ArrayDeque f67356a = new ArrayDeque();

    /* renamed from: d */
    public final Object f67359d = new Object();

    /* renamed from: w4.p$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final C22662p f67360a;

        /* renamed from: b */
        public final Runnable f67361b;

        public a(C22662p c22662p, Runnable runnable) {
            this.f67360a = c22662p;
            this.f67361b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f67361b.run();
                synchronized (this.f67360a.f67359d) {
                    this.f67360a.m72205a();
                }
            } catch (Throwable th2) {
                synchronized (this.f67360a.f67359d) {
                    this.f67360a.m72205a();
                    throw th2;
                }
            }
        }
    }

    public C22662p(Executor executor) {
        this.f67357b = executor;
    }

    @Override // p732x4.InterfaceExecutorC22903a
    /* renamed from: U */
    public boolean mo72204U() {
        boolean z11;
        synchronized (this.f67359d) {
            z11 = !this.f67356a.isEmpty();
        }
        return z11;
    }

    /* renamed from: a */
    public void m72205a() {
        Runnable runnable = (Runnable) this.f67356a.poll();
        this.f67358c = runnable;
        if (runnable != null) {
            this.f67357b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f67359d) {
            try {
                this.f67356a.add(new a(this, runnable));
                if (this.f67358c == null) {
                    m72205a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
