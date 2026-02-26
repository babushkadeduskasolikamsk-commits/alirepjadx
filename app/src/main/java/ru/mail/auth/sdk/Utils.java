package ru.mail.auth.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public abstract class Utils {

    public enum DigestAlgorithm {
        SHA1("SHA-1"),
        SHA256("SHA-256");

        private String mName;

        DigestAlgorithm(String str) {
            this.mName = str;
        }

        public String getName() {
            return this.mName;
        }
    }

    /* renamed from: a */
    public static byte[] m67351a(byte[] bArr, DigestAlgorithm digestAlgorithm) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(digestAlgorithm.getName());
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            return new byte[0];
        }
    }

    /* renamed from: b */
    public static String[] m67352b(Context context, String str, DigestAlgorithm digestAlgorithm) {
        if (context != null) {
            try {
                if (context.getPackageManager() != null) {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
                    String[] strArr = new String[signatureArr.length];
                    int length = signatureArr.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < length) {
                        strArr[i12] = m67358h(m67351a(signatureArr[i11].toByteArray(), digestAlgorithm));
                        i11++;
                        i12++;
                    }
                    return strArr;
                }
            } catch (Exception unused) {
                return new String[0];
            }
        }
        return new String[0];
    }

    /* renamed from: c */
    public static Intent m67353c(String str) {
        Intent intent = new Intent("ru.mail.auth.mailru-auth-android.OAUTH_LOGIN_V1");
        Bundle bundle = new Bundle();
        MailRuAuthSdk.m67335b().m67339d().writeToBundle(bundle);
        intent.putExtras(bundle);
        intent.putExtra("ru.mail.auth.mailru-auth-android.EXTRA_LOGIN", str);
        intent.setPackage("ru.mail.mailapp");
        return intent;
    }

    /* renamed from: d */
    public static boolean m67354d(Context context) {
        return m67355e(context, "ru.mail.mailapp") && m67356f(context, "ru.mail.auth.mailru-auth-android.OAUTH_LOGIN_V1") && m67357g(context);
    }

    /* renamed from: e */
    public static boolean m67355e(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m67356f(Context context, String str) {
        return context.getPackageManager().queryIntentActivities(new Intent(str), 65536).size() > 0;
    }

    /* renamed from: g */
    public static boolean m67357g(Context context) {
        boolean zEquals = false;
        for (String str : m67352b(context, "ru.mail.mailapp", DigestAlgorithm.SHA256)) {
            zEquals = TextUtils.equals(str, "FD6FC8C7D83723725A81C1AE81E9965E0E91A632855D708C774EDD8879DDE0B1");
        }
        return zEquals;
    }

    /* renamed from: h */
    public static String m67358h(byte[] bArr) {
        return String.format("%0" + (bArr.length << 1) + "X", new BigInteger(1, bArr));
    }
}
