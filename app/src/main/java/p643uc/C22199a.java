package p643uc;

import com.alibaba.p065ut.abtest.pipeline.encoder.HmacAlgorithms;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p551rc.AbstractC20734j;

/* renamed from: uc.a */
/* loaded from: classes4.dex */
public final class C22199a {

    /* renamed from: a */
    public final Mac f65842a;

    public C22199a(Mac mac) {
        this.f65842a = mac;
    }

    /* renamed from: a */
    public static Mac m70723a(String str, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        if (bArr == null) {
            throw new IllegalArgumentException("Null key");
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, str);
            Mac mac = Mac.getInstance(str);
            mac.init(secretKeySpec);
            return mac;
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11);
        } catch (NoSuchAlgorithmException e12) {
            throw new IllegalArgumentException(e12);
        }
    }

    /* renamed from: d */
    public static String m70724d(String str, String str2) {
        return new C22199a(HmacAlgorithms.HMAC_MD5, str).m70726c(str2);
    }

    /* renamed from: b */
    public byte[] m70725b(String str) {
        return this.f65842a.doFinal(AbstractC20734j.m66397f(str));
    }

    /* renamed from: c */
    public String m70726c(String str) {
        return AbstractC20734j.m66392a(m70725b(str));
    }

    public C22199a(String str, byte[] bArr) {
        this(m70723a(str, bArr));
    }

    public C22199a(HmacAlgorithms hmacAlgorithms, String str) {
        this(hmacAlgorithms.getName(), AbstractC20734j.m66397f(str));
    }
}
