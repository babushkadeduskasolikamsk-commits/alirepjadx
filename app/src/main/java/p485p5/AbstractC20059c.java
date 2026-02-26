package p485p5;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import p508q5.AbstractC20367b;

/* renamed from: p5.c */
/* loaded from: classes.dex */
public abstract class AbstractC20059c {

    /* renamed from: a */
    public static String[] f58828a = new String[0];

    /* renamed from: b */
    public static String[] f58829b = {"amdc.m.taobao.com", "amdc.wapa.taobao.com", "amdc.taobao.net"};

    /* renamed from: c */
    public static String[][] f58830c = {new String[]{AbstractC20367b.m65197e(203119206064L), AbstractC20367b.m65197e(203119211219L)}, new String[]{AbstractC20367b.m65197e(106011052006L)}, null};

    /* renamed from: a */
    public static String m64364a() {
        return f58829b[AbstractC3018e.m14181e().getEnvMode()];
    }

    /* renamed from: b */
    public static String[] m64365b() {
        return f58830c[AbstractC3018e.m14181e().getEnvMode()];
    }

    /* renamed from: c */
    public static boolean m64366c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(m64364a());
    }

    /* renamed from: d */
    public static void m64367d(String[] strArr) {
        if (strArr == null || strArr.length < 2) {
            throw new IllegalArgumentException("domains is null or length < 2");
        }
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (TextUtils.isEmpty(strArr[i11])) {
                throw new IllegalArgumentException("domains[" + i11 + "] is null or empty");
            }
        }
        f58829b = strArr;
    }
}
