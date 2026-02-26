package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* renamed from: androidx.core.app.j */
/* loaded from: classes.dex */
public abstract class AbstractC1536j {

    /* renamed from: androidx.core.app.j$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static Intent m6775a(Activity activity) {
            return activity.getParentActivityIntent();
        }

        /* renamed from: b */
        public static boolean m6776b(Activity activity, Intent intent) {
            return activity.navigateUpTo(intent);
        }

        /* renamed from: c */
        public static boolean m6777c(Activity activity, Intent intent) {
            return activity.shouldUpRecreateTask(intent);
        }
    }

    /* renamed from: a */
    public static Intent m6769a(Activity activity) {
        Intent intentM6775a = a.m6775a(activity);
        if (intentM6775a != null) {
            return intentM6775a;
        }
        String strM6771c = m6771c(activity);
        if (strM6771c == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, strM6771c);
        try {
            return m6772d(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strM6771c + "' in manifest");
            return null;
        }
    }

    /* renamed from: b */
    public static Intent m6770b(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM6772d = m6772d(context, componentName);
        if (strM6772d == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM6772d);
        return m6772d(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* renamed from: c */
    public static String m6771c(Activity activity) {
        try {
            return m6772d(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: d */
    public static String m6772d(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        PackageManager packageManager = context.getPackageManager();
        int i11 = Build.VERSION.SDK_INT;
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i11 >= 29 ? 269222528 : i11 >= 24 ? 787072 : 640);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* renamed from: e */
    public static void m6773e(Activity activity, Intent intent) {
        a.m6776b(activity, intent);
    }

    /* renamed from: f */
    public static boolean m6774f(Activity activity, Intent intent) {
        return a.m6777c(activity, intent);
    }
}
