package j10;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: j10.a */
/* loaded from: classes5.dex */
public abstract class AbstractC17382a {

    /* renamed from: a */
    public static Boolean f50345a;

    /* renamed from: b */
    public static Context f50346b;

    /* renamed from: c */
    public static a f50347c;

    /* renamed from: j10.a$a */
    public static class a {

        /* renamed from: b */
        public static Method f50348b;

        /* renamed from: a */
        public final PackageManager f50349a;

        public a(PackageManager packageManager) {
            this.f50349a = packageManager;
        }

        /* renamed from: a */
        public Boolean m56578a() {
            if (!AbstractC17382a.m56576b()) {
                return null;
            }
            if (f50348b == null) {
                try {
                    f50348b = PackageManager.class.getDeclaredMethod("isInstantApp", null);
                } catch (NoSuchMethodException unused) {
                    return null;
                }
            }
            try {
                return (Boolean) f50348b.invoke(this.f50349a, null);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return null;
            }
        }
    }

    /* renamed from: b */
    public static boolean m56576b() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: c */
    public static boolean m56577c(Context context) throws ClassNotFoundException {
        if (context == null) {
            throw new IllegalArgumentException("Context must be non-null");
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("Application context is null!");
        }
        if (f50345a != null && applicationContext.equals(f50346b)) {
            return f50345a.booleanValue();
        }
        Boolean boolM56578a = null;
        f50345a = null;
        if (m56576b()) {
            if (f50347c == null || !applicationContext.equals(f50346b)) {
                f50347c = new a(applicationContext.getPackageManager());
            }
            boolM56578a = f50347c.m56578a();
        }
        f50346b = applicationContext;
        if (boolM56578a != null) {
            f50345a = boolM56578a;
        } else {
            try {
                applicationContext.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f50345a = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f50345a = Boolean.FALSE;
            }
        }
        return f50345a.booleanValue();
    }
}
