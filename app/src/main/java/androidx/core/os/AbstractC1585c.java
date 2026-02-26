package androidx.core.os;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;

/* renamed from: androidx.core.os.c */
/* loaded from: classes.dex */
public abstract class AbstractC1585c {

    /* renamed from: androidx.core.os.c$a */
    /* loaded from: classes3.dex */
    public static class a {
        /* renamed from: a */
        public static IBinder m7064a(Bundle bundle, String str) {
            return bundle.getBinder(str);
        }

        /* renamed from: b */
        public static void m7065b(Bundle bundle, String str, IBinder iBinder) {
            bundle.putBinder(str, iBinder);
        }
    }

    /* renamed from: androidx.core.os.c$b */
    public static class b {
        /* renamed from: a */
        public static Object m7066a(Bundle bundle, String str, Class cls) {
            return bundle.getParcelable(str, cls);
        }
    }

    /* renamed from: a */
    public static IBinder m7061a(Bundle bundle, String str) {
        return a.m7064a(bundle, str);
    }

    /* renamed from: b */
    public static Object m7062b(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return b.m7066a(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* renamed from: c */
    public static void m7063c(Bundle bundle, String str, IBinder iBinder) {
        a.m7065b(bundle, str, iBinder);
    }
}
