package p283i;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: i.a */
/* loaded from: classes3.dex */
public abstract class AbstractC15232a {

    /* renamed from: a */
    public static Map f45114a;

    /* renamed from: a */
    public static String m53090a(String str) {
        String str2;
        if (f45114a == null || TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (AbstractC15232a.class) {
            try {
                str2 = f45114a.containsKey(str) ? (String) f45114a.get(str) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str2;
    }
}
