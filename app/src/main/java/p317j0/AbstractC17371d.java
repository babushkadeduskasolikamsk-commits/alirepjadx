package p317j0;

import android.content.Context;
import android.os.Build;
import com.adjust.sdk.Constants;

/* renamed from: j0.d */
/* loaded from: classes3.dex */
public abstract class AbstractC17371d {
    /* renamed from: b */
    public static boolean m56550b() {
        String str;
        String str2 = Build.MODEL;
        if (str2 == null || !str2.contains("GT-I95") || (str = Build.MANUFACTURER) == null) {
            return false;
        }
        str.equals(Constants.REFERRER_API_SAMSUNG);
        return false;
    }

    /* renamed from: a */
    public static void m56549a(Context context) {
    }
}
