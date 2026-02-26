package p502q;

import android.taobao.windvane.config.C0301a;
import android.text.TextUtils;
import com.taobao.statistic.TBS;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p235g0.AbstractC14671l;

/* renamed from: q.b */
/* loaded from: classes.dex */
public class C20315b {
    public static final int EVENTID_DEV_STORAGE = 15307;
    public static final int EVENTID_ERROR = 15306;
    public static final int EVENTID_MONITOR = 15301;
    public static final int EVENTID_PA_APPS = 15305;
    public static final int EVENTID_PA_SAPP = 15303;
    public static final int EVENTID_PA_UCSDK = 15309;
    public static boolean OFF = false;

    /* renamed from: a */
    public static Method f59781a = null;

    /* renamed from: b */
    public static Method f59782b = null;

    /* renamed from: c */
    public static Method f59783c = null;

    /* renamed from: d */
    public static boolean f59784d = false;

    public static void commitEvent(int i11, String str, String str2, String str3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f59781a == null || C0301a.f761b.f42372e == 0) {
            return;
        }
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("UserTrackUtil", "commitEvent: " + i11 + "||" + str + "||" + str2 + "||" + str3);
            }
            f59781a.invoke(null, Integer.valueOf(i11), str, str2, str3);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void init() {
        if (f59784d) {
            return;
        }
        try {
            int i11 = TBS.Ext.f38563a;
            Class cls = Integer.TYPE;
            f59781a = TBS.Ext.class.getDeclaredMethod("commitEvent", cls, Object.class, Object.class, Object.class);
            f59782b = TBS.Ext.class.getDeclaredMethod("commitEvent", String.class, cls, Object.class, Object.class, Object.class, String[].class);
            f59783c = TBS.Ext.class.getDeclaredMethod("commitEvent", cls, Object.class, Object.class, Object.class, String[].class);
            f59784d = true;
        } catch (ClassNotFoundException unused) {
            AbstractC14671l.m51719a("UserTrackUtil", "UT class not found");
        } catch (NoSuchMethodException unused2) {
            AbstractC14671l.m51719a("UserTrackUtil", "UT method not found");
        }
    }

    public static String toArgString(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(map.size() * 28);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                sb2.append(key);
                sb2.append("=");
                sb2.append(entry.getValue());
                sb2.append(",");
            }
        }
        return sb2.substring(0, sb2.length() - 1);
    }

    public static void commitEvent(String str, int i11, String str2, String str3, String str4, String str5) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f59782b == null || C0301a.f761b.f42372e == 0) {
            return;
        }
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("UserTrackUtil", "commitEvent: " + str + "||" + i11 + "||" + str2 + "||" + str3 + "||" + str4 + ((Object) TextUtils.concat(str5)));
            }
            f59782b.invoke(null, str, Integer.valueOf(i11), str2, str3, str4, new String[]{str5});
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public static void commitEvent(int i11, String str, String str2, String str3, String[] strArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f59783c == null || C0301a.f761b.f42372e == 0) {
            return;
        }
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("UserTrackUtil", "commitEvent: " + i11 + "||" + str + "||" + str2 + "||" + str3 + ((Object) TextUtils.concat(strArr)));
            }
            f59783c.invoke(null, Integer.valueOf(i11), str, str2, str3, strArr);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
