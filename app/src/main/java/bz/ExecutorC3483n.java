package bz;

import java.util.concurrent.Executor;
import p233fz.AbstractC14656a;

/* renamed from: bz.n */
/* loaded from: classes.dex */
public class ExecutorC3483n implements Executor {

    /* renamed from: a */
    public final Executor f12142a;

    /* renamed from: bz.n$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final Runnable f12143a;

        public a(Runnable runnable) {
            this.f12143a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f12143a.run();
            } catch (Exception e11) {
                AbstractC14656a.m51653d("Executor", "Background execution failure.", e11);
            }
        }
    }

    public ExecutorC3483n(Executor executor) {
        this.f12142a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f12142a.execute(new a(runnable));
    }
}
