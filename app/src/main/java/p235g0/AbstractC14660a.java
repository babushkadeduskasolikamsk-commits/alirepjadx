package p235g0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import p315j$.util.DesugarTimeZone;

/* renamed from: g0.a */
/* loaded from: classes.dex */
public abstract class AbstractC14660a {

    /* renamed from: a */
    public static String f43531a = "";

    /* renamed from: b */
    public static Boolean f43532b;

    /* renamed from: a */
    public static File m51664a(Context context) {
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir != null) {
                if (!externalCacheDir.exists()) {
                    externalCacheDir.mkdirs();
                }
                return externalCacheDir;
            }
        } catch (Exception unused) {
        }
        File file = new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache/"));
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return file;
    }

    /* renamed from: b */
    public static String m51665b(Context context) {
        String str;
        try {
            str = f43531a;
        } catch (Exception e11) {
            AbstractC14671l.m51722d("getProcessName error", e11.toString());
        }
        if (str != null && str.length() > 0) {
            return f43531a;
        }
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                f43531a = runningAppProcessInfo.processName;
            }
        }
        return f43531a;
    }

    /* renamed from: c */
    public static boolean m51666c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    return packageManager.getPackageInfo(str, 0) != null;
                }
            } catch (PackageManager.NameNotFoundException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m51667d(String str) {
        return !TextUtils.isEmpty(str) && str.toLowerCase().startsWith("image");
    }

    /* renamed from: e */
    public static boolean m51668e(Context context) {
        if (f43532b == null) {
            f43532b = Boolean.valueOf(context != null && TextUtils.equals(m51665b(context), context.getPackageName()));
        }
        return f43532b.booleanValue();
    }

    /* renamed from: f */
    public static boolean m51669f(String str) {
        if (str != null && -1 != str.lastIndexOf(".")) {
            String strSubstring = str.substring(str.lastIndexOf(".") + 1, str.length());
            String[] strArr = {"png", "jpeg", "jpg", "webp"};
            for (int i11 = 0; i11 < 4; i11++) {
                if (strArr[i11].equals(strSubstring)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public static long m51670g(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str.trim()).getTime();
        } catch (ParseException e11) {
            e11.printStackTrace();
            return 0L;
        }
    }
}
