package com.google.firebase.crashlytics.internal.common;

import a40.C0110a;
import a40.C0112c;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.settings.InterfaceC12082i;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import t30.C21734g;
import t30.C21738k;
import t30.InterfaceC21728a;
import u30.InterfaceC21988a;
import v30.InterfaceC22362a;
import v30.InterfaceC22363b;
import w30.C22636f;
import w30.C22646p;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.common.y */
/* loaded from: classes.dex */
public class C12028y {

    /* renamed from: a */
    public final Context f36345a;

    /* renamed from: b */
    public final C12096f f36346b;

    /* renamed from: c */
    public final C11992e0 f36347c;

    /* renamed from: f */
    public C12029z f36350f;

    /* renamed from: g */
    public C12029z f36351g;

    /* renamed from: h */
    public boolean f36352h;

    /* renamed from: i */
    public C12011o f36353i;

    /* renamed from: j */
    public final C12000i0 f36354j;

    /* renamed from: k */
    public final C23132g f36355k;

    /* renamed from: l */
    public final InterfaceC22363b f36356l;

    /* renamed from: m */
    public final InterfaceC21988a f36357m;

    /* renamed from: n */
    public final C12005l f36358n;

    /* renamed from: o */
    public final InterfaceC21728a f36359o;

    /* renamed from: p */
    public final C21738k f36360p;

    /* renamed from: q */
    public final CrashlyticsWorkers f36361q;

    /* renamed from: e */
    public final long f36349e = System.currentTimeMillis();

    /* renamed from: d */
    public final C12010n0 f36348d = new C12010n0();

    public C12028y(C12096f c12096f, C12000i0 c12000i0, InterfaceC21728a interfaceC21728a, C11992e0 c11992e0, InterfaceC22363b interfaceC22363b, InterfaceC21988a interfaceC21988a, C23132g c23132g, C12005l c12005l, C21738k c21738k, CrashlyticsWorkers crashlyticsWorkers) {
        this.f36346b = c12096f;
        this.f36347c = c11992e0;
        this.f36345a = c12096f.m43498l();
        this.f36354j = c12000i0;
        this.f36359o = interfaceC21728a;
        this.f36356l = interfaceC22363b;
        this.f36357m = interfaceC21988a;
        this.f36355k = c23132g;
        this.f36358n = c12005l;
        this.f36360p = c21738k;
        this.f36361q = crashlyticsWorkers;
    }

    /* renamed from: n */
    public static String m43351n() {
        return "19.4.4";
    }

