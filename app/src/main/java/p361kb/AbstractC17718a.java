package p361kb;

import android.content.Context;
import android.os.Build;
import p451o7.AbstractC19583a;
import p546r7.AbstractC20679a;

/* renamed from: kb.a */
/* loaded from: classes4.dex */
public abstract class AbstractC17718a {

    /* renamed from: a */
    public static String f52571a;

    /* renamed from: a */
    public static String m57687a(Context context) {
        String str = f52571a;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return "4khm4sddhre!34%#";
        }
        if (Build.VERSION.SDK_INT >= 23) {
            f52571a = AbstractC20679a.m66169c(context);
        } else {
            f52571a = AbstractC20679a.m66167a(context);
        }
        if (f52571a.equals("null")) {
            f52571a = "4khm4sddhre!34%#";
        }
        if (f52571a.length() > 16) {
            f52571a = f52571a.substring(0, 16);
        } else if (f52571a.length() < 16) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f52571a);
            sb2.append(String.format("%1$0" + (16 - f52571a.length()) + "d", 0));
            f52571a = sb2.toString();
        }
        return f52571a;
    }

    /* renamed from: b */
    public static String m57688b(Context context, String str) {
        return (str == null || str.length() < 8 || !str.substring(0, 8).equals("$token1$")) ? str : AbstractC19583a.m62600b(str.substring(8), m57687a(context));
    }
}
