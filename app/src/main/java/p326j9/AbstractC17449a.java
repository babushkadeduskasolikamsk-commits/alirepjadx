package p326j9;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.impl.C15856P2;
import io.appmetrica.analytics.impl.C16127aa;
import java.util.HashMap;
import java.util.Map;
import p773y8.C23156d;

/* renamed from: j9.a */
/* loaded from: classes.dex */
public abstract class AbstractC17449a {

    /* renamed from: a */
    public static Map f50466a;

    /* renamed from: a */
    public static String m56989a() {
        return C23156d.m73331o().m73367h();
    }

    /* renamed from: b */
    public static String m56990b() {
        return C23156d.m73331o().m73369i();
    }

    /* renamed from: c */
    public static String m56991c(Context context) {
        Map mapM56993e = m56993e(context);
        if (mapM56993e != null) {
            return (String) mapM56993e.get("preLoad_Channel2");
        }
        return null;
    }

    /* renamed from: d */
    public static String m56992d(Context context) {
        if (context == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static Map m56993e(Context context) {
        Map map = f50466a;
        if (map != null) {
            return map;
        }
        if (context == null) {
            return null;
        }
        f50466a = new HashMap();
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("manufacture_config", 0);
            boolean z11 = sharedPreferences.getBoolean("preLoad", false);
            String string = sharedPreferences.getString("preLoad_VersionName", "");
            String string2 = sharedPreferences.getString("preLoad_Channel1", "");
            String string3 = sharedPreferences.getString("preLoad_Channel2", "");
            if (z11) {
                f50466a.put("preLoad", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                f50466a.put("preLoad_VersionName", string);
                f50466a.put("preLoad_Channel1", string2);
                f50466a.put("preLoad_Channel2", string3);
            }
        } catch (Exception unused) {
        }
        return f50466a;
    }

    /* renamed from: f */
    public static String m56994f(Context context, String str) {
        int identifier;
        if (context == null) {
            return null;
        }
        try {
            Resources resources = context.getResources();
            if (resources != null && (identifier = resources.getIdentifier(str, "string", context.getPackageName())) != 0) {
                return context.getString(identifier);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: g */
    public static boolean m56995g(Context context) {
        if (context == null) {
            AbstractC17461k.m57056m(null, C16127aa.f47294g, Boolean.FALSE);
            return false;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(packageName)) {
                    int i11 = runningAppProcessInfo.importance;
                    if (i11 != 400 && i11 != 125) {
                        if (!powerManager.isScreenOn()) {
                            return false;
                        }
                        AbstractC17461k.m57056m(null, C16127aa.f47294g, Boolean.TRUE);
                        return true;
                    }
                    AbstractC17461k.m57056m(null, C16127aa.f47294g, Boolean.FALSE);
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        AbstractC17461k.m57056m(null, C15856P2.f46649g, Boolean.FALSE);
        return false;
    }

    /* renamed from: h */
    public static boolean m56996h(Context context) {
        if (context == null) {
            return true;
        }
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
            String strM56992d = m56992d(context);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM56992d)) {
                return strM56992d.equalsIgnoreCase(str);
            }
        } catch (Throwable unused) {
        }
        return true;
    }
}
