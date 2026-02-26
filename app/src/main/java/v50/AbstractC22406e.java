package v50;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.C12620g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import r50.C20665a;

/* renamed from: v50.e */
/* loaded from: classes5.dex */
public abstract class AbstractC22406e {

    /* renamed from: a */
    public static final int[][] f66577a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    public static final int[][] f66578b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    public static final int[][] f66579c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, -1, -1}, new int[]{6, 34, 62, 90, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM, -1, -1}, new int[]{6, 26, 50, 74, 98, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE, -1}, new int[]{6, 30, 54, 78, 102, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR, -1}, new int[]{6, 34, 60, 86, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, -1}, new int[]{6, 30, 58, 86, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, 142, -1}, new int[]{6, 34, 62, 90, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM, 146, -1}, new int[]{6, 30, 54, 78, 102, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR, 158}, new int[]{6, 32, 58, 84, 110, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, 162}, new int[]{6, 26, 54, 82, 110, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, 166}, new int[]{6, 30, 58, 86, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, 142, 170}};

    /* renamed from: d */
    public static final int[][] f66580d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: a */
    public static void m71439a(C20665a c20665a, ErrorCorrectionLevel errorCorrectionLevel, C12620g c12620g, int i11, C22403b c22403b) {
        m71441c(c22403b);
        m71442d(c12620g, c22403b);
        m71450l(errorCorrectionLevel, i11, c22403b);
        m71457s(c12620g, c22403b);
        m71444f(c20665a, i11, c22403b);
    }

    /* renamed from: b */
    public static int m71440b(int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM71452n = m71452n(i12);
        int iM71452n2 = i11 << (iM71452n - 1);
        while (m71452n(iM71452n2) >= iM71452n) {
            iM71452n2 ^= i12 << (m71452n(iM71452n2) - iM71452n);
        }
        return iM71452n2;
    }

    /* renamed from: c */
    public static void m71441c(C22403b c22403b) {
        c22403b.m71402a((byte) -1);
    }

    /* renamed from: d */
    public static void m71442d(C12620g c12620g, C22403b c22403b) throws WriterException {
        m71448j(c22403b);
        m71443e(c22403b);
        m71456r(c12620g, c22403b);
        m71449k(c22403b);
    }

    /* renamed from: e */
    public static void m71443e(C22403b c22403b) throws WriterException {
        if (c22403b.m71403b(8, c22403b.m71405d() - 8) == 0) {
            throw new WriterException();
        }
        c22403b.m71407f(8, c22403b.m71405d() - 8, 1);
    }

    /* renamed from: f */
    public static void m71444f(C20665a c20665a, int i11, C22403b c22403b) throws WriterException {
        boolean zM66120h;
        int iM71406e = c22403b.m71406e() - 1;
        int iM71405d = c22403b.m71405d() - 1;
        int i12 = 0;
        int i13 = -1;
        while (iM71406e > 0) {
            if (iM71406e == 6) {
                iM71406e--;
            }
            while (iM71405d >= 0 && iM71405d < c22403b.m71405d()) {
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = iM71406e - i14;
                    if (m71453o(c22403b.m71403b(i15, iM71405d))) {
                        if (i12 < c20665a.m66121j()) {
                            zM66120h = c20665a.m66120h(i12);
                            i12++;
                        } else {
                            zM66120h = false;
                        }
                        if (i11 != -1 && AbstractC22405d.m71436f(i11, i15, iM71405d)) {
                            zM66120h = !zM66120h;
                        }
                        c22403b.m71408g(i15, iM71405d, zM66120h);
                    }
                }
                iM71405d += i13;
            }
            i13 = -i13;
            iM71405d += i13;
            iM71406e -= 2;
        }
        if (i12 == c20665a.m66121j()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i12 + '/' + c20665a.m66121j());
    }

    /* renamed from: g */
    public static void m71445g(int i11, int i12, C22403b c22403b) throws WriterException {
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = i11 + i13;
            if (!m71453o(c22403b.m71403b(i14, i12))) {
                throw new WriterException();
            }
            c22403b.m71407f(i14, i12, 0);
        }
    }

    /* renamed from: h */
    public static void m71446h(int i11, int i12, C22403b c22403b) {
        for (int i13 = 0; i13 < 5; i13++) {
            int[] iArr = f66578b[i13];
            for (int i14 = 0; i14 < 5; i14++) {
                c22403b.m71407f(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    /* renamed from: i */
    public static void m71447i(int i11, int i12, C22403b c22403b) {
        for (int i13 = 0; i13 < 7; i13++) {
            int[] iArr = f66577a[i13];
            for (int i14 = 0; i14 < 7; i14++) {
                c22403b.m71407f(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    /* renamed from: j */
    public static void m71448j(C22403b c22403b) throws WriterException {
        int length = f66577a[0].length;
        m71447i(0, 0, c22403b);
        m71447i(c22403b.m71406e() - length, 0, c22403b);
        m71447i(0, c22403b.m71406e() - length, c22403b);
        m71445g(0, 7, c22403b);
        m71445g(c22403b.m71406e() - 8, 7, c22403b);
        m71445g(0, c22403b.m71406e() - 8, c22403b);
        m71451m(7, 0, c22403b);
        m71451m(c22403b.m71405d() - 8, 0, c22403b);
        m71451m(7, c22403b.m71405d() - 7, c22403b);
    }

    /* renamed from: k */
    public static void m71449k(C22403b c22403b) {
        int i11 = 8;
        while (i11 < c22403b.m71406e() - 8) {
            int i12 = i11 + 1;
            int i13 = i12 % 2;
            if (m71453o(c22403b.m71403b(i11, 6))) {
                c22403b.m71407f(i11, 6, i13);
            }
            if (m71453o(c22403b.m71403b(6, i11))) {
                c22403b.m71407f(6, i11, i13);
            }
            i11 = i12;
        }
    }

    /* renamed from: l */
    public static void m71450l(ErrorCorrectionLevel errorCorrectionLevel, int i11, C22403b c22403b) throws WriterException {
        C20665a c20665a = new C20665a();
        m71454p(errorCorrectionLevel, i11, c20665a);
        for (int i12 = 0; i12 < c20665a.m66121j(); i12++) {
            boolean zM66120h = c20665a.m66120h((c20665a.m66121j() - 1) - i12);
            int[] iArr = f66580d[i12];
            c22403b.m71408g(iArr[0], iArr[1], zM66120h);
            if (i12 < 8) {
                c22403b.m71408g((c22403b.m71406e() - i12) - 1, 8, zM66120h);
            } else {
                c22403b.m71408g(8, (c22403b.m71405d() - 7) + (i12 - 8), zM66120h);
            }
        }
    }

    /* renamed from: m */
    public static void m71451m(int i11, int i12, C22403b c22403b) throws WriterException {
        for (int i13 = 0; i13 < 7; i13++) {
            int i14 = i12 + i13;
            if (!m71453o(c22403b.m71403b(i11, i14))) {
                throw new WriterException();
            }
            c22403b.m71407f(i11, i14, 0);
        }
    }

    /* renamed from: n */
    public static int m71452n(int i11) {
        return 32 - Integer.numberOfLeadingZeros(i11);
    }

    /* renamed from: o */
    public static boolean m71453o(int i11) {
        return i11 == -1;
    }

    /* renamed from: p */
    public static void m71454p(ErrorCorrectionLevel errorCorrectionLevel, int i11, C20665a c20665a) throws WriterException {
        if (!C22407f.m71458b(i11)) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i11;
        c20665a.m66117d(bits, 5);
        c20665a.m66117d(m71440b(bits, 1335), 10);
        C20665a c20665a2 = new C20665a();
        c20665a2.m66117d(21522, 15);
        c20665a.m66124o(c20665a2);
        if (c20665a.m66121j() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c20665a.m66121j());
    }

    /* renamed from: q */
    public static void m71455q(C12620g c12620g, C20665a c20665a) throws WriterException {
        c20665a.m66117d(c12620g.m45785j(), 6);
        c20665a.m66117d(m71440b(c12620g.m45785j(), 7973), 12);
        if (c20665a.m66121j() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c20665a.m66121j());
    }

    /* renamed from: r */
    public static void m71456r(C12620g c12620g, C22403b c22403b) {
        if (c12620g.m45785j() < 2) {
            return;
        }
        int[] iArr = f66579c[c12620g.m45785j() - 1];
        for (int i11 : iArr) {
            if (i11 >= 0) {
                for (int i12 : iArr) {
                    if (i12 >= 0 && m71453o(c22403b.m71403b(i12, i11))) {
                        m71446h(i12 - 2, i11 - 2, c22403b);
                    }
                }
            }
        }
    }

    /* renamed from: s */
    public static void m71457s(C12620g c12620g, C22403b c22403b) throws WriterException {
        if (c12620g.m45785j() < 7) {
            return;
        }
        C20665a c20665a = new C20665a();
        m71455q(c12620g, c20665a);
        int i11 = 17;
        for (int i12 = 0; i12 < 6; i12++) {
            for (int i13 = 0; i13 < 3; i13++) {
                boolean zM66120h = c20665a.m66120h(i11);
                i11--;
                c22403b.m71408g(i12, (c22403b.m71405d() - 11) + i13, zM66120h);
                c22403b.m71408g((c22403b.m71405d() - 11) + i13, i12, zM66120h);
            }
        }
    }
}
