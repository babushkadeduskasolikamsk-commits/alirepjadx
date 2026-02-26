package p326j9;

import android.util.Log;

/* renamed from: j9.w */
/* loaded from: classes4.dex */
public abstract class AbstractC17473w {
    /* renamed from: a */
    public static String m57102a(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e11) {
            Log.e("SystemProperties", "get() ERROR!!! Exception!", e11);
            return "";
        }
    }
}
