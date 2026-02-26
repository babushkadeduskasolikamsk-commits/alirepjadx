package p385l7;

import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;

/* renamed from: l7.b */
/* loaded from: classes.dex */
public abstract class AbstractC18883b {

    /* renamed from: a */
    public static boolean f55088a = false;

    /* renamed from: a */
    public static void m60712a(String str) {
        synchronized ("Network.mtop") {
            AbstractC8190i.m30867e("Network.mtop", "mtopApi " + str, new Object[0]);
        }
    }

    /* renamed from: b */
    public static void m60713b(String str, Map map) {
        synchronized ("Network.mtop") {
            try {
                try {
                    AbstractC8190i.m30867e("Network.mtop", "mtopApi " + str, new Object[0]);
                    AbstractC8190i.m30867e("Network.mtop", "param begin:=====================", new Object[0]);
                    if (map != null) {
                        for (String str2 : map.keySet()) {
                            AbstractC8190i.m30867e("Network.mtop", "    " + str2 + ":  " + ((String) map.get(str2)), new Object[0]);
                        }
                    }
                    AbstractC8190i.m30867e("Network.mtop", "param end:=====================", new Object[0]);
                } catch (Exception unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
