package com.alipay.alipaysecuritysdk.common.p102b;

import com.adjust.sdk.Constants;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.alipay.alipaysecuritysdk.common.b.b */
/* loaded from: classes.dex */
public final class C8253b {
    /* renamed from: a */
    public static String m31029a(String str) {
        try {
            return m31030a(str.getBytes(Constants.ENCODING));
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return null;
        }
    }

    /* renamed from: b */
    public static String m31031b(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 16; i11++) {
                        sb2.append(String.format("%02x", Byte.valueOf(bArrDigest[i11])));
                    }
                    return sb2.toString();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m31030a(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr != null && bArr.length != 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                messageDigest.update(bArr);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder();
                for (byte b11 : bArrDigest) {
                    sb2.append(String.format("%02x", Byte.valueOf(b11)));
                }
                return sb2.toString();
            } catch (Exception e11) {
                C8256b.m31039a("SEC_SDK-tool", e11);
                return null;
            }
        }
        return "";
    }
}
