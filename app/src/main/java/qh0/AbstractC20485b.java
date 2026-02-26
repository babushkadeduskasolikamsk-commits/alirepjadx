package qh0;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qh0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC20485b {
    /* renamed from: a */
    public static final PackageInfo m65489a(PackageManager packageManager, String packageName, int i11) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(i11));
            Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(packageNa…er.PackageInfoFlags::of))");
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(packageName, i11);
        Intrinsics.checkNotNullExpressionValue(packageInfo2, "getPackageInfo(packageName, flags)");
        return packageInfo2;
    }
}
