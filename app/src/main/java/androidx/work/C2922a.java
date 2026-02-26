package androidx.work;

import android.os.Build;
import androidx.core.util.InterfaceC1607b;
import androidx.work.impl.C2946d;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p315j$.util.Objects;

/* renamed from: androidx.work.a */
/* loaded from: classes.dex */
public final class C2922a {

    /* renamed from: a */
    public final Executor f10563a;

    /* renamed from: b */
    public final Executor f10564b;

    /* renamed from: c */
    public final AbstractC3004v f10565c;

    /* renamed from: d */
    public final AbstractC2992j f10566d;

    /* renamed from: e */
    public final InterfaceC3001s f10567e;

    /* renamed from: f */
    public final InterfaceC1607b f10568f;

    /* renamed from: g */
    public final InterfaceC1607b f10569g;

    /* renamed from: h */
    public final String f10570h;

    /* renamed from: i */
    public final int f10571i;

    /* renamed from: j */
    public final int f10572j;

    /* renamed from: k */
    public final int f10573k;

    /* renamed from: l */
    public final int f10574l;

    /* renamed from: m */
    public final boolean f10575m;

    /* renamed from: androidx.work.a$a */
    public class a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f10576a = new AtomicInteger(0);

        /* renamed from: b */
        public final /* synthetic */ boolean f10577b;

        public a(boolean z11) {
            this.f10577b = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f10577b ? "WM.task-" : "androidx.work-") + this.f10576a.incrementAndGet());
        }
    }

    /* renamed from: androidx.work.a$b */
    public static final class b {

        /* renamed from: a */
        public Executor f10579a;

        /* renamed from: b */
        public AbstractC3004v f10580b;

        /* renamed from: c */
        public AbstractC2992j f10581c;

        /* renamed from: d */
        public Executor f10582d;

        /* renamed from: e */
        public InterfaceC3001s f10583e;

        /* renamed from: f */
        public InterfaceC1607b f10584f;

        /* renamed from: g */
        public InterfaceC1607b f10585g;

        /* renamed from: h */
        public String f10586h;

        /* renamed from: i */
        public int f10587i = 4;

        /* renamed from: j */
        public int f10588j = 0;

        /* renamed from: k */
        public int f10589k = Integer.MAX_VALUE;

        /* renamed from: l */
        public int f10590l = 20;

        /* renamed from: a */
        public C2922a m13751a() {
            return new C2922a(this);
        }

        /* renamed from: b */
        public b m13752b(String str) {
            this.f10586h = str;
            return this;
        }

        /* renamed from: c */
        public b m13753c(final InterfaceC2929h interfaceC2929h) {
            Objects.requireNonNull(interfaceC2929h);
            this.f10584f = new InterfaceC1607b() { // from class: androidx.work.b
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    interfaceC2929h.handleException((Throwable) obj);
                }
            };
            return this;
        }
    }

    /* renamed from: androidx.work.a$c */
    public interface c {
        /* renamed from: b */
        C2922a mo13754b();
    }

    public C2922a(b bVar) {
        Executor executor = bVar.f10579a;
        if (executor == null) {
            this.f10563a = m13737a(false);
        } else {
            this.f10563a = executor;
        }
        Executor executor2 = bVar.f10582d;
        if (executor2 == null) {
            this.f10575m = true;
            this.f10564b = m13737a(true);
        } else {
            this.f10575m = false;
            this.f10564b = executor2;
        }
        AbstractC3004v abstractC3004v = bVar.f10580b;
        if (abstractC3004v == null) {
            this.f10565c = AbstractC3004v.m14082c();
        } else {
            this.f10565c = abstractC3004v;
        }
        AbstractC2992j abstractC2992j = bVar.f10581c;
        if (abstractC2992j == null) {
            this.f10566d = AbstractC2992j.m14038c();
        } else {
            this.f10566d = abstractC2992j;
        }
        InterfaceC3001s interfaceC3001s = bVar.f10583e;
        if (interfaceC3001s == null) {
            this.f10567e = new C2946d();
        } else {
            this.f10567e = interfaceC3001s;
        }
        this.f10571i = bVar.f10587i;
        this.f10572j = bVar.f10588j;
        this.f10573k = bVar.f10589k;
        this.f10574l = bVar.f10590l;
        this.f10568f = bVar.f10584f;
        this.f10569g = bVar.f10585g;
        this.f10570h = bVar.f10586h;
    }

    /* renamed from: a */
    public final Executor m13737a(boolean z11) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), m13738b(z11));
    }

    /* renamed from: b */
    public final ThreadFactory m13738b(boolean z11) {
        return new a(z11);
    }

    /* renamed from: c */
    public String m13739c() {
        return this.f10570h;
    }

    /* renamed from: d */
    public Executor m13740d() {
        return this.f10563a;
    }

    /* renamed from: e */
    public InterfaceC1607b m13741e() {
        return this.f10568f;
    }

    /* renamed from: f */
    public AbstractC2992j m13742f() {
        return this.f10566d;
    }

    /* renamed from: g */
    public int m13743g() {
        return this.f10573k;
    }

    /* renamed from: h */
    public int m13744h() {
        return Build.VERSION.SDK_INT == 23 ? this.f10574l / 2 : this.f10574l;
    }

    /* renamed from: i */
    public int m13745i() {
        return this.f10572j;
    }

    /* renamed from: j */
    public int m13746j() {
        return this.f10571i;
    }

    /* renamed from: k */
    public InterfaceC3001s m13747k() {
        return this.f10567e;
    }

    /* renamed from: l */
    public InterfaceC1607b m13748l() {
        return this.f10569g;
    }

    /* renamed from: m */
    public Executor m13749m() {
        return this.f10564b;
    }

    /* renamed from: n */
    public AbstractC3004v m13750n() {
        return this.f10565c;
    }
}
