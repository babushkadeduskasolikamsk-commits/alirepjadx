package p596s0;

import java.util.concurrent.Executor;

/* renamed from: s0.a */
/* loaded from: classes.dex */
public class C21329a extends AbstractC21331c {

    /* renamed from: c */
    public static volatile C21329a f63285c;

    /* renamed from: d */
    public static final Executor f63286d = new a();

    /* renamed from: e */
    public static final Executor f63287e = new b();

    /* renamed from: a */
    public AbstractC21331c f63288a;

    /* renamed from: b */
    public AbstractC21331c f63289b;

    /* renamed from: s0.a$a */
    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C21329a.m68549e().mo68552c(runnable);
        }
    }

    /* renamed from: s0.a$b */
    public static class b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C21329a.m68549e().mo68550a(runnable);
        }
    }

    public C21329a() {
        C21330b c21330b = new C21330b();
        this.f63289b = c21330b;
        this.f63288a = c21330b;
    }

    /* renamed from: d */
    public static Executor m68548d() {
        return f63287e;
    }

    /* renamed from: e */
    public static C21329a m68549e() {
        if (f63285c != null) {
            return f63285c;
        }
        synchronized (C21329a.class) {
            try {
                if (f63285c == null) {
                    f63285c = new C21329a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f63285c;
    }

    @Override // p596s0.AbstractC21331c
    /* renamed from: a */
    public void mo68550a(Runnable runnable) {
        this.f63288a.mo68550a(runnable);
    }

    @Override // p596s0.AbstractC21331c
    /* renamed from: b */
    public boolean mo68551b() {
        return this.f63288a.mo68551b();
    }

    @Override // p596s0.AbstractC21331c
    /* renamed from: c */
    public void mo68552c(Runnable runnable) {
        this.f63288a.mo68552c(runnable);
    }
}
