package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC2995m;
import androidx.work.AbstractC3000r;
import androidx.work.C2922a;
import androidx.work.C2998p;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.InterfaceC2997o;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p448o4.C19565b;
import p507q4.C20363d;
import p615t4.C21752n;
import p667v4.C22379m;
import p697w4.AbstractRunnableC22648b;
import p697w4.C22660n;
import p697w4.RunnableC22663q;
import p697w4.RunnableC22664r;
import p732x4.C22906d;
import p732x4.InterfaceC22905c;

/* renamed from: androidx.work.impl.e0 */
/* loaded from: classes.dex */
public class C2949e0 extends WorkManager {

    /* renamed from: k */
    public static final String f10693k = AbstractC2995m.m14049i("WorkManagerImpl");

    /* renamed from: l */
    public static C2949e0 f10694l = null;

    /* renamed from: m */
    public static C2949e0 f10695m = null;

    /* renamed from: n */
    public static final Object f10696n = new Object();

    /* renamed from: a */
    public Context f10697a;

    /* renamed from: b */
    public C2922a f10698b;

    /* renamed from: c */
    public WorkDatabase f10699c;

    /* renamed from: d */
    public InterfaceC22905c f10700d;

    /* renamed from: e */
    public List f10701e;

    /* renamed from: f */
    public C2973r f10702f;

    /* renamed from: g */
    public C22660n f10703g;

    /* renamed from: h */
    public boolean f10704h;

    /* renamed from: i */
    public BroadcastReceiver.PendingResult f10705i;

    /* renamed from: j */
    public final C21752n f10706j;

    /* renamed from: androidx.work.impl.e0$a */
    public static class a {
        /* renamed from: a */
        public static boolean m13913a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public C2949e0(Context context, C2922a c2922a, InterfaceC22905c interfaceC22905c) {
        this(context, c2922a, interfaceC22905c, context.getResources().getBoolean(AbstractC3000r.f10885a));
    }

    /* renamed from: i */
    public static void m13891i(Context context, C2922a c2922a) {
        synchronized (f10696n) {
            try {
                C2949e0 c2949e0 = f10694l;
                if (c2949e0 != null && f10695m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c2949e0 == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f10695m == null) {
                        f10695m = new C2949e0(applicationContext, c2922a, new C22906d(c2922a.m13749m()));
                    }
                    f10694l = f10695m;
                }
            } finally {
            }
        }
    }

