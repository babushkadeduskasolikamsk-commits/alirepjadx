package p182e9;

import android.content.Context;
import android.media.MediaDrm;
import android.os.Build;
import android.provider.Settings;
import android.util.Base64;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.UUID;
import p773y8.C23156d;

/* renamed from: e9.f */
/* loaded from: classes4.dex */
public abstract class AbstractC14191f {

    /* renamed from: a */
    public static String f41939a = "";

    /* renamed from: b */
    public static boolean f41940b = false;

    /* renamed from: c */
    public static String f41941c = "";

    /* renamed from: d */
    public static boolean f41942d = false;

    /* renamed from: e */
    public static String f41943e = "";

    /* renamed from: f */
    public static boolean f41944f = false;

    /* renamed from: a */
    public static String m50187a(Context context) {
        if (f41940b || context == null) {
            return f41939a;
        }
        try {
            f41939a = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
        }
        f41940b = true;
        return f41939a;
    }

    /* renamed from: b */
    public static String m50188b(Context context) {
        if (f41944f || context == null) {
            return f41943e;
        }
        synchronized (AbstractC14191f.class) {
            try {
                if (f41944f) {
                    return f41943e;
                }
                String str = "aid=" + m50187a(context) + ",wvid=" + m50189c() + "," + CommonUrlParts.HUAWEI_OAID + "=" + C23156d.m73331o().m73388s();
                f41943e = str;
                f41944f = true;
                return str;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public static String m50189c() {
        MediaDrm mediaDrm;
        if (f41942d) {
            return f41941c;
        }
        int i11 = Build.VERSION.SDK_INT;
        MediaDrm mediaDrm2 = null;
        try {
            mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
        } catch (Throwable unused) {
        }
        try {
            f41941c = Base64.encodeToString(mediaDrm.getPropertyByteArray("deviceUniqueId"), 0).trim();
            if (i11 >= 28) {
                mediaDrm.release();
            } else {
                mediaDrm.release();
            }
        } catch (Throwable unused2) {
            mediaDrm2 = mediaDrm;
            if (mediaDrm2 != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    mediaDrm2.release();
                } else {
                    mediaDrm2.release();
                }
            }
            f41942d = true;
            return f41941c;
        }
        f41942d = true;
        return f41941c;
    }
}
