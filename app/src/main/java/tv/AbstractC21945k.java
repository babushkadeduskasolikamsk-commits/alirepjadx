package tv;

import android.text.TextUtils;
import java.util.Collection;

/* renamed from: tv.k */
/* loaded from: classes.dex */
public abstract class AbstractC21945k {
    /* renamed from: a */
    public static void m70050a(boolean z11, String str) {
        if (!z11) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static String m70051b(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    /* renamed from: c */
    public static Collection m70052c(Collection collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return collection;
    }

    /* renamed from: d */
    public static Object m70053d(Object obj) {
        return m70054e(obj, "Argument must not be null");
    }

    /* renamed from: e */
    public static Object m70054e(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }
}
