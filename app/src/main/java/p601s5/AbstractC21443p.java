package p601s5;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.p118ta.utdid2.device.UTDevice;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import p009a5.AbstractC0115a;
import p322j5.C17433b;

/* renamed from: s5.p */
/* loaded from: classes.dex */
public abstract class AbstractC21443p {

    /* renamed from: a */
    public static Context f63481a;

    /* renamed from: a */
    public static Context m68861a() {
        Context context = f63481a;
        if (context != null) {
            return context;
        }
        synchronized (AbstractC21443p.class) {
            Context context2 = f63481a;
            if (context2 != null) {
                return context2;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                f63481a = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
            } catch (Exception e11) {
                ALog.m14364j("awcn.Utils", "getAppContext", null, e11, new Object[0]);
            }
            return f63481a;
        }
    }

    /* renamed from: b */
    public static String m68862b(Context context) {
        return UTDevice.getUtdid(context);
    }

    /* renamed from: c */
    public static String m68863c(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* renamed from: d */
    public static float m68864d() {
        NetworkStatusHelper.NetworkStatus networkStatusM14283h = NetworkStatusHelper.m14283h();
        float f11 = (networkStatusM14283h == NetworkStatusHelper.NetworkStatus.G4 || networkStatusM14283h == NetworkStatusHelper.NetworkStatus.WIFI) ? 0.8f : 1.0f;
        return C17433b.m56968f().m56969g() == NetworkSpeed.Fast.getCode() ? f11 * 0.75f : f11;
    }

    /* renamed from: e */
    public static String m68865e(Context context, int i11) {
        String str = "";
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                AbstractC0115a.m388b().mo392c(new ExceptionStatistic(-108, AbstractC21430c.m68799a(-108, "BuildVersion=" + String.valueOf(Build.VERSION.SDK_INT)), "rt"));
            } else {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == i11) {
                            str = next.processName;
                            break;
                        }
                    }
                }
            }
            break;
        } catch (Exception e11) {
            AbstractC0115a.m388b().mo392c(new ExceptionStatistic(-108, e11.toString(), "rt"));
        }
        return TextUtils.isEmpty(str) ? m68866f(i11) : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd A[Catch: IOException -> 0x00d9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00d9, blocks: (B:48:0x00d5, B:52:0x00dd), top: B:56:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m68866f(int r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p601s5.AbstractC21443p.m68866f(int):java.lang.String");
    }

    /* renamed from: g */
    public static Object m68867g(String str, String str2, Class[] clsArr, Object... objArr) throws ClassNotFoundException, SecurityException {
        if (str != null && str2 != null) {
            Class<?> cls = Class.forName(str);
            Method declaredMethod = clsArr != null ? cls.getDeclaredMethod(str2, clsArr) : cls.getDeclaredMethod(str2, null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return objArr != null ? declaredMethod.invoke(cls, objArr) : declaredMethod.invoke(cls, null);
            }
        }
        return null;
    }
}
