package p605s9;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: s9.d */
/* loaded from: classes.dex */
public abstract class AbstractC21482d {

    /* renamed from: a */
    public static final HashMap f63683a = new HashMap();

    /* renamed from: b */
    public static final ArrayList f63684b = new ArrayList();

    /* renamed from: a */
    public static String m68937a(String str) {
        return (String) f63683a.get(str);
    }

    /* renamed from: b */
    public static ArrayList m68938b() {
        return f63684b;
    }

    /* renamed from: c */
    public static boolean m68939c(Context context) {
        if (context == null) {
            return false;
        }
        C21481c.m68935a(context).m68936b();
        return true;
    }

    /* renamed from: d */
    public static void m68940d(String str, String str2) {
        f63683a.put(str, str2);
    }
}
