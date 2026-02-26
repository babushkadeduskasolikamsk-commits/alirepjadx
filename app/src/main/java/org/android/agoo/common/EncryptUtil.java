package org.android.agoo.common;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public final class EncryptUtil {
    private static final String ALGORITHM_AES = "AES/CBC/PKCS5Padding";

    /* renamed from: iv */
    private static byte[] f58597iv = {82, 22, 50, 44, -16, 124, -40, -114, -87, -40, 37, 23, -56, 23, -33, 75};
    private static ThreadLocal<Cipher> cipherThreadLocal = new ThreadLocal<>();
    private static final AlgorithmParameterSpec algorithmParameterSpec = new IvParameterSpec(f58597iv);

    public static final byte[] aesDecrypt(byte[] bArr, SecretKeySpec secretKeySpec, byte[] bArr2) throws IllegalArgumentException {
        try {
            return initCipher(secretKeySpec, bArr2, 2).doFinal(bArr);
        } catch (BadPaddingException e11) {
            throw new IllegalArgumentException("AES decrypt error:" + e11.getMessage(), e11);
        } catch (IllegalBlockSizeException e12) {
            throw new IllegalArgumentException("AES decrypt error:" + e12.getMessage(), e12);
        }
    }

    private static final Cipher getCipher() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher = cipherThreadLocal.get();
        if (cipher != null) {
            return cipher;
        }
        try {
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipherThreadLocal.set(cipher2);
            return cipher2;
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException("get Chipher error:" + e11.getMessage(), e11);
        } catch (NoSuchPaddingException e12) {
            throw new RuntimeException("get Chipher error:" + e12.getMessage(), e12);
        }
    }

    public static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i11 = 0; i11 < length; i11 += 2) {
            bArr[i11 / 2] = (byte) ((Character.digit(str.charAt(i11), 16) << 4) + Character.digit(str.charAt(i11 + 1), 16));
        }
        return bArr;
    }

    public static byte[] hmacSha1(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA1");
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            return mac.doFinal(bArr2);
        } catch (Throwable th2) {
            throw new RuntimeException("HmacSHA1 Throwable", th2);
        }
    }

    private static final Cipher initCipher(SecretKeySpec secretKeySpec, byte[] bArr, int i11) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = getCipher();
        try {
            cipher.init(i11, secretKeySpec, new IvParameterSpec(bArr));
            return cipher;
        } catch (IllegalArgumentException e11) {
            throw new RuntimeException("init Chipher error:" + e11.getMessage(), e11);
        } catch (InvalidAlgorithmParameterException e12) {
            throw new RuntimeException("init Chipher error:" + e12.getMessage(), e12);
        } catch (InvalidKeyException e13) {
            throw new RuntimeException("init Chipher error:" + e13.getMessage(), e13);
        }
    }

    public static final byte[] md5(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th2) {
            throw new RuntimeException("md5 value Throwable", th2);
        }
    }
}
