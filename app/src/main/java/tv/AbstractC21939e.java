package tv;

import java.util.concurrent.Executor;

/* renamed from: tv.e */
/* loaded from: classes.dex */
public abstract class AbstractC21939e {

    /* renamed from: a */
    public static final Executor f65318a = new a();

    /* renamed from: b */
    public static final Executor f65319b = new b();

    /* renamed from: tv.e$a */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            AbstractC21946l.m70077w(runnable);
        }
    }

    /* renamed from: tv.e$b */
    public class b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m70041a() {
        return f65319b;
    }

    /* renamed from: b */
    public static Executor m70042b() {
        return f65318a;
    }
}
