package w00;

import android.util.Base64;
import java.security.SecureRandom;

/* renamed from: w00.c */
/* loaded from: classes5.dex */
public abstract class AbstractC22612c {

    /* renamed from: a */
    public static final SecureRandom f67235a = new SecureRandom();

    /* renamed from: a */
    public static String m72009a() {
        byte[] bArr = new byte[16];
        f67235a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
