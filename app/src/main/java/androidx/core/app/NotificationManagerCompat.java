package androidx.core.app;

import android.app.AppOpsManager;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class NotificationManagerCompat {

    /* renamed from: c */
    public static final Object f6052c = new Object();

    /* renamed from: d */
    public static Set f6053d = new HashSet();

    /* renamed from: e */
    public static final Object f6054e = new Object();

    /* renamed from: a */
    public final Context f6055a;

    /* renamed from: b */
    public final NotificationManager f6056b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface InterruptionFilter {
    }

    /* renamed from: androidx.core.app.NotificationManagerCompat$a */
    public static class C1522a {
        /* renamed from: a */
        public static boolean m6710a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* renamed from: androidx.core.app.NotificationManagerCompat$b */
    public static class C1523b {
        /* renamed from: a */
        public static String m6711a(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        /* renamed from: b */
        public static NotificationChannel m6712b(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        /* renamed from: c */
        public static List m6713c(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        /* renamed from: d */
        public static List m6714d(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* renamed from: androidx.core.app.NotificationManagerCompat$c */
    /* loaded from: classes3.dex */
    public static class C1524c {
        /* renamed from: a */
        public static NotificationChannelGroup m6715a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    public NotificationManagerCompat(Context context) {
        this.f6055a = context;
        this.f6056b = (NotificationManager) context.getSystemService("notification");
    }

    /* renamed from: b */
    public static NotificationManagerCompat m6702b(Context context) {
        return new NotificationManagerCompat(context);
    }

    /* renamed from: a */
    public boolean m6703a() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (Build.VERSION.SDK_INT >= 24) {
            return C1522a.m6710a(this.f6056b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f6055a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f6055a.getApplicationInfo();
        String packageName = this.f6055a.getApplicationContext().getPackageName();
        int i11 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i11), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* renamed from: c */
    public NotificationChannel m6704c(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C1523b.m6712b(this.f6056b, str);
        }
        return null;
    }

    /* renamed from: d */
    public C1538l m6705d(String str) {
        NotificationChannel notificationChannelM6704c;
        if (Build.VERSION.SDK_INT < 26 || (notificationChannelM6704c = m6704c(str)) == null) {
            return null;
        }
        return new C1538l(notificationChannelM6704c);
    }

    /* renamed from: e */
    public NotificationChannelGroup m6706e(String str) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            return C1524c.m6715a(this.f6056b, str);
        }
        if (i11 >= 26) {
            Iterator it = m6708g().iterator();
            while (it.hasNext()) {
                NotificationChannelGroup notificationChannelGroupM6863a = C1543q.m6863a(it.next());
                if (C1523b.m6711a(notificationChannelGroupM6863a).equals(str)) {
                    return notificationChannelGroupM6863a;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public C1540n m6707f(String str) {
        NotificationChannelGroup notificationChannelGroupM6706e;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            NotificationChannelGroup notificationChannelGroupM6706e2 = m6706e(str);
            if (notificationChannelGroupM6706e2 != null) {
                return new C1540n(notificationChannelGroupM6706e2);
            }
            return null;
        }
        if (i11 < 26 || (notificationChannelGroupM6706e = m6706e(str)) == null) {
            return null;
        }
        return new C1540n(notificationChannelGroupM6706e, m6709h());
    }

    /* renamed from: g */
    public List m6708g() {
        return Build.VERSION.SDK_INT >= 26 ? C1523b.m6713c(this.f6056b) : Collections.EMPTY_LIST;
    }

    /* renamed from: h */
    public List m6709h() {
        return Build.VERSION.SDK_INT >= 26 ? C1523b.m6714d(this.f6056b) : Collections.EMPTY_LIST;
    }
}
