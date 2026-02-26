package qh0;

import android.content.pm.PackageInfo;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC20484a {
    /* renamed from: a */
    public static final long m65488a(PackageInfo packageInfo) {
        Intrinsics.checkNotNullParameter(packageInfo, "<this>");
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }
}
