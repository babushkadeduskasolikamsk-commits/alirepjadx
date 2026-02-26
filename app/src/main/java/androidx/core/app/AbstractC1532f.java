package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* renamed from: androidx.core.app.f */
/* loaded from: classes.dex */
public abstract class AbstractC1532f {

    /* renamed from: androidx.core.app.f$a */
    public static class a {
        /* renamed from: a */
        public static Object m6759a(Context context, Class cls) {
            return context.getSystemService(cls);
        }

        /* renamed from: b */
        public static int m6760b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        /* renamed from: c */
        public static String m6761c(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* renamed from: androidx.core.app.f$b */
    /* loaded from: classes3.dex */
    public static class b {
        /* renamed from: a */
        public static int m6762a(AppOpsManager appOpsManager, String str, int i11, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i11, str2);
        }

        /* renamed from: b */
        public static String m6763b(Context context) {
            return context.getOpPackageName();
        }

        /* renamed from: c */
        public static AppOpsManager m6764c(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* renamed from: a */
    public static int m6756a(Context context, int i11, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return m6757b(context, str, str2);
        }
        AppOpsManager appOpsManagerM6764c = b.m6764c(context);
        int iM6762a = b.m6762a(appOpsManagerM6764c, str, Binder.getCallingUid(), str2);
        return iM6762a != 0 ? iM6762a : b.m6762a(appOpsManagerM6764c, str, i11, b.m6763b(context));
    }

    /* renamed from: b */
    public static int m6757b(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m6760b((AppOpsManager) a.m6759a(context, AppOpsManager.class), str, str2);
        }
        return 1;
    }

    /* renamed from: c */
    public static String m6758c(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.m6761c(str);
        }
        return null;
    }
}
