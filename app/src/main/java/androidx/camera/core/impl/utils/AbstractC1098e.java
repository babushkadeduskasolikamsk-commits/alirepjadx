package androidx.camera.core.impl.utils;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.utils.e */
/* loaded from: classes3.dex */
public abstract class AbstractC1098e {

    /* renamed from: androidx.camera.core.impl.utils.e$a */
    public static class a {
        /* renamed from: a */
        public static Context m4325a(Context context, String str) {
            return context.createAttributionContext(str);
        }

        /* renamed from: b */
        public static String m4326b(Context context) {
            return context.getAttributionTag();
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.e$b */
    public static class b {
        /* renamed from: a */
        public static Context m4327a(Context context, int i11) {
            return context.createDeviceContext(i11);
        }

        /* renamed from: b */
        public static int m4328b(Context context) {
            return context.getDeviceId();
        }
    }

    /* renamed from: a */
    public static Context m4323a(Context context) {
        int iM4328b;
        Context applicationContext = context.getApplicationContext();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34 && (iM4328b = b.m4328b(context)) != b.m4328b(applicationContext)) {
            applicationContext = b.m4327a(applicationContext, iM4328b);
        }
        if (i11 >= 30) {
            String strM4326b = a.m4326b(context);
            if (!Objects.equals(strM4326b, a.m4326b(applicationContext))) {
                return a.m4325a(applicationContext, strM4326b);
            }
        }
        return applicationContext;
    }

    /* renamed from: b */
    public static Application m4324b(Context context) {
        for (Context contextM4323a = m4323a(context); contextM4323a instanceof ContextWrapper; contextM4323a = ((ContextWrapper) contextM4323a).getBaseContext()) {
            if (contextM4323a instanceof Application) {
                return (Application) contextM4323a;
            }
        }
        return null;
    }
}
