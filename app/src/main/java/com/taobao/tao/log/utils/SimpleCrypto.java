package com.taobao.tao.log.utils;

import com.adjust.sdk.Constants;
import com.taobao.android.tlog.protocol.utils.Base64;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes5.dex */
public class SimpleCrypto {
    public static String decrypt(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strSubstring = HashUtils.hash(str2, "MD5").substring(0, 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(strSubstring.getBytes(), "AES");
        try {
            Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
            cipher.init(2, secretKeySpec, new IvParameterSpec(strSubstring.getBytes()));
            return new String(cipher.doFinal(Base64.decode(str)), Constants.ENCODING);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String encrypt(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strSubstring = HashUtils.hash(str2, "MD5").substring(0, 16);
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(strSubstring.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
            cipher.init(1, secretKeySpec, new IvParameterSpec(strSubstring.getBytes()));
            return Base64.encodeBase64String(cipher.doFinal(str.toString().getBytes(Constants.ENCODING)));
        } catch (Exception unused) {
            return Base64.encodeBase64String("I'm wrong!".getBytes());
        }
    }
}
