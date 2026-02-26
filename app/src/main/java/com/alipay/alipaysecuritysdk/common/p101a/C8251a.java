package com.alipay.alipaysecuritysdk.common.p101a;

import com.alipay.alipaysecuritysdk.common.p102b.C8252a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.alipay.alipaysecuritysdk.common.a.a */
/* loaded from: classes.dex */
public final class C8251a {
    /* renamed from: a */
    public static String m31022a() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 58; i11 += 4) {
            sb2.append("idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#".charAt(i11));
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m31026b(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDoFinal;
        if (!C8267e.m31132c(str) && !C8267e.m31132c(str2)) {
            try {
                PBEKeySpec pBEKeySpecM31025a = m31025a(str);
                int length = str2.length() / 2;
                byte[] bArr = new byte[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int i12 = i11 * 2;
                    bArr[i11] = Integer.valueOf(str2.substring(i12, i12 + 2), 16).byteValue();
                }
                byte[] bArrM31027b = m31027b();
                if (length <= 16) {
                    bArrDoFinal = null;
                } else {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(pBEKeySpecM31025a.getPassword(), Arrays.copyOf(bArr, 16), 10, 128)).getEncoded(), "AES");
                    Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
                    cipher.init(2, secretKeySpec, new IvParameterSpec(bArrM31027b));
                    bArrDoFinal = cipher.doFinal(bArr, 16, length - 16);
                }
                if (bArrDoFinal == null) {
                    C8256b.m31040b("SEC_SDK-tool", "decrypt data failed, return data is null");
                    return null;
                }
                String str3 = new String(bArrDoFinal);
                if (C8267e.m31131b(str3)) {
                    return str3;
                }
            } catch (Exception e11) {
                C8256b.m31038a("SEC_SDK-tool", "Decrypt by new method ", e11);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m31023a(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException, ShortBufferException {
        if (!C8267e.m31132c(str) && !C8267e.m31132c(str2)) {
            try {
                PBEKeySpec pBEKeySpecM31025a = m31025a(str);
                byte[] bytes = str2.getBytes();
                byte[] bArrM31027b = m31027b();
                SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(pBEKeySpecM31025a).getEncoded(), "AES");
                Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
                cipher.init(1, secretKeySpec, new IvParameterSpec(bArrM31027b));
                byte[] salt = pBEKeySpecM31025a.getSalt();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(salt.length + cipher.getOutputSize(bytes.length));
                byteBufferAllocate.put(salt);
                cipher.doFinal(ByteBuffer.wrap(bytes), byteBufferAllocate);
                return m31024a(byteBufferAllocate.array());
            } catch (Exception e11) {
                C8256b.m31038a("SEC_SDK-tool", "Encrypt by new method ", e11);
            }
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m31027b() {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < 48; i11 += 2) {
                sb2.append("AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0".charAt(i11));
            }
            return C8252a.m31028a(sb2.toString());
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return null;
        }
    }

    /* renamed from: a */
    private static PBEKeySpec m31025a(String str) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = Class.forName(new String(C8252a.m31028a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object objNewInstance = cls.newInstance();
        byte[] bArr = new byte[16];
        Method method = cls.getMethod("nextBytes", bArr.getClass());
        method.setAccessible(true);
        method.invoke(objNewInstance, bArr);
        return new PBEKeySpec(str.toCharArray(), bArr, 10, 128);
    }

    /* renamed from: a */
    private static String m31024a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b11 : bArr) {
            stringBuffer.append("0123456789ABCDEF".charAt((b11 >> 4) & 15));
            stringBuffer.append("0123456789ABCDEF".charAt(b11 & 15));
        }
        return stringBuffer.toString();
    }
}
