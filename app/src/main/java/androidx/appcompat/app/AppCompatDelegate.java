package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.C1379b;
import androidx.core.app.AbstractC1531e;
import androidx.core.os.C1591i;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* renamed from: a */
    public static ExecutorC0492c f1379a = new ExecutorC0492c(new ExecutorC0493d());

    /* renamed from: b */
    public static int f1380b = -100;

    /* renamed from: c */
    public static C1591i f1381c = null;

    /* renamed from: d */
    public static C1591i f1382d = null;

    /* renamed from: e */
    public static Boolean f1383e = null;

    /* renamed from: f */
    public static boolean f1384f = false;

    /* renamed from: g */
    public static final C1379b f1385g = new C1379b();

    /* renamed from: h */
    public static final Object f1386h = new Object();

    /* renamed from: i */
    public static final Object f1387i = new Object();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface NightMode {
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegate$a */
    /* loaded from: classes3.dex */
    public static class C0490a {
        /* renamed from: a */
        public static LocaleList m1390a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegate$b */
    /* loaded from: classes3.dex */
    public static class C0491b {
        /* renamed from: a */
        public static LocaleList m1391a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* renamed from: b */
        public static void m1392b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegate$c */
    public static class ExecutorC0492c implements Executor {

        /* renamed from: a */
        public final Object f1388a = new Object();

        /* renamed from: b */
        public final Queue f1389b = new ArrayDeque();

        /* renamed from: c */
        public final Executor f1390c;

        /* renamed from: d */
        public Runnable f1391d;

        public ExecutorC0492c(Executor executor) {
            this.f1390c = executor;
        }

        /* renamed from: a */
        public static /* synthetic */ void m1393a(ExecutorC0492c executorC0492c, Runnable runnable) {
            executorC0492c.getClass();
            try {
                runnable.run();
            } finally {
                executorC0492c.m1394b();
            }
        }

        /* renamed from: b */
        public void m1394b() {
            synchronized (this.f1388a) {
                try {
                    Runnable runnable = (Runnable) this.f1389b.poll();
                    this.f1391d = runnable;
                    if (runnable != null) {
                        this.f1390c.execute(runnable);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f1388a) {
                try {
                    this.f1389b.add(new Runnable() { // from class: androidx.appcompat.app.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppCompatDelegate.ExecutorC0492c.m1393a(this.f1503a, runnable);
                        }
                    });
                    if (this.f1391d == null) {
                        m1394b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegate$d */
    public static class ExecutorC0493d implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    /* renamed from: E */
    public static void m1350E(AppCompatDelegate appCompatDelegate) {
        synchronized (f1386h) {
            m1351F(appCompatDelegate);
        }
    }

    /* renamed from: F */
    public static void m1351F(AppCompatDelegate appCompatDelegate) {
        synchronized (f1386h) {
            try {
                Iterator it = f1385g.iterator();
                while (it.hasNext()) {
                    AppCompatDelegate appCompatDelegate2 = (AppCompatDelegate) ((WeakReference) it.next()).get();
                    if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: O */
    public static void m1352O(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m1358l().m7088f()) {
                    String strM6755b = AbstractC1531e.m6755b(context);
                    Object systemService = context.getSystemService(CommonUrlParts.LOCALE);
                    if (systemService != null) {
                        C0491b.m1392b(systemService, C0490a.m1390a(strM6755b));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    /* renamed from: P */
    public static void m1353P(final Context context) {
        if (m1362v(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f1384f) {
                    return;
                }
                f1379a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppCompatDelegate.m1354c(context);
                    }
                });
                return;
            }
            synchronized (f1387i) {
                try {
                    C1591i c1591i = f1381c;
                    if (c1591i == null) {
                        if (f1382d == null) {
                            f1382d = C1591i.m7084c(AbstractC1531e.m6755b(context));
                        }
                        if (f1382d.m7088f()) {
                        } else {
                            f1381c = f1382d;
                        }
                    } else if (!c1591i.equals(f1382d)) {
                        C1591i c1591i2 = f1381c;
                        f1382d = c1591i2;
                        AbstractC1531e.m6754a(context, c1591i2.m7090h());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m1354c(Context context) {
        m1352O(context);
        f1384f = true;
    }

    /* renamed from: d */
    public static void m1355d(AppCompatDelegate appCompatDelegate) {
        synchronized (f1386h) {
            m1351F(appCompatDelegate);
            f1385g.add(new WeakReference(appCompatDelegate));
        }
    }

    /* renamed from: h */
    public static AppCompatDelegate m1356h(Activity activity, InterfaceC0517d interfaceC0517d) {
        return new AppCompatDelegateImpl(activity, interfaceC0517d);
    }

    /* renamed from: i */
    public static AppCompatDelegate m1357i(Dialog dialog, InterfaceC0517d interfaceC0517d) {
        return new AppCompatDelegateImpl(dialog, interfaceC0517d);
    }

    /* renamed from: l */
    public static C1591i m1358l() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objM1360p = m1360p();
            if (objM1360p != null) {
                return C1591i.m7086i(C0491b.m1391a(objM1360p));
            }
        } else {
            C1591i c1591i = f1381c;
            if (c1591i != null) {
                return c1591i;
            }
        }
        return C1591i.m7085e();
    }

    /* renamed from: n */
    public static int m1359n() {
        return f1380b;
    }

    /* renamed from: p */
    public static Object m1360p() {
        Context contextMo1380m;
        Iterator it = f1385g.iterator();
        while (it.hasNext()) {
            AppCompatDelegate appCompatDelegate = (AppCompatDelegate) ((WeakReference) it.next()).get();
            if (appCompatDelegate != null && (contextMo1380m = appCompatDelegate.mo1380m()) != null) {
                return contextMo1380m.getSystemService(CommonUrlParts.LOCALE);
            }
        }
        return null;
    }

    /* renamed from: r */
    public static C1591i m1361r() {
        return f1381c;
    }

    /* renamed from: v */
    public static boolean m1362v(Context context) {
        if (f1383e == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.m1504a(context).metaData;
                if (bundle != null) {
                    f1383e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f1383e = Boolean.FALSE;
            }
        }
        return f1383e.booleanValue();
    }

    /* renamed from: A */
    public abstract void mo1363A();

    /* renamed from: B */
    public abstract void mo1364B(Bundle bundle);

    /* renamed from: C */
    public abstract void mo1365C();

    /* renamed from: D */
    public abstract void mo1366D();

    /* renamed from: G */
    public abstract boolean mo1367G(int i11);

    /* renamed from: H */
    public abstract void mo1368H(int i11);

    /* renamed from: I */
    public abstract void mo1369I(View view);

    /* renamed from: J */
    public abstract void mo1370J(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: K */
    public void mo1371K(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    /* renamed from: L */
    public abstract void mo1372L(Toolbar toolbar);

    /* renamed from: M */
    public abstract void mo1373M(int i11);

    /* renamed from: N */
    public abstract void mo1374N(CharSequence charSequence);

    /* renamed from: e */
    public abstract void mo1375e(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: f */
    public void m1376f(Context context) {
    }

    /* renamed from: g */
    public Context mo1377g(Context context) {
        m1376f(context);
        return context;
    }

    /* renamed from: j */
    public abstract View mo1378j(View view, String str, Context context, AttributeSet attributeSet);

    /* renamed from: k */
    public abstract View mo1379k(int i11);

    /* renamed from: m */
    public Context mo1380m() {
        return null;
    }

    /* renamed from: o */
    public abstract int mo1381o();

    /* renamed from: q */
    public abstract MenuInflater mo1382q();

    /* renamed from: s */
    public abstract ActionBar mo1383s();

    /* renamed from: t */
    public abstract void mo1384t();

    /* renamed from: u */
    public abstract void mo1385u();

    /* renamed from: w */
    public abstract void mo1386w(Configuration configuration);

    /* renamed from: x */
    public abstract void mo1387x(Bundle bundle);

    /* renamed from: y */
    public abstract void mo1388y();

    /* renamed from: z */
    public abstract void mo1389z(Bundle bundle);
}
