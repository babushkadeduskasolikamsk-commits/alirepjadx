package mtopsdk.mtop.intf;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: mtopsdk.mtop.intf.a */
/* loaded from: classes6.dex */
public abstract class AbstractC19224a {

    /* renamed from: a */
    public static ConcurrentMap f56144a = new ConcurrentHashMap();

    /* renamed from: a */
    public static boolean m61627a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Mtop.m61600i(str) != null && !f56144a.containsKey(str2)) {
            synchronized (AbstractC19224a.class) {
                try {
                    if (!f56144a.containsKey(str2)) {
                        f56144a.put(str2, str);
                        return true;
                    }
                } finally {
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static String m61628b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (String) f56144a.get(str);
    }
}
