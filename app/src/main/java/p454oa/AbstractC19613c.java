package p454oa;

import android.os.Process;
import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: oa.c */
/* loaded from: classes4.dex */
public abstract class AbstractC19613c {

    /* renamed from: a */
    public static String f57539a = "FelinLogger:";

    /* renamed from: b */
    public static boolean f57540b = false;

    /* renamed from: c */
    public static boolean f57541c = false;

    /* renamed from: a */
    public static void m62630a(String str, Object... objArr) {
        if (f57541c) {
            Process.myPid();
            if (objArr != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        String string = obj.toString();
                        if (!string.endsWith(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
                            string.endsWith(": ");
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public static void m62631b(String str, Exception exc) {
        if (m62632c() || m62633d()) {
            Log.e(str + f57539a, exc.getMessage(), exc);
        }
    }

    /* renamed from: c */
    public static boolean m62632c() {
        return f57541c;
    }

    /* renamed from: d */
    public static boolean m62633d() {
        return f57540b;
    }
}
