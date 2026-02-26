package anet.channel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.util.ALog;
import java.util.concurrent.CopyOnWriteArrayList;
import p485p5.AbstractC20057a;
import p485p5.AbstractC20059c;
import p601s5.AbstractC21443p;

/* renamed from: anet.channel.e */
/* loaded from: classes.dex */
public abstract class AbstractC3018e {

    /* renamed from: a */
    public static Context f10968a;

    /* renamed from: e */
    public static String f10972e;

    /* renamed from: f */
    public static String f10973f;

    /* renamed from: g */
    public static String f10974g;

    /* renamed from: k */
    public static volatile long f10978k;

    /* renamed from: l */
    public static String f10979l;

    /* renamed from: b */
    public static ENV f10969b = ENV.ONLINE;

    /* renamed from: c */
    public static String f10970c = "";

    /* renamed from: d */
    public static String f10971d = "";

    /* renamed from: h */
    public static volatile boolean f10975h = true;

    /* renamed from: i */
    public static SharedPreferences f10976i = null;

    /* renamed from: j */
    public static volatile CopyOnWriteArrayList f10977j = null;

    /* renamed from: a */
    public static void m14177a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.length() > 32 || str2.length() > 32) {
            return;
        }
        synchronized (AbstractC3018e.class) {
            try {
                if (f10977j == null) {
                    f10977j = new CopyOnWriteArrayList();
                }
                f10977j.add(str);
                f10977j.add(str2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static CopyOnWriteArrayList m14178b() {
        return f10977j;
    }

    /* renamed from: c */
    public static Context m14179c() {
        return f10968a;
    }

    /* renamed from: d */
    public static String m14180d() {
        return f10971d;
    }

    /* renamed from: e */
    public static ENV m14181e() {
        return f10969b;
    }

    /* renamed from: f */
    public static String m14182f() {
        return f10972e;
    }

    /* renamed from: g */
    public static String m14183g() {
        return f10973f;
    }

    /* renamed from: h */
    public static String m14184h() {
        Context context;
        if (f10974g == null && (context = f10968a) != null) {
            f10974g = AbstractC21443p.m68862b(context);
        }
        return f10974g;
    }

    /* renamed from: i */
    public static boolean m14185i() {
        if (f10968a == null) {
            return true;
        }
        return f10975h;
    }

    /* renamed from: j */
    public static boolean m14186j() {
        if (TextUtils.isEmpty(f10970c) || TextUtils.isEmpty(f10971d)) {
            return true;
        }
        return f10970c.equalsIgnoreCase(f10971d);
    }

    /* renamed from: k */
    public static void m14187k(boolean z11) {
        f10975h = z11;
    }

    /* renamed from: l */
    public static void m14188l(Context context) {
        f10968a = context;
        if (context != null) {
            if (TextUtils.isEmpty(f10971d)) {
                f10971d = AbstractC21443p.m68865e(context, Process.myPid());
            }
            if (TextUtils.isEmpty(f10970c)) {
                f10970c = AbstractC21443p.m68863c(context);
            }
            if (f10976i == null) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                f10976i = defaultSharedPreferences;
                f10973f = defaultSharedPreferences.getString("UserId", null);
            }
            ALog.m14359e("awcn.GlobalAppRuntimeInfo", "", null, "CurrentProcess", f10971d, "TargetProcess", f10970c);
        }
    }

    /* renamed from: m */
    public static void m14189m(String str) {
        f10971d = str;
    }

    /* renamed from: n */
    public static void m14190n(ENV env) {
        f10969b = env;
    }

    /* renamed from: o */
    public static void m14191o(long j11) {
        f10978k = j11;
    }

    /* renamed from: p */
    public static void m14192p(String str) {
        f10970c = str;
    }

    /* renamed from: q */
    public static void m14193q(String str) {
        f10972e = str;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iIndexOf = str.indexOf("@");
            String strSubstring = null;
            String strSubstring2 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
            String strSubstring3 = str.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring3.lastIndexOf("_");
            if (iLastIndexOf != -1) {
                String strSubstring4 = strSubstring3.substring(0, iLastIndexOf);
                strSubstring = strSubstring3.substring(iLastIndexOf + 1);
                strSubstring3 = strSubstring4;
            }
            f10979l = strSubstring;
            AbstractC20057a.m64357d(strSubstring3, strSubstring, strSubstring2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: r */
    public static void m14194r(String str) {
        String str2 = f10973f;
        if (str2 == null || !str2.equals(str)) {
            f10973f = str;
            AbstractC3052h.m14339a().mo14324e(AbstractC20059c.m64364a());
            SharedPreferences sharedPreferences = f10976i;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("UserId", str).apply();
            }
        }
    }

    /* renamed from: s */
    public static void m14195s(String str) {
        String str2 = f10974g;
        if (str2 == null || !str2.equals(str)) {
            f10974g = str;
        }
    }
}
