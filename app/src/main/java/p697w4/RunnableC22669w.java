package p697w4;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC2994l;
import androidx.work.AbstractC2995m;
import androidx.work.C2927f;
import androidx.work.InterfaceC2928g;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import p667v4.C22387u;
import p732x4.InterfaceC22905c;

/* renamed from: w4.w */
/* loaded from: classes.dex */
public class RunnableC22669w implements Runnable {

    /* renamed from: g */
    public static final String f67374g = AbstractC2995m.m14049i("WorkForegroundRunnable");

    /* renamed from: a */
    public final C2986a f67375a = C2986a.m14013t();

    /* renamed from: b */
    public final Context f67376b;

    /* renamed from: c */
    public final C22387u f67377c;

    /* renamed from: d */
    public final AbstractC2994l f67378d;

    /* renamed from: e */
    public final InterfaceC2928g f67379e;

    /* renamed from: f */
    public final InterfaceC22905c f67380f;

    /* renamed from: w4.w$a */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C2986a f67381a;

        public a(C2986a c2986a) {
            this.f67381a = c2986a;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (RunnableC22669w.this.f67375a.isCancelled()) {
                return;
            }
            try {
                C2927f c2927f = (C2927f) this.f67381a.get();
                if (c2927f == null) {
                    throw new IllegalStateException("Worker was marked important (" + RunnableC22669w.this.f67377c.f66480c + ") but did not provide ForegroundInfo");
                }
                AbstractC2995m.m14047e().mo14050a(RunnableC22669w.f67374g, "Updating notification for " + RunnableC22669w.this.f67377c.f66480c);
                RunnableC22669w runnableC22669w = RunnableC22669w.this;
                runnableC22669w.f67375a.mo14005r(runnableC22669w.f67379e.mo13795a(runnableC22669w.f67376b, runnableC22669w.f67378d.getId(), c2927f));
            } catch (Throwable th2) {
                RunnableC22669w.this.f67375a.mo14004q(th2);
            }
        }
    }

    public RunnableC22669w(Context context, C22387u c22387u, AbstractC2994l abstractC2994l, InterfaceC2928g interfaceC2928g, InterfaceC22905c interfaceC22905c) {
        this.f67376b = context;
        this.f67377c = c22387u;
        this.f67378d = abstractC2994l;
        this.f67379e = interfaceC2928g;
        this.f67380f = interfaceC22905c;
    }

    /* renamed from: a */
    public static /* synthetic */ void m72209a(RunnableC22669w runnableC22669w, C2986a c2986a) {
        if (runnableC22669w.f67375a.isCancelled()) {
            c2986a.cancel(true);
        } else {
            c2986a.mo14005r(runnableC22669w.f67378d.getForegroundInfoAsync());
        }
    }

    /* renamed from: b */
    public InterfaceFutureC11769o m72210b() {
        return this.f67375a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f67377c.f66494q || Build.VERSION.SDK_INT >= 31) {
            this.f67375a.mo14003p(null);
            return;
        }
        final C2986a c2986aM14013t = C2986a.m14013t();
        this.f67380f.mo72562a().execute(new Runnable() { // from class: w4.v
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC22669w.m72209a(this.f67372a, c2986aM14013t);
            }
        });
        c2986aM14013t.mo5612b(new a(c2986aM14013t), this.f67380f.mo72562a());
    }
}
