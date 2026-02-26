package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.measurement.internal.AbstractC10708va;
import com.google.android.gms.measurement.internal.AbstractC10720w6;
import com.google.android.gms.measurement.internal.InterfaceC10626q8;
import d00.AbstractC13910m;
import e10.C14118a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n00.C19275i;
import n00.InterfaceC19272f;

/* renamed from: com.google.android.gms.internal.measurement.r3 */
/* loaded from: classes5.dex */
public final class C9502r3 {

    /* renamed from: j */
    public static volatile C9502r3 f29296j;

    /* renamed from: a */
    public final String f29297a = "FA";

    /* renamed from: b */
    public final InterfaceC19272f f29298b = C19275i.m61918b();

    /* renamed from: c */
    public final ExecutorService f29299c;

    /* renamed from: d */
    public final C14118a f29300d;

    /* renamed from: e */
    public final List f29301e;

    /* renamed from: f */
    public int f29302f;

    /* renamed from: g */
    public boolean f29303g;

    /* renamed from: h */
    public final String f29304h;

    /* renamed from: i */
    public volatile InterfaceC9551u1 f29305i;

    public C9502r3(Context context, Bundle bundle) throws ClassNotFoundException {
        AbstractC9466p1.m35392a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9214a3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f29299c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f29300d = new C14118a(this);
        this.f29301e = new ArrayList();
        try {
            if (AbstractC10708va.m37635a(context, "google_app_id", AbstractC10720w6.m37657a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C9502r3.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f29304h = null;
                    this.f29303g = true;
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f29304h = "fa";
        m35491g(new C9433n2(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new C9485q3(this));
    }

    /* renamed from: p */
    public static C9502r3 m35478p(Context context, Bundle bundle) {
        AbstractC13910m.m49335l(context);
        if (f29296j == null) {
            synchronized (C9502r3.class) {
                try {
                    if (f29296j == null) {
                        f29296j = new C9502r3(context, bundle);
                    }
                } finally {
                }
            }
        }
        return f29296j;
    }

    /* renamed from: A */
    public final void m35479A(String str) {
        m35491g(new C9450o2(this, str));
    }

    /* renamed from: B */
    public final void m35480B(String str) {
        m35491g(new C9467p2(this, str));
    }

    /* renamed from: C */
    public final void m35481C(Runnable runnable) {
        m35491g(new C9501r2(this, runnable));
    }

    /* renamed from: D */
    public final String m35482D() {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9518s2(this, binderC9500r1));
        return binderC9500r1.m35474B2(500L);
    }

    /* renamed from: E */
    public final String m35483E() {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9535t2(this, binderC9500r1));
        return binderC9500r1.m35474B2(50L);
    }

    /* renamed from: F */
    public final long m35484F() {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9552u2(this, binderC9500r1));
        Long lM35475C2 = binderC9500r1.m35475C2(500L);
        if (lM35475C2 != null) {
            return lM35475C2.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f29298b.currentTimeMillis()).nextLong();
        int i11 = this.f29302f + 1;
        this.f29302f = i11;
        return jNextLong + i11;
    }

    /* renamed from: a */
    public final String m35485a() {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9568v2(this, binderC9500r1));
        return binderC9500r1.m35474B2(500L);
    }

