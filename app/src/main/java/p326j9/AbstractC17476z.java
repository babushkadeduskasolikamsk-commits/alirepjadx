package p326j9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.p129ut.device.UTDevice;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import p212f9.AbstractC14457b;
import p212f9.AbstractC14458c;

/* renamed from: j9.z */
/* loaded from: classes4.dex */
public abstract class AbstractC17476z {

    /* renamed from: a */
    public static Map f50530a;

    /* renamed from: a */
    public static String m57111a() {
        try {
            Field declaredField = Build.class.getDeclaredField("YUNOS_BUILD_VERSION");
            if (declaredField == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (String) declaredField.get(new String());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static synchronized Map m57112b(Context context) {
        Map map = f50530a;
        if (map != null) {
            return map;
        }
        if (context == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        try {
            try {
                map2.put(LogField.UTDID.toString(), UTDevice.getUtdid(context));
            } catch (Exception unused) {
                Log.e("", "utdid4all jar doesn't exist");
            }
            map2.put(LogField.IMEI.toString(), AbstractC17467q.m57077b(context));
            map2.put(LogField.IMSI.toString(), AbstractC17467q.m57079d(context));
            map2.put(LogField.DEVICE_MODEL.toString(), Build.MODEL);
            map2.put(LogField.BRAND.toString(), Build.BRAND);
            map2.put(LogField.OSVERSION.toString(), Build.VERSION.RELEASE);
            map2.put(LogField.OS.toString(), "a");
            try {
                map2.put(LogField.APPVERSION.toString(), context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            } catch (PackageManager.NameNotFoundException unused2) {
                map2.put(LogField.APPVERSION.toString(), "Unknown");
            }
            if (m57118h()) {
                map2.put(LogField.OS.toString(), "y");
                String strM57113c = m57113c();
                if (!AbstractC17472v.m57098f(strM57113c)) {
                    map2.put(UTMCLogFields.DEVICE_ID.toString(), strM57113c);
                }
                String property = System.getProperty("ro.yunos.version");
                if (!AbstractC17472v.m57098f(property)) {
                    map2.put(LogField.OSVERSION.toString(), property);
                }
                String strM57111a = m57111a();
                if (!AbstractC17472v.m57098f(strM57111a)) {
                    map2.put(LogField.OSVERSION.toString(), strM57111a);
                }
            }
            if (m57119i()) {
                map2.put(LogField.OS.toString(), "a");
            }
            try {
                Configuration configuration = new Configuration();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                if (configuration.locale != null) {
                    map2.put(LogField.LANGUAGE.toString(), configuration.locale.toString());
                } else {
                    map2.put(LogField.LANGUAGE.toString(), "Unknown");
                }
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                int i11 = displayMetrics.widthPixels;
                int i12 = displayMetrics.heightPixels;
                if (i12 > i11) {
                    map2.put(LogField.RESOLUTION.toString(), i12 + "*" + i11);
                } else {
                    map2.put(LogField.RESOLUTION.toString(), i11 + "*" + i12);
                }
            } catch (Exception unused3) {
                map2.put(LogField.RESOLUTION.toString(), "Unknown");
            }
            m57120j(context, map2);
            f50530a = map2;
            return map2;
        } catch (Exception unused4) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m57113c() throws ClassNotFoundException {
        String strM57102a = AbstractC17473w.m57102a("ro.aliyun.clouduuid");
        if (AbstractC17472v.m57098f(strM57102a)) {
            strM57102a = AbstractC17473w.m57102a("ro.sys.aliyun.clouduuid");
        }
        return AbstractC17472v.m57098f(strM57102a) ? m57114d() : strM57102a;
    }

    /* renamed from: d */
    public static String m57114d() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static boolean m57115e(Context context) {
        if (context == null) {
            return false;
        }
        return m57116f(context) || m57117g(context);
    }

    /* renamed from: f */
    public static boolean m57116f(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getPhoneType() == 0;
    }

    /* renamed from: g */
    public static boolean m57117g(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: h */
    public static boolean m57118h() {
        if ((System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) && TextUtils.isEmpty(System.getProperty("ro.yunos.version")) && TextUtils.isEmpty(AbstractC17473w.m57102a("ro.yunos.build.version"))) {
            return m57119i();
        }
        return true;
    }

    /* renamed from: i */
    public static boolean m57119i() {
        return (TextUtils.isEmpty(AbstractC17473w.m57102a("ro.yunos.product.chip")) && TextUtils.isEmpty(AbstractC17473w.m57102a("ro.yunos.hardware"))) ? false : true;
    }

    /* renamed from: j */
    public static void m57120j(Context context, Map map) {
        if (context == null || map == null) {
            return;
        }
        AbstractC17461k.m57049f("UTMCDevice", "updateDeviceNetworkStatus");
        try {
            String[] strArrM50906f = AbstractC14458c.m50906f(context);
            map.put(LogField.ACCESS.toString(), strArrM50906f[0]);
            if (strArrM50906f[0].equals("2G/3G")) {
                map.put(LogField.ACCESS_SUBTYPE.toString(), strArrM50906f[1]);
            } else if (strArrM50906f[1].equals("5G")) {
                map.put(LogField.ACCESS_SUBTYPE.toString(), "5G");
            } else {
                map.put(LogField.ACCESS_SUBTYPE.toString(), "Unknown");
            }
        } catch (Exception unused) {
            map.put(LogField.ACCESS.toString(), "Unknown");
            map.put(LogField.ACCESS_SUBTYPE.toString(), "Unknown");
        }
        map.put(LogField.CARRIER.toString(), AbstractC14457b.m50896c());
    }

    /* renamed from: k */
    public static synchronized void m57121k(Context context) {
        m57120j(context, f50530a);
    }
}
