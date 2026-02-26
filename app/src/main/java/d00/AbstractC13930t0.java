package d00;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import p00.C20001d;

/* renamed from: d00.t0 */
/* loaded from: classes5.dex */
public abstract class AbstractC13930t0 {

    /* renamed from: a */
    public static final Object f41352a = new Object();

    /* renamed from: b */
    public static boolean f41353b;

    /* renamed from: c */
    public static String f41354c;

    /* renamed from: d */
    public static int f41355d;

    /* renamed from: a */
    public static int m49366a(Context context) {
        m49367b(context);
        return f41355d;
    }

    /* renamed from: b */
    public static void m49367b(Context context) {
        Bundle bundle;
        synchronized (f41352a) {
            try {
                if (f41353b) {
                    return;
                }
                f41353b = true;
                try {
                    bundle = C20001d.m64268a(context).m64263c(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e11);
                }
                if (bundle == null) {
                    return;
                }
                f41354c = bundle.getString("com.google.app.id");
                f41355d = bundle.getInt("com.google.android.gms.version");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
