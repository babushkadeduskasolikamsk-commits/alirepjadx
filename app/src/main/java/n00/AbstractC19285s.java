package n00;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.core.content.ContextCompat;
import d00.AbstractC13910m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p00.C20001d;

/* renamed from: n00.s */
/* loaded from: classes.dex */
public abstract class AbstractC19285s {

    /* renamed from: a */
    public static final int f56496a;

    /* renamed from: b */
    public static final Method f56497b;

    /* renamed from: c */
    public static final Method f56498c;

    /* renamed from: d */
    public static final Method f56499d;

    /* renamed from: e */
    public static final Method f56500e;

    /* renamed from: f */
    public static final Method f56501f;

    /* renamed from: g */
    public static final Method f56502g;

    /* renamed from: h */
    public static final Method f56503h;

    /* renamed from: i */
    public static final Method f56504i;

    /* renamed from: j */
    public static Boolean f56505j;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class<?> cls = Integer.TYPE;
        f56496a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f56497b = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f56498c = method2;
        try {
            method3 = WorkSource.class.getMethod("size", null);
        } catch (Exception unused3) {
            method3 = null;
        }
        f56499d = method3;
        try {
            method4 = WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
            method4 = null;
        }
        f56500e = method4;
        try {
            method5 = WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
            method5 = null;
        }
        f56501f = method5;
        if (AbstractC19281o.m61937f()) {
            try {
                method6 = WorkSource.class.getMethod("createWorkChain", null);
            } catch (Exception unused6) {
            }
        } else {
            method6 = null;
        }
        f56502g = method6;
        if (AbstractC19281o.m61937f()) {
            try {
                method7 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception unused7) {
            }
        } else {
            method7 = null;
        }
        f56503h = method7;
        if (AbstractC19281o.m61937f()) {
            try {
                method8 = WorkSource.class.getMethod("isEmpty", null);
                try {
                    method8.setAccessible(true);
                } catch (Exception unused8) {
                }
            } catch (Exception unused9) {
            }
        } else {
            method8 = null;
        }
        f56504i = method8;
        f56505j = null;
    }

    /* renamed from: a */
    public static void m61947a(WorkSource workSource, int i11, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = f56498c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i11), str);
                return;
            } catch (Exception e11) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
                return;
            }
        }
        Method method2 = f56497b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i11));
            } catch (Exception e12) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e12);
            }
        }
    }

    /* renamed from: b */
    public static WorkSource m61948b(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoM64263c = C20001d.m64268a(context).m64263c(str, 0);
                if (applicationInfoM64263c == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i11 = applicationInfoM64263c.uid;
                WorkSource workSource = new WorkSource();
                m61947a(workSource, i11, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    /* renamed from: c */
    public static synchronized boolean m61949c(Context context) {
        Boolean bool = f56505j;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        boolean z11 = ContextCompat.m6897a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
        f56505j = Boolean.valueOf(z11);
        return z11;
    }

    /* renamed from: d */
    public static boolean m61950d(WorkSource workSource) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = f56504i;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(workSource, null);
                AbstractC13910m.m49335l(objInvoke);
                return ((Boolean) objInvoke).booleanValue();
            } catch (Exception e11) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e11);
            }
        }
        return m61951e(workSource) == 0;
    }

    /* renamed from: e */
    public static int m61951e(WorkSource workSource) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = f56499d;
        if (method == null) {
            return 0;
        }
        try {
            Object objInvoke = method.invoke(workSource, null);
            AbstractC13910m.m49335l(objInvoke);
            return ((Integer) objInvoke).intValue();
        } catch (Exception e11) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e11);
            return 0;
        }
    }
}
