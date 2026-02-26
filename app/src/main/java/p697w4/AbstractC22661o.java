package p697w4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.work.AbstractC2995m;
import androidx.work.C2922a;
import androidx.work.WorkManager;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w4.o */
/* loaded from: classes.dex */
public abstract class AbstractC22661o {

    /* renamed from: a */
    public static final String f67355a;

    static {
        String strM14049i = AbstractC2995m.m14049i("ProcessUtils");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"ProcessUtils\")");
        f67355a = strM14049i;
    }

    /* renamed from: a */
    public static final String m72202a(Context context) {
        Object next;
        if (Build.VERSION.SDK_INT >= 28) {
            return C22647a.f67338a.m72162a();
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, WorkManager.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Intrinsics.checkNotNull(objInvoke);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable th2) {
            AbstractC2995m.m14047e().mo14051b(f67355a, "Unable to check ActivityThread for processName", th2);
        }
        int iMyPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        Iterator<T> it = runningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ActivityManager.RunningAppProcessInfo) next).pid == iMyPid) {
                break;
            }
        }
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
        if (runningAppProcessInfo != null) {
            return runningAppProcessInfo.processName;
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m72203b(Context context, C2922a configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        String strM72202a = m72202a(context);
        String strM13739c = configuration.m13739c();
        return (strM13739c == null || strM13739c.length() == 0) ? Intrinsics.areEqual(strM72202a, context.getApplicationInfo().processName) : Intrinsics.areEqual(strM72202a, configuration.m13739c());
    }
}
