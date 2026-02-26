package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: androidx.core.app.d */
/* loaded from: classes3.dex */
public abstract class AbstractC1530d {

    /* renamed from: a */
    public static final Class f6070a;

    /* renamed from: b */
    public static final Field f6071b;

    /* renamed from: c */
    public static final Field f6072c;

    /* renamed from: d */
    public static final Method f6073d;

    /* renamed from: e */
    public static final Method f6074e;

    /* renamed from: f */
    public static final Method f6075f;

    /* renamed from: g */
    public static final Handler f6076g = new Handler(Looper.getMainLooper());

    /* renamed from: androidx.core.app.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ d f6077a;

        /* renamed from: b */
        public final /* synthetic */ Object f6078b;

        public a(d dVar, Object obj) {
            this.f6077a = dVar;
            this.f6078b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6077a.f6083a = this.f6078b;
        }
    }

    /* renamed from: androidx.core.app.d$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Application f6079a;

        /* renamed from: b */
        public final /* synthetic */ d f6080b;

        public b(Application application, d dVar) {
            this.f6079a = application;
            this.f6080b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6079a.unregisterActivityLifecycleCallbacks(this.f6080b);
        }
    }

    /* renamed from: androidx.core.app.d$c */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Object f6081a;

        /* renamed from: b */
        public final /* synthetic */ Object f6082b;

        public c(Object obj, Object obj2) {
            this.f6081a = obj;
            this.f6082b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = AbstractC1530d.f6073d;
                if (method != null) {
                    method.invoke(this.f6081a, this.f6082b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    AbstractC1530d.f6074e.invoke(this.f6081a, this.f6082b, Boolean.FALSE);
                }
            } catch (RuntimeException e11) {
                if (e11.getClass() == RuntimeException.class && e11.getMessage() != null && e11.getMessage().startsWith("Unable to stop")) {
                    throw e11;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    /* renamed from: androidx.core.app.d$d */
    public static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        public Object f6083a;

        /* renamed from: b */
        public Activity f6084b;

        /* renamed from: c */
        public final int f6085c;

        /* renamed from: d */
        public boolean f6086d = false;

        /* renamed from: e */
        public boolean f6087e = false;

        /* renamed from: f */
        public boolean f6088f = false;

        public d(Activity activity) {
            this.f6084b = activity;
            this.f6085c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f6084b == activity) {
                this.f6084b = null;
                this.f6087e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f6087e || this.f6088f || this.f6086d || !AbstractC1530d.m6752h(this.f6083a, this.f6085c, activity)) {
                return;
            }
            this.f6088f = true;
            this.f6083a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f6084b == activity) {
                this.f6086d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class clsM6745a = m6745a();
        f6070a = clsM6745a;
        f6071b = m6746b();
        f6072c = m6750f();
        f6073d = m6748d(clsM6745a);
        f6074e = m6747c(clsM6745a);
        f6075f = m6749e(clsM6745a);
    }

    /* renamed from: a */
    public static Class m6745a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Field m6746b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Method m6747c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static Method m6748d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static Method m6749e(Class cls) {
        if (m6751g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: f */
    public static Field m6750f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static boolean m6751g() {
        int i11 = Build.VERSION.SDK_INT;
        return i11 == 26 || i11 == 27;
    }

    /* renamed from: h */
    public static boolean m6752h(Object obj, int i11, Activity activity) {
        try {
            Object obj2 = f6072c.get(activity);
            if (obj2 == obj && activity.hashCode() == i11) {
                f6076g.postAtFrontOfQueue(new c(f6071b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }

    /* renamed from: i */
    public static boolean m6753i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (m6751g() && f6075f == null) {
            return false;
        }
        if (f6074e == null && f6073d == null) {
            return false;
        }
        try {
            Object obj2 = f6072c.get(activity);
            if (obj2 == null || (obj = f6071b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f6076g;
            handler.post(new a(dVar, obj2));
            try {
                if (m6751g()) {
                    Method method = f6075f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable th2) {
                f6076g.post(new b(application, dVar));
                throw th2;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