    /* renamed from: o */
    public static boolean m43352o(String str, boolean z11) {
        if (!z11) {
            C21734g.m69545f().m69553i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    /* renamed from: i */
    public final void m43353i() {
        try {
            this.f36352h = Boolean.TRUE.equals((Boolean) this.f36361q.f36366a.m43394d().submit(new Callable() { // from class: com.google.firebase.crashlytics.internal.common.t
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f36333a.f36353i.m43299r());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f36352h = false;
        }
    }

    /* renamed from: j */
    public boolean m43354j() {
        return this.f36350f.m43368c();
    }

    /* renamed from: k */
    public final void m43355k(InterfaceC12082i interfaceC12082i) {
        CrashlyticsWorkers.m43372c();
        m43361s();
        try {
            try {
                this.f36356l.mo68723a(new InterfaceC22362a() { // from class: com.google.firebase.crashlytics.internal.common.w
                    @Override // v30.InterfaceC22362a
                    /* renamed from: a */
                    public final void mo43342a(String str) {
                        this.f36341a.m43358p(str);
                    }
                });
                this.f36353i.m43290Q();
                if (!interfaceC12082i.mo43430b().f36388b.f36395a) {
                    C21734g.m69545f().m69547b("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f36353i.m43306y(interfaceC12082i)) {
                    C21734g.m69545f().m69555k("Previous sessions could not be finalized.");
                }
                this.f36353i.m43294U(interfaceC12082i.mo43429a());
                m43360r();
            } catch (Exception e11) {
                C21734g.m69545f().m69550e("Crashlytics encountered a problem during asynchronous initialization.", e11);
                m43360r();
            }
        } catch (Throwable th2) {
            m43360r();
            throw th2;
        }
    }

    /* renamed from: l */
    public Task m43356l(final InterfaceC12082i interfaceC12082i) {
        return this.f36361q.f36366a.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f36315a.m43355k(interfaceC12082i);
            }
        });
    }

    /* renamed from: m */
    public final void m43357m(final InterfaceC12082i interfaceC12082i) throws ExecutionException, InterruptedException, TimeoutException {
        Future<?> futureSubmit = this.f36361q.f36366a.m43394d().submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f36339a.m43355k(interfaceC12082i);
            }
        });
        C21734g.m69545f().m69547b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e11) {
            C21734g.m69545f().m69550e("Crashlytics was interrupted during initialization.", e11);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e12) {
            C21734g.m69545f().m69550e("Crashlytics encountered a problem during initialization.", e12);
        } catch (TimeoutException e13) {
            C21734g.m69545f().m69550e("Crashlytics timed out during initialization.", e13);
        }
    }

    /* renamed from: p */
    public void m43358p(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f36349e;
        this.f36361q.f36366a.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.u
            @Override // java.lang.Runnable
            public final void run() {
                C12028y c12028y = this.f36335a;
                c12028y.f36361q.f36367b.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        c12028y.f36353i.m43298Y(j, str);
                    }
                });
            }
        });
    }

    /* renamed from: q */
    public void m43359q(final Throwable th2, final Map map) {
        this.f36361q.f36366a.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f36330a.f36353i.m43297X(Thread.currentThread(), th2, map);
            }
        });
    }

    /* renamed from: r */
    public void m43360r() {
        CrashlyticsWorkers.m43372c();
        try {
            if (this.f36350f.m43369d()) {
                return;
            }
            C21734g.m69545f().m69555k("Initialization marker file was not properly removed.");
        } catch (Exception e11) {
            C21734g.m69545f().m69550e("Problem encountered deleting Crashlytics initialization marker.", e11);
        }
    }

    /* renamed from: s */
    public void m43361s() {
        CrashlyticsWorkers.m43372c();
        this.f36350f.m43366a();
        C21734g.m69545f().m69553i("Initialization marker file was created.");
    }

    /* renamed from: t */
    public boolean m43362t(C11983a c11983a, InterfaceC12082i interfaceC12082i) {
        if (!m43352o(c11983a.f36197b, CommonUtils.m43124i(this.f36345a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strM43215c = new C11997h().m43215c();
        try {
            this.f36351g = new C12029z("crash_marker", this.f36355k);
            this.f36350f = new C12029z("initialization_marker", this.f36355k);
            C22646p c22646p = new C22646p(strM43215c, this.f36355k, this.f36361q);
            C22636f c22636f = new C22636f(this.f36355k);
            C0110a c0110a = new C0110a(1024, new C0112c(10));
            this.f36360p.m69564b(c22646p);
            this.f36353i = new C12011o(this.f36345a, this.f36354j, this.f36347c, this.f36355k, this.f36351g, c11983a, c22646p, c22636f, C12018r0.m43318j(this.f36345a, this.f36354j, this.f36355k, c11983a, c22636f, c22646p, c0110a, interfaceC12082i, this.f36348d, this.f36358n, this.f36361q), this.f36359o, this.f36357m, this.f36358n, this.f36361q);
            boolean zM43354j = m43354j();
            m43353i();
            this.f36353i.m43304w(strM43215c, Thread.getDefaultUncaughtExceptionHandler(), interfaceC12082i);
            if (!zM43354j || !CommonUtils.m43119d(this.f36345a)) {
                C21734g.m69545f().m69547b("Successfully configured exception handler.");
                return true;
            }
            C21734g.m69545f().m69547b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            m43357m(interfaceC12082i);
            return false;
        } catch (Exception e11) {
            C21734g.m69545f().m69550e("Crashlytics was not started due to an exception during initialization", e11);
            this.f36353i = null;
            return false;
        }
    }

    /* renamed from: u */
    public void m43363u(Boolean bool) {
        this.f36347c.m43196h(bool);
    }

    /* renamed from: v */
    public void m43364v(final String str, final String str2) {
        this.f36361q.f36366a.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f36320a.f36353i.m43291R(str, str2);
            }
        });
    }

    /* renamed from: w */
    public void m43365w(final String str) {
        this.f36361q.f36366a.m43395e(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f36318a.f36353i.m43293T(str);
            }
        });
    }
}
