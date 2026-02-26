package p551rc;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Process;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* renamed from: rc.h */
/* loaded from: classes4.dex */
public abstract class AbstractC20732h {
    /* renamed from: a */
    public static String m66387a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return m66389c();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null || runningAppProcesses.isEmpty()) {
            return m66389c();
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    /* renamed from: b */
    public static String m66388b(Context context) {
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.MAIN");
        String packageName = context.getPackageName();
        AbstractC20728d.m66348f("ProcessUtils", "current context packageName:" + packageName);
        intent.setPackage(packageName);
        try {
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 64);
            String str = (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? "" : activityInfo.processName;
            if (!TextUtils.isEmpty(str) && !str.contains("system") && !str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                return str;
            }
            return context.getPackageName();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m66389c() throws IOException {
        BufferedReader bufferedReader;
        Throwable th2;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline")));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i11 = bufferedReader.read();
                    if (i11 <= 0) {
                        String string = sb2.toString();
                        AbstractC20726b.m66335a(bufferedReader);
                        return string;
                    }
                    sb2.append((char) i11);
                }
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    AbstractC20728d.m66348f("ProcessUtils", th2.getMessage());
                    AbstractC20726b.m66335a(bufferedReader);
                    return "";
                } catch (Throwable th4) {
                    AbstractC20726b.m66335a(bufferedReader);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            bufferedReader = null;
            th2 = th5;
        }
    }

    /* renamed from: d */
    public static boolean m66390d(Context context) {
        String strM66387a = m66387a(context);
        if (TextUtils.isEmpty(strM66387a)) {
            return true;
        }
        String strM66388b = m66388b(context);
        String packageName = context.getPackageName();
        AbstractC20728d.m66348f("ProcessUtils", "Current process name:" + strM66387a + ", main process name:" + strM66388b);
        return strM66387a.equals(strM66388b) || strM66387a.equals(packageName);
    }
}
