package n00;

import android.content.Context;
import android.util.Log;
import d00.AbstractC13910m;

/* renamed from: n00.h */
/* loaded from: classes5.dex */
public abstract class AbstractC19274h {

    /* renamed from: a */
    public static final String[] f56482a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* renamed from: a */
    public static boolean m61917a(Context context, Throwable th2) {
        try {
            AbstractC13910m.m49335l(context);
            AbstractC13910m.m49335l(th2);
            return false;
        } catch (Exception e11) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e11);
            return false;
        }
    }
}
