package p315j$.util;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class StringJoiner {

    /* renamed from: a */
    public final String f49749a;

    /* renamed from: b */
    public final String f49750b;

    /* renamed from: c */
    public final String f49751c;

    /* renamed from: d */
    public String[] f49752d;

    /* renamed from: e */
    public int f49753e;

    /* renamed from: f */
    public int f49754f;

    public StringJoiner(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        Objects.requireNonNull(charSequence2, "The prefix must not be null");
        Objects.requireNonNull(charSequence, "The delimiter must not be null");
        Objects.requireNonNull(charSequence3, "The suffix must not be null");
        this.f49749a = charSequence2.toString();
        this.f49750b = charSequence.toString();
        this.f49751c = charSequence3.toString();
    }

    /* renamed from: a */
    public static int m56282a(String str, char[] cArr, int i11) {
        int length = str.length();
        str.getChars(0, length, cArr, i11);
        return length;
    }

    public final String toString() {
        String[] strArr;
        String[] strArr2 = this.f49752d;
        int i11 = this.f49753e;
        String str = this.f49749a;
        int length = str.length();
        String str2 = this.f49751c;
        int length2 = str2.length() + length;
        String str3 = this.f49750b;
        if (length2 != 0) {
            char[] cArr = new char[this.f49754f + length2];
            int iM56282a = m56282a(str, cArr, 0);
            if (i11 > 0) {
                iM56282a = m56282a(strArr2[0], cArr, iM56282a) + iM56282a;
                for (int i12 = 1; i12 < i11; i12++) {
                    int iM56282a2 = m56282a(str3, cArr, iM56282a) + iM56282a;
                    iM56282a = m56282a(strArr2[i12], cArr, iM56282a2) + iM56282a2;
                }
            }
            m56282a(str2, cArr, iM56282a);
            return new String(cArr);
        }
        if (this.f49753e > 1) {
            char[] cArr2 = new char[this.f49754f];
            int iM56282a3 = m56282a(this.f49752d[0], cArr2, 0);
            int i13 = 1;
            do {
                int iM56282a4 = m56282a(str3, cArr2, iM56282a3) + iM56282a3;
                iM56282a3 = m56282a(this.f49752d[i13], cArr2, iM56282a4) + iM56282a4;
                strArr = this.f49752d;
                strArr[i13] = null;
                i13++;
            } while (i13 < this.f49753e);
            this.f49753e = 1;
            strArr[0] = new String(cArr2);
        }
        return i11 == 0 ? "" : strArr2[0];
    }

    public StringJoiner add(CharSequence charSequence) {
        String strValueOf = String.valueOf(charSequence);
        String[] strArr = this.f49752d;
        if (strArr == null) {
            this.f49752d = new String[8];
        } else {
            int i11 = this.f49753e;
            if (i11 == strArr.length) {
                this.f49752d = (String[]) Arrays.copyOf(strArr, i11 * 2);
            }
            this.f49754f = this.f49750b.length() + this.f49754f;
        }
        this.f49754f = strValueOf.length() + this.f49754f;
        String[] strArr2 = this.f49752d;
        int i12 = this.f49753e;
        this.f49753e = i12 + 1;
        strArr2[i12] = strValueOf;
        return this;
    }
}
