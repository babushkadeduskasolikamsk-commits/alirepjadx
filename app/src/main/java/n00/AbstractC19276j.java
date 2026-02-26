package n00;

import a00.AbstractC0019g;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;

/* renamed from: n00.j */
/* loaded from: classes.dex */
public abstract class AbstractC19276j {

    /* renamed from: a */
    public static Boolean f56484a;

    /* renamed from: b */
    public static Boolean f56485b;

    /* renamed from: c */
    public static Boolean f56486c;

    /* renamed from: d */
    public static Boolean f56487d;

    /* renamed from: a */
    public static boolean m61919a(Context context) {
        return m61926h(context.getPackageManager());
    }

    /* renamed from: b */
    public static boolean m61920b() {
        int i11 = AbstractC0019g.f27a;
        return DictionaryKeys.V2_USER.equals(Build.TYPE);
    }

    /* renamed from: c */
    public static boolean m61921c(Context context) {
        return m61923e(context.getPackageManager());
    }

    /* renamed from: d */
    public static boolean m61922d(Context context) {
        if (m61921c(context) && !AbstractC19281o.m61935d()) {
            return true;
        }
        if (m61924f(context)) {
            return !AbstractC19281o.m61936e() || AbstractC19281o.m61939h();
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m61923e(PackageManager packageManager) {
        if (f56484a == null) {
            f56484a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f56484a.booleanValue();
    }

    /* renamed from: f */
    public static boolean m61924f(Context context) {
        if (f56485b == null) {
            f56485b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f56485b.booleanValue();
    }

    /* renamed from: g */
    public static boolean m61925g(Context context) {
        if (f56486c == null) {
            f56486c = Boolean.valueOf(AbstractC19281o.m61936e() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f56486c.booleanValue();
    }

    /* renamed from: h */
    public static boolean m61926h(PackageManager packageManager) {
        if (f56487d == null) {
            boolean z11 = false;
            if (AbstractC19281o.m61936e() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z11 = true;
            }
            f56487d = Boolean.valueOf(z11);
        }
        return f56487d.booleanValue();
    }
}
