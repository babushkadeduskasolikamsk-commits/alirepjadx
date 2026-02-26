package p326j9;

import android.os.Build;

/* renamed from: j9.d */
/* loaded from: classes.dex */
public abstract class AbstractC17454d {
    /* renamed from: a */
    public static boolean m57028a() {
        if (Build.VERSION.SDK_INT < 29) {
            String str = Build.VERSION.CODENAME;
            if (str.length() != 1 || str.charAt(0) < 'Q' || str.charAt(0) > 'Z') {
                return false;
            }
        }
        return true;
    }
}
