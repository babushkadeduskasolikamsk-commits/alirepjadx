package p451o7;

import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.AbstractC8190i;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import ru.C20873a;

/* renamed from: o7.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19583a {

    /* renamed from: a */
    public static String f57491a = "0129130405060718";

    /* renamed from: a */
    public static String m62599a(String str, String str2, String str3, String str4) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (str2 == null) {
            AbstractC8190i.m30867e("AESTool", "decrypt key is null", new Object[0]);
            return null;
        }
        if (str2.length() != 16) {
            AbstractC8190i.m30867e("AESTool", "decrypt Key lenth is not 16byt", new Object[0]);
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(str4), "AES");
        Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
        cipher.init(2, secretKeySpec, new IvParameterSpec(str3.getBytes()));
        new C20873a();
        return new String(cipher.doFinal(C20873a.m66768a(str)));
    }

    /* renamed from: b */
    public static String m62600b(String str, String str2) {
        return m62599a(str, str2, f57491a, Constants.ENCODING);
    }

    /* renamed from: c */
    public static String m62601c(String str, String str2) {
        return m62602d(str, str2, f57491a, Constants.ENCODING);
    }

    /* renamed from: d */
    public static String m62602d(String str, String str2, String str3, String str4) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (str2 == null) {
            AbstractC8190i.m30867e("AESTool", "encrypt key is null", new Object[0]);
            return null;
        }
        if (str2.length() != 16) {
            AbstractC8190i.m30867e("AESTool", "encrypt Key lenth is not 16byt", new Object[0]);
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(str4), "AES");
        Cipher cipher = Cipher.getInstance(AESEncrypter.DEFAULT_ALGORITHM);
        cipher.init(1, secretKeySpec, new IvParameterSpec(str3.getBytes()));
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes());
        new C20873a();
        return C20873a.m66769b(bArrDoFinal);
    }
}
