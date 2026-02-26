package com.google.firebase.remoteconfig;

import android.app.Application;
import android.content.Context;
import b00.ComponentCallbacks2C3138c;
import com.google.firebase.C12096f;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.remoteconfig.internal.C12249b;
import com.google.firebase.remoteconfig.internal.C12251d;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import f50.C14432e;
import f50.C14439l;
import f50.C14440m;
import f50.C14443p;
import f50.C14445r;
import g50.C14752a;
import g50.C14756e;
import h50.InterfaceC15049a;
import i10.AbstractC15274l;
import i50.InterfaceC15322f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import k40.InterfaceC17676b;
import l40.InterfaceC18858g;
import n00.C19275i;
import n00.InterfaceC19270d;
import n00.InterfaceC19272f;
import p030b2.AbstractC3269r;
import p30.InterfaceC20048a;

/* renamed from: com.google.firebase.remoteconfig.r */
/* loaded from: classes.dex */
public class C12264r implements InterfaceC15049a {

    /* renamed from: j */
    public static final InterfaceC19272f f36862j = C19275i.m61918b();

    /* renamed from: k */
    public static final Random f36863k = new Random();

    /* renamed from: l */
    public static final Map f36864l = new HashMap();

    /* renamed from: a */
    public final Map f36865a;

    /* renamed from: b */
    public final Context f36866b;

    /* renamed from: c */
    public final ScheduledExecutorService f36867c;

    /* renamed from: d */
    public final C12096f f36868d;

    /* renamed from: e */
    public final InterfaceC18858g f36869e;

    /* renamed from: f */
    public final FirebaseABTesting f36870f;

    /* renamed from: g */
    public final InterfaceC17676b f36871g;

    /* renamed from: h */
    public final String f36872h;

    /* renamed from: i */
    public Map f36873i;

    /* renamed from: com.google.firebase.remoteconfig.r$a */
    public static class a implements ComponentCallbacks2C3138c.a {

        /* renamed from: a */
        public static final AtomicReference f36874a = new AtomicReference();

        /* renamed from: c */
        public static void m44330c(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference = f36874a;
            if (atomicReference.get() == null) {
                a aVar = new a();
                if (AbstractC3269r.m14909a(atomicReference, null, aVar)) {
                    ComponentCallbacks2C3138c.m14605c(application);
                    ComponentCallbacks2C3138c.m14604b().m14606a(aVar);
                }
            }
        }

        @Override // b00.ComponentCallbacks2C3138c.a
        /* renamed from: a */
        public void mo14610a(boolean z11) {
            C12264r.m44318q(z11);
        }
    }

