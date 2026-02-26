package r70;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r70.h */
/* loaded from: classes4.dex */
public abstract class AbstractC20687h {
    /* renamed from: a */
    public static final ApplicationInfo m66182a(PackageManager packageManager, String packageName, int i11) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(i11));
            Intrinsics.checkNotNull(applicationInfo);
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = packageManager.getApplicationInfo(packageName, i11);
        Intrinsics.checkNotNull(applicationInfo2);
        return applicationInfo2;
    }

    /* renamed from: b */
    public static final List m66183b(PackageManager packageManager, Intent intent, long j11) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(j11));
            Intrinsics.checkNotNull(listQueryIntentActivities);
            return listQueryIntentActivities;
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, (int) j11);
        Intrinsics.checkNotNull(listQueryIntentActivities2);
        return listQueryIntentActivities2;
    }

    /* renamed from: c */
    public static /* synthetic */ List m66184c(PackageManager packageManager, Intent intent, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return m66183b(packageManager, intent, j11);
    }

    /* renamed from: d */
    public static final PackageInfo m66185d(PackageManager packageManager, String packageName, int i11) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(i11));
            Intrinsics.checkNotNull(packageInfo);
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(packageName, i11);
        Intrinsics.checkNotNull(packageInfo2);
        return packageInfo2;
    }

    /* renamed from: e */
    public static final ResolveInfo m66186e(PackageManager packageManager, Intent intent, long j11) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return Build.VERSION.SDK_INT >= 33 ? packageManager.resolveService(intent, PackageManager.ResolveInfoFlags.of(j11)) : packageManager.resolveService(intent, (int) j11);
    }

    /* renamed from: f */
    public static /* synthetic */ ResolveInfo m66187f(PackageManager packageManager, Intent intent, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return m66186e(packageManager, intent, j11);
    }
}
