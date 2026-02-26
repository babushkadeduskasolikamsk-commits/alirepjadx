package p00;

import android.content.Context;
import n00.AbstractC19281o;

/* renamed from: p00.b */
/* loaded from: classes.dex */
public abstract class AbstractC19999b {

    /* renamed from: a */
    public static Context f58718a;

    /* renamed from: b */
    public static Boolean f58719b;

    /* renamed from: a */
    public static synchronized boolean m64260a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f58718a;
        if (context2 != null && (bool = f58719b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f58719b = null;
        if (AbstractC19281o.m61936e()) {
            f58719b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f58719b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f58719b = Boolean.FALSE;
            }
        }
        f58718a = applicationContext;
        return f58719b.booleanValue();
    }
}
