package com.alipay.alipaysecuritysdk.common.collector;

import android.content.Context;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import kotlin.KotlinVersion;

/* loaded from: classes4.dex */
public class DeviceInfo2 {
    public static byte[] getApkKeyHashBytes(Context context, String str) throws NoSuchAlgorithmException, CertificateEncodingException {
        byte[] encoded = CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray())).getEncoded();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(encoded);
        return messageDigest.digest();
    }

    public static byte[] getHeader(Context context, int i11) {
        try {
            byte[] apkKeyHashBytes = getApkKeyHashBytes(context, context.getPackageName());
            byte[] bytes = context.getPackageName().getBytes();
            int length = apkKeyHashBytes.length;
            int length2 = bytes.length;
            int i12 = length + 12;
            int i13 = i12 + length2;
            byte[] bArr = new byte[i13 + 4];
            System.arraycopy(toBytes(1), 0, bArr, 0, 4);
            System.arraycopy(toBytes(length), 0, bArr, 4, 4);
            System.arraycopy(apkKeyHashBytes, 0, bArr, 8, length);
            System.arraycopy(toBytes(length2), 0, bArr, length + 8, 4);
            System.arraycopy(bytes, 0, bArr, i12, length2);
            System.arraycopy(toBytes(i11), 0, bArr, i13, 4);
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] toBytes(int i11) {
        byte[] bArr = new byte[4];
        write(i11, bArr, 0);
        return bArr;
    }

    public static void write(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) (i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 1] = (byte) ((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 2] = (byte) ((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
        bArr[i12 + 3] = (byte) ((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
    }
}
