package e30;

import com.google.crypto.tink.internal.TinkBugException;
import java.security.SecureRandom;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import l30.C18849a;

/* renamed from: e30.p */
/* loaded from: classes.dex */
public abstract class AbstractC14140p {
    /* renamed from: a */
    public static Integer m50059a() {
        return AbstractC14125a.m49999a();
    }

    /* renamed from: b */
    public static int m50060b() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i11 = 0;
        while (i11 == 0) {
            secureRandom.nextBytes(bArr);
            i11 = ((bArr[0] & ByteCompanionObject.MAX_VALUE) << 24) | ((bArr[1] & UByte.MAX_VALUE) << 16) | ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[3] & UByte.MAX_VALUE);
        }
        return i11;
    }

    /* renamed from: c */
    public static final byte m50061c(char c11) {
        if (c11 >= '!' && c11 <= '~') {
            return (byte) c11;
        }
        throw new TinkBugException("Not a printable ASCII character: " + c11);
    }

    /* renamed from: d */
    public static final C18849a m50062d(String str) {
        byte[] bArr = new byte[str.length()];
        for (int i11 = 0; i11 < str.length(); i11++) {
            bArr[i11] = m50061c(str.charAt(i11));
        }
        return C18849a.m60574a(bArr);
    }
}
