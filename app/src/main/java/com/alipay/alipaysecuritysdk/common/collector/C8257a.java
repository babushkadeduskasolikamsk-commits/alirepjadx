package com.alipay.alipaysecuritysdk.common.collector;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* renamed from: com.alipay.alipaysecuritysdk.common.collector.a */
/* loaded from: classes.dex */
public final class C8257a {
    /* renamed from: a */
    public static byte[] m31042a(Context context, String str) {
        try {
            byte[] bArrM31043b = m31043b(context, str);
            if (bArrM31043b == null) {
                return null;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArrM31043b))).getPublicKey().getEncoded();
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return null;
        }
    }

    /* renamed from: b */
    private static byte[] m31043b(Context context, String str) {
        if (C8267e.m31132c(str)) {
            return null;
        }
        try {
            for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(64)) {
                if (str.equals(packageInfo.packageName)) {
                    return packageInfo.signatures[0].toByteArray();
                }
            }
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
        }
        return null;
    }

    /* renamed from: a */
    public static String m31041a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return "0.0.0";
        }
    }
}
