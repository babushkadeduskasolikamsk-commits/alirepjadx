package p448o4;

import androidx.work.AbstractC2995m;
import androidx.work.InterfaceC3001s;
import java.util.HashMap;
import java.util.Map;
import p667v4.C22387u;

/* renamed from: o4.a */
/* loaded from: classes.dex */
public class C19564a {

    /* renamed from: d */
    public static final String f57466d = AbstractC2995m.m14049i("DelayedWorkTracker");

    /* renamed from: a */
    public final C19565b f57467a;

    /* renamed from: b */
    public final InterfaceC3001s f57468b;

    /* renamed from: c */
    public final Map f57469c = new HashMap();

    /* renamed from: o4.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C22387u f57470a;

        public a(C22387u c22387u) {
            this.f57470a = c22387u;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC2995m.m14047e().mo14050a(C19564a.f57466d, "Scheduling work " + this.f57470a.f66478a);
            C19564a.this.f57467a.mo13973a(this.f57470a);
        }
    }

    public C19564a(C19565b c19565b, InterfaceC3001s interfaceC3001s) {
        this.f57467a = c19565b;
        this.f57468b = interfaceC3001s;
    }

    /* renamed from: a */
    public void m62590a(C22387u c22387u) {
        Runnable runnable = (Runnable) this.f57469c.remove(c22387u.f66478a);
        if (runnable != null) {
            this.f57468b.mo13889a(runnable);
        }
        a aVar = new a(c22387u);
        this.f57469c.put(c22387u.f66478a, aVar);
        this.f57468b.mo13890b(c22387u.m71341c() - System.currentTimeMillis(), aVar);
    }

    /* renamed from: b */
    public void m62591b(String str) {
        Runnable runnable = (Runnable) this.f57469c.remove(str);
        if (runnable != null) {
            this.f57468b.mo13889a(runnable);
        }
    }
}
