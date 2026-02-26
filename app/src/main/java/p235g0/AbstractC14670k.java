package p235g0;

import android.os.Environment;

/* renamed from: g0.k */
/* loaded from: classes.dex */
public abstract class AbstractC14670k {
    /* renamed from: a */
    public static boolean m51718a() {
        try {
            String externalStorageState = Environment.getExternalStorageState();
            if (externalStorageState != null) {
                return externalStorageState.equals("mounted");
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
