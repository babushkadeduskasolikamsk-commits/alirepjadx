package fusion.biz.common;

import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt;

/* renamed from: fusion.biz.common.e */
/* loaded from: classes4.dex */
public abstract class AbstractC14559e {
    /* renamed from: b */
    public static final int m51127b(char c11) {
        if ('0' <= c11 && c11 < ':') {
            return c11 - '0';
        }
        if ('A' <= c11 && c11 < 'G') {
            return c11 - '7';
        }
        if ('a' > c11 || c11 >= 'g') {
            return -1;
        }
        return c11 - 'W';
    }

    /* renamed from: c */
    public static final String m51128c(CharSequence charSequence, int i11, boolean z11) {
        StringBuilder sb2 = new StringBuilder(charSequence.length() > 255 ? charSequence.length() / 3 : charSequence.length());
        if (i11 > 0) {
            sb2.append(charSequence, 0, i11);
        }
        byte[] bArr = null;
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            if (z11 && cCharAt == '+') {
                sb2.append(' ');
            } else if (cCharAt == '%') {
                if (bArr == null) {
                    bArr = new byte[(charSequence.length() - i11) / 3];
                }
                int i12 = 0;
                while (i11 < charSequence.length() && charSequence.charAt(i11) == '%') {
                    int iM51127b = m51127b(charSequence.charAt(i11 + 1));
                    int i13 = i11 + 2;
                    int iM51127b2 = m51127b(charSequence.charAt(i13));
                    if (iM51127b == -1 || iM51127b2 == -1 || i13 >= charSequence.length()) {
                        return null;
                    }
                    bArr[i12] = (byte) ((iM51127b * 16) + iM51127b2);
                    i11 += 3;
                    i12++;
                }
                sb2.append(StringsKt.decodeToString(ArraysKt.copyOfRange(bArr, 0, i12)));
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        return sb2.toString();
    }
}
