package p198ew;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: ew.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14305a {
    /* renamed from: a */
    public static String m50452a(String str, String str2) {
        return str + "." + str2;
    }

    /* renamed from: b */
    public static boolean m50453b(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str)) {
            try {
                if (context.getPackageManager().getPackageInfo(str, 1) != null) {
                    return true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }
}
