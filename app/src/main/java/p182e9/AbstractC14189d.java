package p182e9;

import android.content.Context;
import com.taobao.p120dp.DeviceSecuritySDK;
import p326j9.AbstractC17469s;

/* renamed from: e9.d */
/* loaded from: classes4.dex */
public abstract class AbstractC14189d {

    /* renamed from: a */
    public static String f41935a = null;

    /* renamed from: b */
    public static boolean f41936b = true;

    /* renamed from: a */
    public static String m50183a(Context context) {
        if (context == null || !f41936b) {
            return null;
        }
        try {
            int i11 = DeviceSecuritySDK.ENVIRONMENT_ONLINE;
            Object objM57089d = AbstractC17469s.m57089d(DeviceSecuritySDK.class, "getInstance", new Object[]{context}, Context.class);
            if (objM57089d == null) {
                return null;
            }
            Object objM57086a = AbstractC17469s.m57086a(objM57089d, "getSecurityToken");
            if (objM57086a != null) {
                f41935a = (String) objM57086a;
            }
            return (String) objM57086a;
        } catch (Exception unused) {
            return null;
        }
    }
}
