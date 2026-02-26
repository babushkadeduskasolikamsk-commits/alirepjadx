package k30;

import java.security.SecureRandom;

/* renamed from: k30.p */
/* loaded from: classes.dex */
public abstract class AbstractC17670p {

    /* renamed from: a */
    public static final ThreadLocal f52488a = new a();

    /* renamed from: k30.p$a */
    public class a extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecureRandom initialValue() {
            return AbstractC17670p.m57573b();
        }
    }

    /* renamed from: b */
    public static SecureRandom m57573b() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }

    /* renamed from: c */
    public static byte[] m57574c(int i11) {
        byte[] bArr = new byte[i11];
        ((SecureRandom) f52488a.get()).nextBytes(bArr);
        return bArr;
    }
}
