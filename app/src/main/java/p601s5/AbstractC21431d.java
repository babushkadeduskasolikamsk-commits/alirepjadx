package p601s5;

import anet.channel.util.ALog;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: s5.d */
/* loaded from: classes3.dex */
public abstract class AbstractC21431d {
    /* renamed from: a */
    public static byte[] m68801a(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            return mac.doFinal(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m68802b(byte[] bArr, byte[] bArr2) {
        try {
            return AbstractC21441n.m68853b(m68801a(bArr, bArr2));
        } catch (Throwable th2) {
            ALog.m14359e("awcn.HMacUtil", "hmacSha1Hex", null, IWaStat.KEY_VERIFY_RESULT, "", th2);
            return "";
        }
    }
}
