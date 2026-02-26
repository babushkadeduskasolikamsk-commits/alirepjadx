package p235g0;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* renamed from: g0.i */
/* loaded from: classes3.dex */
public abstract class AbstractC14668i {
    /* renamed from: a */
    public static String m51714a(String str, Key key) {
        return new String(m51715b(Base64.decode(str, 0), key));
    }

    /* renamed from: b */
    public static byte[] m51715b(byte[] bArr, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, key);
        return cipher.doFinal(bArr);
    }

    /* renamed from: c */
    public static PublicKey m51716c(String str) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }
}
