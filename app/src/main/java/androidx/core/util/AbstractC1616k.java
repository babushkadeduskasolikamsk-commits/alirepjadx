package androidx.core.util;

import java.io.PrintWriter;

/* renamed from: androidx.core.util.k */
/* loaded from: classes3.dex */
public abstract class AbstractC1616k {

    /* renamed from: a */
    public static final Object f6280a = new Object();

    /* renamed from: b */
    public static char[] f6281b = new char[24];

    /* renamed from: a */
    public static int m7173a(int i11, int i12, boolean z11, int i13) {
        if (i11 > 99 || (z11 && i13 >= 3)) {
            return i12 + 3;
        }
        if (i11 > 9 || (z11 && i13 >= 2)) {
            return i12 + 2;
        }
        if (z11 || i11 > 0) {
            return i12 + 1;
        }
        return 0;
    }

    /* renamed from: b */
    public static void m7174b(long j11, long j12, PrintWriter printWriter) {
        if (j11 == 0) {
            printWriter.print("--");
        } else {
            m7176d(j11 - j12, printWriter, 0);
        }
    }

    /* renamed from: c */
    public static void m7175c(long j11, PrintWriter printWriter) {
        m7176d(j11, printWriter, 0);
    }

    /* renamed from: d */
    public static void m7176d(long j11, PrintWriter printWriter, int i11) {
        synchronized (f6280a) {
            printWriter.print(new String(f6281b, 0, m7177e(j11, i11)));
        }
    }

    /* renamed from: e */
    public static int m7177e(long j11, int i11) {
        char c11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j12 = j11;
        if (f6281b.length < i11) {
            f6281b = new char[i11];
        }
        char[] cArr = f6281b;
        if (j12 == 0) {
            int i16 = i11 - 1;
            while (i16 > 0) {
                cArr[0] = ' ';
            }
            cArr[0] = '0';
            return 1;
        }
        if (j12 > 0) {
            c11 = '+';
        } else {
            j12 = -j12;
            c11 = '-';
        }
        int i17 = (int) (j12 % 1000);
        int iFloor = (int) Math.floor(j12 / 1000);
        if (iFloor > 86400) {
            i12 = iFloor / 86400;
            iFloor -= 86400 * i12;
        } else {
            i12 = 0;
        }
        if (iFloor > 3600) {
            i13 = iFloor / 3600;
            iFloor -= i13 * 3600;
        } else {
            i13 = 0;
        }
        if (iFloor > 60) {
            int i18 = iFloor / 60;
            iFloor -= i18 * 60;
            i14 = i18;
        } else {
            i14 = 0;
        }
        if (i11 != 0) {
            int iM7173a = m7173a(i12, 1, false, 0);
            int iM7173a2 = iM7173a + m7173a(i13, 1, iM7173a > 0, 2);
            int iM7173a3 = iM7173a2 + m7173a(i14, 1, iM7173a2 > 0, 2);
            int iM7173a4 = iM7173a3 + m7173a(iFloor, 1, iM7173a3 > 0, 2);
            i15 = 0;
            for (int iM7173a5 = iM7173a4 + m7173a(i17, 2, true, iM7173a4 > 0 ? 3 : 0) + 1; iM7173a5 < i11; iM7173a5++) {
                cArr[i15] = ' ';
                i15++;
            }
        } else {
            i15 = 0;
        }
        cArr[i15] = c11;
        int i19 = i15 + 1;
        boolean z11 = i11 != 0;
        int iM7178f = m7178f(cArr, i12, 'd', i19, false, 0);
        int iM7178f2 = m7178f(cArr, i13, 'h', iM7178f, iM7178f != i19, z11 ? 2 : 0);
        int iM7178f3 = m7178f(cArr, i14, 'm', iM7178f2, iM7178f2 != i19, z11 ? 2 : 0);
        int iM7178f4 = m7178f(cArr, iFloor, 's', iM7178f3, iM7178f3 != i19, z11 ? 2 : 0);
        int iM7178f5 = m7178f(cArr, i17, 'm', iM7178f4, true, (!z11 || iM7178f4 == i19) ? 0 : 3);
        cArr[iM7178f5] = 's';
        return iM7178f5 + 1;
    }

    /* renamed from: f */
    public static int m7178f(char[] cArr, int i11, char c11, int i12, boolean z11, int i13) {
        int i14;
        if (!z11 && i11 <= 0) {
            return i12;
        }
        if ((!z11 || i13 < 3) && i11 <= 99) {
            i14 = i12;
        } else {
            int i15 = i11 / 100;
            cArr[i12] = (char) (i15 + 48);
            i14 = i12 + 1;
            i11 -= i15 * 100;
        }
        if ((z11 && i13 >= 2) || i11 > 9 || i12 != i14) {
            int i16 = i11 / 10;
            cArr[i14] = (char) (i16 + 48);
            i14++;
            i11 -= i16 * 10;
        }
        cArr[i14] = (char) (i11 + 48);
        cArr[i14 + 1] = c11;
        return i14 + 2;
    }
}
