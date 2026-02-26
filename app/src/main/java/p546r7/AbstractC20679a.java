package p546r7;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p129ut.device.UTDevice;
import java.util.UUID;

/* renamed from: r7.a */
/* loaded from: classes.dex */
public abstract class AbstractC20679a {

    /* renamed from: a */
    public static String f60883a;

    /* renamed from: a */
    public static String m66167a(Context context) {
        String deviceId;
        TelephonyManager telephonyManager;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            deviceId = "";
        } else {
            try {
                deviceId = telephonyManager.getDeviceId();
            } catch (Exception unused) {
            }
        }
        return TextUtils.isEmpty(deviceId) ? "null" : deviceId;
    }

    /* renamed from: b */
    public static String m66168b(Context context) {
        return UUID.nameUUIDFromBytes((m66169c(context) + UUID.randomUUID().toString() + UUID.randomUUID().toString() + UUID.randomUUID().toString()).getBytes()).toString();
    }

    /* renamed from: c */
    public static String m66169c(Context context) {
        String string;
        if (f60883a == null) {
            try {
                string = UTDevice.getUtdid(context);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
                string = null;
            }
            if (string == null) {
                synchronized (AbstractC20679a.class) {
                    string = UUID.randomUUID().toString();
                }
            }
            f60883a = string;
        }
        return f60883a;
    }
}
