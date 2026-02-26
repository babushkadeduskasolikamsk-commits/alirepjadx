package p235g0;

import kotlin.UByte;

/* renamed from: g0.f */
/* loaded from: classes3.dex */
public abstract class AbstractC14665f {
    /* renamed from: a */
    public static String m51696a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(128);
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & UByte.MAX_VALUE);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }
}
