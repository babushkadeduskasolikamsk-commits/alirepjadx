package androidx.emoji2.text;

import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* renamed from: androidx.emoji2.text.f */
/* loaded from: classes.dex */
public abstract class AbstractC1969f {

    /* renamed from: androidx.emoji2.text.f$a */
    public static class a {
        /* renamed from: a */
        public static Set m9242a() {
            return b.m9243a();
        }
    }

    /* renamed from: androidx.emoji2.text.f$b */
    public static class b {
        /* renamed from: a */
        public static Set m9243a() {
            try {
                Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (objInvoke == null) {
                    return Collections.EMPTY_SET;
                }
                Set set = (Set) objInvoke;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof int[])) {
                        return Collections.EMPTY_SET;
                    }
                }
                return set;
            } catch (Throwable unused) {
                return Collections.EMPTY_SET;
            }
        }
    }

    /* renamed from: a */
    public static Set m9241a() {
        return Build.VERSION.SDK_INT >= 34 ? a.m9242a() : b.m9243a();
    }
}