    /* renamed from: b */
    public final String m35486b() {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9600x2(this, binderC9500r1));
        return binderC9500r1.m35474B2(500L);
    }

    /* renamed from: c */
    public final Map m35487c(String str, String str2, boolean z11) {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9616y2(this, str, str2, z11, binderC9500r1));
        Bundle bundleM35476D2 = binderC9500r1.m35476D2(5000L);
        if (bundleM35476D2 == null || bundleM35476D2.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM35476D2.size());
        for (String str3 : bundleM35476D2.keySet()) {
            Object obj = bundleM35476D2.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    /* renamed from: d */
    public final void m35488d(int i11, String str, Object obj, Object obj2, Object obj3) {
        m35491g(new C9632z2(this, false, 5, str, obj, null, null));
    }

    /* renamed from: e */
    public final int m35489e(String str) {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9231b3(this, str, binderC9500r1));
        Integer num = (Integer) BinderC9500r1.m35473E2(binderC9500r1.m35476D2(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    /* renamed from: f */
    public final String m35490f() {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9248c3(this, binderC9500r1));
        return binderC9500r1.m35474B2(120000L);
    }

    /* renamed from: i */
    public final /* synthetic */ String m35493i() {
        return this.f29297a;
    }

    /* renamed from: j */
    public final /* synthetic */ boolean m35494j() {
        return this.f29303g;
    }

    /* renamed from: k */
    public final /* synthetic */ InterfaceC9551u1 m35495k() {
        return this.f29305i;
    }

    /* renamed from: l */
    public final /* synthetic */ void m35496l(InterfaceC9551u1 interfaceC9551u1) {
        this.f29305i = interfaceC9551u1;
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void m35491g(AbstractRunnableC9316g3 abstractRunnableC9316g3) {
        this.f29299c.execute(abstractRunnableC9316g3);
    }

    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m35492h(Exception exc, boolean z11, boolean z12) {
        this.f29303g |= z11;
        if (!z11 && z12) {
            m35488d(5, "Error with data collection. Data lost.", exc, null, null);
        }
    }

    /* renamed from: o */
    public final void m35499o(String str, String str2, Bundle bundle, boolean z11, boolean z12, Long l11) {
        m35491g(new C9299f3(this, l11, str, str2, bundle, z11, z12));
    }

    /* renamed from: q */
    public final C14118a m35500q() {
        return this.f29300d;
    }

    /* renamed from: r */
    public final InterfaceC9551u1 m35501r(Context context, boolean z11) {
        try {
            return AbstractBinderC9534t1.asInterface(DynamiteModule.m34209d(context, z11 ? DynamiteModule.f28383e : DynamiteModule.f28381c, ModuleDescriptor.MODULE_ID).m34217c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e11) {
            m35492h(e11, true, false);
            return null;
        }
    }

    /* renamed from: s */
    public final void m35502s(Intent intent) {
        m35491g(new C9265d3(this, intent));
    }

    /* renamed from: t */
    public final void m35503t(InterfaceC10626q8 interfaceC10626q8) {
        AbstractC13910m.m49335l(interfaceC10626q8);
        List list = this.f29301e;
        synchronized (list) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                try {
                    if (interfaceC10626q8.equals(((Pair) list.get(i11)).first)) {
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            BinderC9333h3 binderC9333h3 = new BinderC9333h3(interfaceC10626q8);
            list.add(new Pair(interfaceC10626q8, binderC9333h3));
            if (this.f29305i != null) {
                try {
                    this.f29305i.registerOnMeasurementEventListener(binderC9333h3);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            m35491g(new C9282e3(this, binderC9333h3));
        }
    }

    /* renamed from: u */
    public final void m35504u(String str, String str2, Bundle bundle) {
        m35499o(str, str2, bundle, true, true, null);
    }

    /* renamed from: v */
    public final void m35505v(String str, String str2, Object obj, boolean z11) {
        m35491g(new C9349i2(this, str, str2, obj, z11));
    }

    /* renamed from: w */
    public final void m35506w(Bundle bundle) {
        m35491g(new C9365j2(this, bundle));
    }

    /* renamed from: x */
    public final void m35507x(String str, String str2, Bundle bundle) {
        m35491g(new C9382k2(this, str, str2, bundle));
    }

    /* renamed from: y */
    public final List m35508y(String str, String str2) {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        m35491g(new C9399l2(this, str, str2, binderC9500r1));
        List list = (List) BinderC9500r1.m35473E2(binderC9500r1.m35476D2(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* renamed from: z */
    public final void m35509z(zzdf zzdfVar, String str, String str2) {
        m35491g(new C9416m2(this, zzdfVar, str, str2));
    }
}
