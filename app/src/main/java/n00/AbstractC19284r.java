package n00;

import a00.C0021h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import p00.C20001d;

/* renamed from: n00.r */
/* loaded from: classes5.dex */
public abstract class AbstractC19284r {
    /* renamed from: a */
    public static boolean m61945a(Context context, int i11) throws PackageManager.NameNotFoundException {
        if (!m61946b(context, i11, "com.google.android.gms")) {
            return false;
        }
        try {
            return C0021h.m66a(context).m69b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable("UidVerifier", 3);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m61946b(Context context, int i11, String str) {
        return C20001d.m64268a(context).m64267g(i11, str);
    }
}
