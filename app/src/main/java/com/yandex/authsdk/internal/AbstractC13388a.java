package com.yandex.authsdk.internal;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p252h.AbstractC14982b;

/* renamed from: com.yandex.authsdk.internal.a */
/* loaded from: classes5.dex */
public abstract class AbstractC13388a {
    /* renamed from: a */
    public static final ApplicationInfo m47821a(PackageManager packageManager, String packageName, long j11) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(j11));
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "{\n        this.getApplic…nfoFlags.of(flags))\n    }");
            return applicationInfo;
        }
        ApplicationInfo applicationInfo2 = packageManager.getApplicationInfo(packageName, (int) j11);
        Intrinsics.checkNotNullExpressionValue(applicationInfo2, "{\n        this.getApplic…ame, flags.toInt())\n    }");
        return applicationInfo2;
    }

    /* renamed from: b */
    public static final List m47822b(PackageManager packageManager, String packageName) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        int i11 = 0;
        if (Build.VERSION.SDK_INT < 28) {
            Signature[] sig = m47824d(packageManager, packageName, 64L).signatures;
            Intrinsics.checkNotNullExpressionValue(sig, "sig");
            ArrayList arrayList = new ArrayList(sig.length);
            int length = sig.length;
            while (i11 < length) {
                Signature signature = sig[i11];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(signature.toByteArray());
                arrayList.add(messageDigest.digest());
                i11++;
            }
            return arrayList;
        }
        SigningInfo signingInfo = m47824d(packageManager, packageName, 134217728L).signingInfo;
        if (signingInfo.hasMultipleSigners()) {
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "sig.apkContentsSigners");
            ArrayList arrayList2 = new ArrayList(apkContentsSigners.length);
            int length2 = apkContentsSigners.length;
            while (i11 < length2) {
                Signature signature2 = apkContentsSigners[i11];
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA");
                messageDigest2.update(signature2.toByteArray());
                arrayList2.add(messageDigest2.digest());
                i11++;
            }
            return arrayList2;
        }
        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
        Intrinsics.checkNotNullExpressionValue(signingCertificateHistory, "sig.signingCertificateHistory");
        ArrayList arrayList3 = new ArrayList(signingCertificateHistory.length);
        int length3 = signingCertificateHistory.length;
        while (i11 < length3) {
            Signature signature3 = signingCertificateHistory[i11];
            MessageDigest messageDigest3 = MessageDigest.getInstance("SHA");
            messageDigest3.update(signature3.toByteArray());
            arrayList3.add(messageDigest3.digest());
            i11++;
        }
        return arrayList3;
    }

    /* renamed from: c */
    public static final List m47823c(PackageManager packageManager, long j11) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        if (Build.VERSION.SDK_INT >= 33) {
            List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(PackageManager.ApplicationInfoFlags.of(j11));
            Intrinsics.checkNotNullExpressionValue(installedApplications, "{\n        this.getInstal…nfoFlags.of(flags))\n    }");
            return installedApplications;
        }
        List<ApplicationInfo> installedApplications2 = packageManager.getInstalledApplications((int) j11);
        Intrinsics.checkNotNullExpressionValue(installedApplications2, "{\n        this.getInstal…ions(flags.toInt())\n    }");
        return installedApplications2;
    }

    /* renamed from: d */
    public static final PackageInfo m47824d(PackageManager packageManager, String packageName, long j11) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(j11));
            Intrinsics.checkNotNullExpressionValue(packageInfo, "{\n        this.getPackag…nfoFlags.of(flags))\n    }");
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(packageName, (int) j11);
        Intrinsics.checkNotNullExpressionValue(packageInfo2, "{\n        this.getPackag…ame, flags.toInt())\n    }");
        return packageInfo2;
    }

    /* renamed from: e */
    public static final Object m47825e(Intent intent, String str, Class clazz) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra(str, clazz) : intent.getParcelableExtra(str);
    }

    /* renamed from: f */
    public static final Serializable m47826f(Intent intent, String str, Class clazz) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Build.VERSION.SDK_INT >= 33) {
            return intent.getSerializableExtra(str, clazz);
        }
        Serializable serializableExtra = intent.getSerializableExtra(str);
        if (AbstractC14982b.m52392a(serializableExtra)) {
            return serializableExtra;
        }
        return null;
    }

    /* renamed from: g */
    public static final List m47827g(PackageManager packageManager, Intent intent, long j11) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(j11));
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "{\n        this.queryInte…nfoFlags.of(flags))\n    }");
            return listQueryIntentActivities;
        }
        List<ResolveInfo> listQueryIntentActivities2 = packageManager.queryIntentActivities(intent, (int) j11);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities2, "{\n        this.queryInte…ent, flags.toInt())\n    }");
        return listQueryIntentActivities2;
    }

    /* renamed from: h */
    public static /* synthetic */ List m47828h(PackageManager packageManager, Intent intent, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return m47827g(packageManager, intent, j11);
    }

    /* renamed from: i */
    public static final ResolveInfo m47829i(PackageManager packageManager, Intent intent, long j11) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        return Build.VERSION.SDK_INT >= 33 ? packageManager.resolveService(intent, PackageManager.ResolveInfoFlags.of(j11)) : packageManager.resolveService(intent, (int) j11);
    }

    /* renamed from: j */
    public static /* synthetic */ ResolveInfo m47830j(PackageManager packageManager, Intent intent, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 0;
        }
        return m47829i(packageManager, intent, j11);
    }
}
