package cc0;

import com.taobao.orange.OConstant;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.UByte;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: cc0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3654a {
    /* renamed from: a */
    public static String m15847a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: b */
    public static String m15848b(String str) throws NoSuchAlgorithmException {
        if (AbstractC23171c.m73456c(str)) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(OConstant.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                StringBuilder sb3 = new StringBuilder(Integer.toHexString(b11 & UByte.MAX_VALUE));
                while (sb3.length() < 2) {
                    sb3.insert(0, "0");
                }
                sb2.append((CharSequence) sb3);
            }
            return sb2.toString();
        } catch (Exception e11) {
            TBSdkLog.m61549g("mtopsdk.SecurityUtils", "[getMd5] compute md5 value failed for source str=" + str, e11);
            return null;
        }
    }
}
