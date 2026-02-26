package kp;

import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: kp.n */
/* loaded from: classes.dex */
public abstract class AbstractC18750n {

    /* renamed from: a */
    public static List f54323a = new ArrayList();

    /* renamed from: b */
    public static List f54324b = new ArrayList();

    static {
        m60372b("SM-N9000Q,SM-P601,SM-A300F,SM-J330F,SM-J400M,SM-A750FN,SM-A730F,BBF100-6,GT-P7500".toLowerCase());
        m60372b("BBF100-6,BBB100-2,BBE100-4,BBF100-1,BBB100-1,BBF100-2".toLowerCase());
        m60372b("BBD100-1,BBE100-5,BBE100-1,BBB100-7,Philips S386".toLowerCase());
        m60372b("SM-A530F,BLL-L21,BBE100-1,BBE100-2,SM-J510MN,EVA-L09,LG-X230,Azumi_IRO_A5_Q".toLowerCase());
        m60371a("blackberry".toLowerCase());
    }

    /* renamed from: a */
    public static void m60371a(String str) {
        if (str != null) {
            for (String str2 : str.split(",")) {
                if (str2 != null) {
                    f54324b.add(str2.toLowerCase());
                }
            }
        }
    }

    /* renamed from: b */
    public static void m60372b(String str) {
        if (str != null) {
            for (String str2 : str.split(",")) {
                if (str2 != null) {
                    f54323a.add(str2.toLowerCase());
                }
            }
        }
    }

    /* renamed from: c */
    public static boolean m60373c() {
        String str = Build.MODEL;
        String str2 = Build.BRAND;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return true;
        }
        return (f54324b.contains(str2.toLowerCase()) || f54323a.contains(str.toLowerCase())) ? false : true;
    }
}
