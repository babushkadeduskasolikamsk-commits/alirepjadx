package p412m8;

import android.content.Context;
import p243g8.AbstractC14779f;

/* renamed from: m8.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19050a {

    /* renamed from: a */
    public static Context f55505a;

    /* renamed from: m8.a$a */
    public static final class a {

        /* renamed from: a */
        public static int f55506a;

        /* renamed from: a */
        public static boolean m61077a(Context context) {
            m61082f(context);
            int i11 = f55506a;
            return i11 == 3 || i11 == 1;
        }

        /* renamed from: b */
        public static boolean m61078b(Context context) {
            m61082f(context);
            return f55506a == 1;
        }

        /* renamed from: c */
        public static boolean m61079c(Context context) {
            m61082f(context);
            return f55506a == 2;
        }

        /* renamed from: d */
        public static boolean m61080d(Context context) {
            m61082f(context);
            return f55506a == 3;
        }

        /* renamed from: e */
        public static boolean m61081e(Context context) {
            m61082f(context);
            return f55506a == 4;
        }

        /* renamed from: f */
        public static void m61082f(Context context) {
            if (context == null) {
                m61084h(AbstractC19050a.f55505a.getString(AbstractC14779f.f43696a));
            } else {
                m61084h(context.getString(AbstractC14779f.f43696a));
            }
        }

        /* renamed from: g */
        public static void m61083g(int i11) {
            f55506a = i11;
        }

        /* renamed from: h */
        public static void m61084h(String str) {
            if ("tablet_land".equals(str)) {
                m61083g(1);
                return;
            }
            if ("tablet_port".equals(str)) {
                m61083g(2);
            } else if ("phone_land".equals(str)) {
                m61083g(3);
            } else if ("phone_port".equals(str)) {
                m61083g(4);
            }
        }
    }

    /* renamed from: b */
    public static int m61076b(Context context, float f11) {
        if (context == null) {
            return 0;
        }
        return (int) ((context.getResources().getDisplayMetrics().density * f11) + 0.5f);
    }
}