    public C12264r(Context context, ScheduledExecutorService scheduledExecutorService, C12096f c12096f, InterfaceC18858g interfaceC18858g, FirebaseABTesting firebaseABTesting, InterfaceC17676b interfaceC17676b) {
        this(context, scheduledExecutorService, c12096f, interfaceC18858g, firebaseABTesting, interfaceC17676b, true);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC20048a m44312b() {
        return null;
    }

    /* renamed from: k */
    public static C14445r m44314k(C12096f c12096f, String str, InterfaceC17676b interfaceC17676b) {
        if (m44317p(c12096f) && str.equals("firebase")) {
            return new C14445r(interfaceC17676b);
        }
        return null;
    }

    /* renamed from: n */
    public static C12251d m44315n(Context context, String str, String str2) {
        return new C12251d(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    /* renamed from: o */
    public static boolean m44316o(C12096f c12096f, String str) {
        return str.equals("firebase") && m44317p(c12096f);
    }

    /* renamed from: p */
    public static boolean m44317p(C12096f c12096f) {
        return c12096f.m43499o().equals("[DEFAULT]");
    }

    /* renamed from: q */
    public static synchronized void m44318q(boolean z11) {
        Iterator it = f36864l.values().iterator();
        while (it.hasNext()) {
            ((C12254k) it.next()).m44298w(z11);
        }
    }

    @Override // h50.InterfaceC15049a
    /* renamed from: a */
    public void mo44319a(String str, InterfaceC15322f interfaceC15322f) {
        m44321e(str).m44293q().m51917e(interfaceC15322f);
    }

    /* renamed from: d */
    public synchronized C12254k m44320d(C12096f c12096f, String str, InterfaceC18858g interfaceC18858g, FirebaseABTesting firebaseABTesting, Executor executor, C14432e c14432e, C14432e c14432e2, C14432e c14432e3, ConfigFetchHandler configFetchHandler, C14439l c14439l, C12251d c12251d, C14756e c14756e) throws Throwable {
        C12264r c12264r;
        String str2;
        try {
            try {
                if (this.f36865a.containsKey(str)) {
                    c12264r = this;
                    str2 = str;
                } else {
                    c12264r = this;
                    str2 = str;
                    C12254k c12254k = new C12254k(this.f36866b, c12096f, interfaceC18858g, m44316o(c12096f, str) ? firebaseABTesting : null, executor, c14432e, c14432e2, c14432e3, configFetchHandler, c14439l, c12251d, m44327l(c12096f, interfaceC18858g, configFetchHandler, c14432e2, this.f36866b, str, c12251d), c14756e);
                    c12254k.m44299x();
                    c12264r.f36865a.put(str2, c12254k);
                    f36864l.put(str2, c12254k);
                }
                return (C12254k) c12264r.f36865a.get(str2);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* renamed from: e */
    public synchronized C12254k m44321e(String str) throws Throwable {
        Throwable th2;
        try {
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            C14432e c14432eM44322f = m44322f(str, "fetch");
            C14432e c14432eM44322f2 = m44322f(str, "activate");
            C14432e c14432eM44322f3 = m44322f(str, "defaults");
            C12251d c12251dM44315n = m44315n(this.f36866b, this.f36872h, str);
            C14439l c14439lM44326j = m44326j(c14432eM44322f2, c14432eM44322f3);
            final C14445r c14445rM44314k = m44314k(this.f36868d, str, this.f36871g);
            if (c14445rM44314k != null) {
                try {
                    c14439lM44326j.m50847b(new InterfaceC19270d() { // from class: com.google.firebase.remoteconfig.o
                        @Override // n00.InterfaceC19270d
                        public final void accept(Object obj, Object obj2) {
                            c14445rM44314k.m50865a((String) obj, (C12249b) obj2);
                        }
                    });
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            }
            return m44320d(this.f36868d, str, this.f36869e, this.f36870f, this.f36867c, c14432eM44322f, c14432eM44322f2, c14432eM44322f3, m44324h(str, c14432eM44322f, c12251dM44315n), c14439lM44326j, c12251dM44315n, m44328m(c14432eM44322f2, c14432eM44322f3));
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* renamed from: f */
    public final C14432e m44322f(String str, String str2) {
        return C14432e.m50832h(this.f36867c, C14443p.m50858c(this.f36866b, String.format("%s_%s_%s_%s.json", "frc", this.f36872h, str, str2)));
    }

    /* renamed from: g */
    public C12254k m44323g() {
        return m44321e("firebase");
    }

    /* renamed from: h */
    public synchronized ConfigFetchHandler m44324h(String str, C14432e c14432e, C12251d c12251d) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return new ConfigFetchHandler(this.f36869e, m44317p(this.f36868d) ? this.f36871g : new InterfaceC17676b() { // from class: com.google.firebase.remoteconfig.q
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return C12264r.m44312b();
            }
        }, this.f36867c, f36862j, f36863k, c14432e, m44325i(this.f36868d.m43500p().m43627b(), str, c12251d), c12251d, this.f36873i);
    }

    /* renamed from: i */
    public ConfigFetchHttpClient m44325i(String str, String str2, C12251d c12251d) {
        return new ConfigFetchHttpClient(this.f36866b, this.f36868d.m43500p().m43628c(), str, str2, c12251d.m44249d(), c12251d.m44249d());
    }

    /* renamed from: j */
    public final C14439l m44326j(C14432e c14432e, C14432e c14432e2) {
        return new C14439l(this.f36867c, c14432e, c14432e2);
    }

    /* renamed from: l */
    public synchronized C14440m m44327l(C12096f c12096f, InterfaceC18858g interfaceC18858g, ConfigFetchHandler configFetchHandler, C14432e c14432e, Context context, String str, C12251d c12251d) {
        return new C14440m(c12096f, interfaceC18858g, configFetchHandler, c14432e, context, str, c12251d, this.f36867c);
    }

    /* renamed from: m */
    public final C14756e m44328m(C14432e c14432e, C14432e c14432e2) {
        return new C14756e(c14432e, C14752a.m51909a(c14432e, c14432e2), this.f36867c);
    }

    public C12264r(Context context, ScheduledExecutorService scheduledExecutorService, C12096f c12096f, InterfaceC18858g interfaceC18858g, FirebaseABTesting firebaseABTesting, InterfaceC17676b interfaceC17676b, boolean z11) {
        this.f36865a = new HashMap();
        this.f36873i = new HashMap();
        this.f36866b = context;
        this.f36867c = scheduledExecutorService;
        this.f36868d = c12096f;
        this.f36869e = interfaceC18858g;
        this.f36870f = firebaseABTesting;
        this.f36871g = interfaceC17676b;
        this.f36872h = c12096f.m43500p().m43628c();
        a.m44330c(context);
        if (z11) {
            AbstractC15274l.m53184c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.remoteconfig.p
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f36861a.m44323g();
                }
            });
        }
    }
}
