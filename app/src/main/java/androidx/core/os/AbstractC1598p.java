package androidx.core.os;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* renamed from: androidx.core.os.p */
/* loaded from: classes.dex */
public abstract class AbstractC1598p {

    /* renamed from: androidx.core.os.p$a */
    public static class a {
        /* renamed from: a */
        public static boolean m7103a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    /* renamed from: a */
    public static boolean m7102a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.m7103a(context);
        }
        return true;
    }
}
