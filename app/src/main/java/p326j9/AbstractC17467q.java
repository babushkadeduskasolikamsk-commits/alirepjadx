package p326j9;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* renamed from: j9.q */
/* loaded from: classes4.dex */
public abstract class AbstractC17467q {

    /* renamed from: a */
    public static final Random f50517a = new Random();

    /* renamed from: b */
    public static String f50518b = "";

    /* renamed from: c */
    public static String f50519c = "";

    /* renamed from: d */
    public static boolean f50520d = false;

    /* renamed from: e */
    public static boolean f50521e = false;

    /* renamed from: a */
    public static boolean m57076a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                return context.checkPermission(str, Binder.getCallingPid(), Binder.getCallingUid()) == 0;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* renamed from: b */
    public static String m57077b(Context context) {
        String strM57078c;
        if (context != null) {
            try {
                String string = context.getSharedPreferences("UTCommon", 0).getString("_ie", "");
                if (!AbstractC17472v.m57098f(string)) {
                    String str = new String(AbstractC17451b.m56998a(string.getBytes(), 2), Constants.ENCODING);
                    if (!AbstractC17472v.m57098f(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
            strM57078c = m57078c(context);
        } else {
            strM57078c = null;
        }
        if (AbstractC17472v.m57098f(strM57078c)) {
            strM57078c = m57081f();
        }
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_ie", new String(AbstractC17451b.m57000c(strM57078c.getBytes(Constants.ENCODING), 2)));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        return strM57078c;
    }

    /* renamed from: c */
    public static synchronized String m57078c(Context context) {
        if (f50520d) {
            return f50518b;
        }
        if (context == null) {
            return null;
        }
        try {
            if (!m57076a(context, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
        } catch (Throwable unused) {
        }
        try {
            AbstractC17461k.m57049f("PhoneInfoUtils", "getImei");
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                f50518b = telephonyManager.getDeviceId();
            }
        } catch (Throwable unused2) {
        }
        f50520d = true;
        return f50518b;
    }

    /* renamed from: d */
    public static String m57079d(Context context) {
        String strM57080e;
        if (context != null) {
            try {
                String string = context.getSharedPreferences("UTCommon", 0).getString("_is", "");
                if (!AbstractC17472v.m57098f(string)) {
                    String str = new String(AbstractC17451b.m56998a(string.getBytes(), 2), Constants.ENCODING);
                    if (!AbstractC17472v.m57098f(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
            strM57080e = m57080e(context);
        } else {
            strM57080e = null;
        }
        if (AbstractC17472v.m57098f(strM57080e)) {
            strM57080e = m57081f();
        }
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_is", new String(AbstractC17451b.m57000c(strM57080e.getBytes(Constants.ENCODING), 2)));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        return strM57080e;
    }

    /* renamed from: e */
    public static synchronized String m57080e(Context context) {
        if (f50521e) {
            return f50519c;
        }
        if (context == null) {
            return null;
        }
        try {
            if (!m57076a(context, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
        } catch (Throwable unused) {
        }
        try {
            AbstractC17461k.m57049f("PhoneInfoUtils", "getImsi");
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                f50519c = telephonyManager.getSubscriberId();
            }
        } catch (Throwable unused2) {
        }
        f50521e = true;
        return f50519c;
    }

    /* renamed from: f */
    public static final String m57081f() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        Random random = f50517a;
        int iNextInt = random.nextInt();
        int iNextInt2 = random.nextInt();
        byte[] bArrM57039a = AbstractC17459i.m57039a(iCurrentTimeMillis);
        byte[] bArrM57039a2 = AbstractC17459i.m57039a(iNanoTime);
        byte[] bArrM57039a3 = AbstractC17459i.m57039a(iNextInt);
        byte[] bArrM57039a4 = AbstractC17459i.m57039a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrM57039a, 0, bArr, 0, 4);
        System.arraycopy(bArrM57039a2, 0, bArr, 4, 4);
        System.arraycopy(bArrM57039a3, 0, bArr, 8, 4);
        System.arraycopy(bArrM57039a4, 0, bArr, 12, 4);
        return AbstractC17451b.m57002e(bArr, 2);
    }
}
