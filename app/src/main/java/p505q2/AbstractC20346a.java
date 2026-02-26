package p505q2;

import android.content.pm.PackageInfo;
import android.os.Build;

/* renamed from: q2.a */
/* loaded from: classes.dex */
public abstract class AbstractC20346a {

    /* renamed from: q2.a$a */
    public static class a {
        /* renamed from: a */
        public static long m65139a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    /* renamed from: a */
    public static long m65138a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? a.m65139a(packageInfo) : packageInfo.versionCode;
    }
}