    /* renamed from: o */
    public static C2949e0 m13892o() {
        synchronized (f10696n) {
            try {
                C2949e0 c2949e0 = f10694l;
                if (c2949e0 != null) {
                    return c2949e0;
                }
                return f10695m;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static C2949e0 m13893p(Context context) {
        C2949e0 c2949e0M13892o;
        synchronized (f10696n) {
            try {
                c2949e0M13892o = m13892o();
                if (c2949e0M13892o == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof C2922a.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    m13891i(applicationContext, ((C2922a.c) applicationContext).mo13754b());
                    c2949e0M13892o = m13893p(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2949e0M13892o;
    }

    /* renamed from: A */
    public void m13894A(C2987v c2987v) {
        m13895B(c2987v, null);
    }

    /* renamed from: B */
    public void m13895B(C2987v c2987v, WorkerParameters.C2921a c2921a) {
        this.f10700d.mo72564c(new RunnableC22663q(this, c2987v, c2921a));
    }

    /* renamed from: C */
    public void m13896C(C22379m c22379m) {
        this.f10700d.mo72564c(new RunnableC22664r(this, new C2987v(c22379m), true));
    }

    /* renamed from: D */
    public void m13897D(C2987v c2987v) {
        this.f10700d.mo72564c(new RunnableC22664r(this, c2987v, false));
    }

    @Override // androidx.work.WorkManager
    /* renamed from: a */
    public InterfaceC2997o mo13718a(String str) {
        AbstractRunnableC22648b abstractRunnableC22648bM72164c = AbstractRunnableC22648b.m72164c(str, this, true);
        this.f10700d.mo72564c(abstractRunnableC22648bM72164c);
        return abstractRunnableC22648bM72164c.m72166d();
    }

    @Override // androidx.work.WorkManager
    /* renamed from: c */
    public InterfaceC2997o mo13720c(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new C2989x(this, list).m14027a();
    }

    @Override // androidx.work.WorkManager
    /* renamed from: d */
    public InterfaceC2997o mo13721d(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, C2998p c2998p) {
        return existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE ? WorkerUpdater.m13821c(this, str, c2998p) : m13900l(str, existingPeriodicWorkPolicy, c2998p).m14027a();
    }

    @Override // androidx.work.WorkManager
    /* renamed from: f */
    public InterfaceC2997o mo13723f(String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        return new C2989x(this, str, existingWorkPolicy, list).m14027a();
    }

    /* renamed from: j */
    public InterfaceC2997o m13898j(UUID uuid) {
        AbstractRunnableC22648b abstractRunnableC22648bM72163b = AbstractRunnableC22648b.m72163b(uuid, this);
        this.f10700d.mo72564c(abstractRunnableC22648bM72163b);
        return abstractRunnableC22648bM72163b.m72166d();
    }

    /* renamed from: k */
    public List m13899k(Context context, C2922a c2922a, C21752n c21752n) {
        return Arrays.asList(AbstractC2976u.m13976a(context, this), new C19565b(context, c2922a, c21752n, this));
    }

    /* renamed from: l */
    public C2989x m13900l(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, C2998p c2998p) {
        return new C2989x(this, str, existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP ? ExistingWorkPolicy.KEEP : ExistingWorkPolicy.REPLACE, Collections.singletonList(c2998p));
    }

    /* renamed from: m */
    public Context m13901m() {
        return this.f10697a;
    }

    /* renamed from: n */
    public C2922a m13902n() {
        return this.f10698b;
    }

    /* renamed from: q */
    public C22660n m13903q() {
        return this.f10703g;
    }

    /* renamed from: r */
    public C2973r m13904r() {
        return this.f10702f;
    }

    /* renamed from: s */
    public List m13905s() {
        return this.f10701e;
    }

    /* renamed from: t */
    public C21752n m13906t() {
        return this.f10706j;
    }

    /* renamed from: u */
    public WorkDatabase m13907u() {
        return this.f10699c;
    }

    /* renamed from: v */
    public InterfaceC22905c m13908v() {
        return this.f10700d;
    }

    /* renamed from: w */
    public final void m13909w(Context context, C2922a c2922a, InterfaceC22905c interfaceC22905c, WorkDatabase workDatabase, List list, C2973r c2973r) {
        Context applicationContext = context.getApplicationContext();
        this.f10697a = applicationContext;
        this.f10698b = c2922a;
        this.f10700d = interfaceC22905c;
        this.f10699c = workDatabase;
        this.f10701e = list;
        this.f10702f = c2973r;
        this.f10703g = new C22660n(workDatabase);
        this.f10704h = false;
        if (Build.VERSION.SDK_INT >= 24 && a.m13913a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f10700d.mo72564c(new ForceStopRunnable(applicationContext, this));
    }

    /* renamed from: x */
    public void m13910x() {
        synchronized (f10696n) {
            try {
                this.f10704h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f10705i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f10705i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: y */
    public void m13911y() {
        if (Build.VERSION.SDK_INT >= 23) {
            C20363d.m65181b(m13901m());
        }
        m13907u().mo13803k0().mo71362m();
        AbstractC2976u.m13977b(m13902n(), m13907u(), m13905s());
    }

    /* renamed from: z */
    public void m13912z(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f10696n) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f10705i;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f10705i = pendingResult;
                if (this.f10704h) {
                    pendingResult.finish();
                    this.f10705i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C2949e0(Context context, C2922a c2922a, InterfaceC22905c interfaceC22905c, boolean z11) {
        this(context, c2922a, interfaceC22905c, WorkDatabase.m13797e0(context.getApplicationContext(), interfaceC22905c.mo72563b(), z11));
    }

    public C2949e0(Context context, C2922a c2922a, InterfaceC22905c interfaceC22905c, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        AbstractC2995m.m14048h(new AbstractC2995m.a(c2922a.m13746j()));
        C21752n c21752n = new C21752n(applicationContext, interfaceC22905c);
        this.f10706j = c21752n;
        List listM13899k = m13899k(applicationContext, c2922a, c21752n);
        m13909w(context, c2922a, interfaceC22905c, workDatabase, listM13899k, new C2973r(context, c2922a, interfaceC22905c, workDatabase, listM13899k));
    }
}
