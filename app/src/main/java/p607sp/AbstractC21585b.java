package p607sp;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.DisplayMetrics;
import com.aliexpress.service.app.AbstractC8160a;

/* renamed from: sp.b */
/* loaded from: classes.dex */
public abstract class AbstractC21585b {

    /* renamed from: a */
    public static String f63930a = "Aliexpress";

    /* renamed from: sp.b$a */
    public static final class a {

        /* renamed from: a */
        public static String f63931a = "21371601";

        /* renamed from: b */
        public static String f63932b = "60028268";
    }

    /* renamed from: sp.b$b */
    public static final class b {

        /* renamed from: a */
        public static final int f63933a;

        /* renamed from: b */
        public static final String f63934b;

        /* renamed from: c */
        public static final String f63935c;

        static {
            PackageInfo packageInfo;
            try {
                packageInfo = AbstractC8160a.m30717b().getPackageManager().getPackageInfo(AbstractC8160a.m30717b().getPackageName(), 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
            f63935c = AbstractC8160a.m30717b().getPackageName();
            f63933a = packageInfo != null ? packageInfo.versionCode : 0;
            f63934b = packageInfo != null ? packageInfo.versionName : null;
        }

        /* renamed from: a */
        public static String m69235a() {
            return f63935c;
        }

        /* renamed from: b */
        public static String m69236b() {
            return f63934b;
        }
    }

    /* renamed from: sp.b$c */
    public static final class c {

        /* renamed from: a */
        public static int f63936a;

        /* renamed from: b */
        public static int f63937b;

        /* renamed from: c */
        public static int f63938c;

        static {
            DisplayMetrics displayMetrics = AbstractC8160a.m30717b().getResources().getDisplayMetrics();
            f63937b = displayMetrics.widthPixels;
            f63938c = displayMetrics.heightPixels;
        }

        /* renamed from: a */
        public static int m69237a() {
            return f63938c;
        }

        /* renamed from: b */
        public static int m69238b() {
            return f63936a;
        }

        /* renamed from: c */
        public static String m69239c() {
            int i11 = f63936a;
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "PHONE" : "PHONE_PORT" : "PHONE_LAND" : "PAD_PORT" : "PAD_LAND";
        }

        /* renamed from: d */
        public static int m69240d() {
            return f63937b;
        }

        /* renamed from: e */
        public static boolean m69241e() {
            int i11 = f63936a;
            return i11 == 1 || i11 == 2;
        }

        /* renamed from: f */
        public static boolean m69242f() {
            int i11 = f63936a;
            return (i11 == 2 || i11 == 1) ? false : true;
        }

        /* renamed from: g */
        public static void m69243g(Context context) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f63937b = displayMetrics.widthPixels;
            f63938c = displayMetrics.heightPixels;
        }

        /* renamed from: h */
        public static void m69244h(int i11) {
            f63936a = i11;
        }

        /* renamed from: i */
        public static void m69245i(String str) {
            if ("tablet_land".equals(str)) {
                m69244h(1);
                return;
            }
            if ("tablet_port".equals(str)) {
                m69244h(2);
            } else if ("phone_land".equals(str)) {
                m69244h(3);
            } else if ("phone_port".equals(str)) {
                m69244h(4);
            }
        }
    }

    /* renamed from: a */
    public static void m69234a(String str, String str2, String str3) {
        a.f63931a = str;
        a.f63932b = str2;
        f63930a = str3;
    }
}
