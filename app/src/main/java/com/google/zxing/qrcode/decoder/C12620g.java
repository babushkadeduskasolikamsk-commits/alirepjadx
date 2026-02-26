package com.google.zxing.qrcode.decoder;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.zxing.FormatException;
import r50.C20666b;

/* renamed from: com.google.zxing.qrcode.decoder.g */
/* loaded from: classes5.dex */
public final class C12620g {

    /* renamed from: e */
    public static final int[] f37779e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};

    /* renamed from: f */
    public static final C12620g[] f37780f = m45776b();

    /* renamed from: a */
    public final int f37781a;

    /* renamed from: b */
    public final int[] f37782b;

    /* renamed from: c */
    public final b[] f37783c;

    /* renamed from: d */
    public final int f37784d;

    /* renamed from: com.google.zxing.qrcode.decoder.g$a */
    public static final class a {

        /* renamed from: a */
        public final int f37785a;

        /* renamed from: b */
        public final int f37786b;

        public a(int i11, int i12) {
            this.f37785a = i11;
            this.f37786b = i12;
        }

        /* renamed from: a */
        public int m45786a() {
            return this.f37785a;
        }

        /* renamed from: b */
        public int m45787b() {
            return this.f37786b;
        }
    }

    /* renamed from: com.google.zxing.qrcode.decoder.g$b */
    public static final class b {

        /* renamed from: a */
        public final int f37787a;

        /* renamed from: b */
        public final a[] f37788b;

        public b(int i11, a... aVarArr) {
            this.f37787a = i11;
            this.f37788b = aVarArr;
        }

        /* renamed from: a */
        public a[] m45788a() {
            return this.f37788b;
        }

        /* renamed from: b */
        public int m45789b() {
            return this.f37787a;
        }

        /* renamed from: c */
        public int m45790c() {
            int iM45786a = 0;
            for (a aVar : this.f37788b) {
                iM45786a += aVar.m45786a();
            }
            return iM45786a;
        }

        /* renamed from: d */
        public int m45791d() {
            return this.f37787a * m45790c();
        }
    }

    public C12620g(int i11, int[] iArr, b... bVarArr) {
        this.f37781a = i11;
        this.f37782b = iArr;
        this.f37783c = bVarArr;
        int iM45789b = bVarArr[0].m45789b();
        int iM45786a = 0;
        for (a aVar : bVarArr[0].m45788a()) {
            iM45786a += aVar.m45786a() * (aVar.m45787b() + iM45789b);
        }
        this.f37784d = iM45786a;
    }

    /* renamed from: b */
    public static C12620g[] m45776b() {
        return new C12620g[]{new C12620g(1, new int[0], new b(7, new a(1, 19)), new b(10, new a(1, 16)), new b(13, new a(1, 13)), new b(17, new a(1, 9))), new C12620g(2, new int[]{6, 18}, new b(10, new a(1, 34)), new b(16, new a(1, 28)), new b(22, new a(1, 22)), new b(28, new a(1, 16))), new C12620g(3, new int[]{6, 22}, new b(15, new a(1, 55)), new b(26, new a(1, 44)), new b(18, new a(2, 17)), new b(22, new a(2, 13))), new C12620g(4, new int[]{6, 26}, new b(20, new a(1, 80)), new b(18, new a(2, 32)), new b(26, new a(2, 24)), new b(16, new a(4, 9))), new C12620g(5, new int[]{6, 30}, new b(26, new a(1, 108)), new b(24, new a(2, 43)), new b(18, new a(2, 15), new a(2, 16)), new b(22, new a(2, 11), new a(2, 12))), new C12620g(6, new int[]{6, 34}, new b(18, new a(2, 68)), new b(16, new a(4, 27)), new b(24, new a(4, 19)), new b(28, new a(4, 15))), new C12620g(7, new int[]{6, 22, 38}, new b(20, new a(2, 78)), new b(18, new a(4, 31)), new b(18, new a(2, 14), new a(4, 15)), new b(26, new a(4, 13), new a(1, 14))), new C12620g(8, new int[]{6, 24, 42}, new b(24, new a(2, 97)), new b(22, new a(2, 38), new a(2, 39)), new b(22, new a(4, 18), new a(2, 19)), new b(26, new a(4, 14), new a(2, 15))), new C12620g(9, new int[]{6, 26, 46}, new b(30, new a(2, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT)), new b(22, new a(3, 36), new a(2, 37)), new b(20, new a(4, 16), new a(4, 17)), new b(24, new a(4, 12), new a(4, 13))), new C12620g(10, new int[]{6, 28, 50}, new b(18, new a(2, 68), new a(2, 69)), new b(26, new a(4, 43), new a(1, 44)), new b(24, new a(6, 19), new a(2, 20)), new b(28, new a(6, 15), new a(2, 16))), new C12620g(11, new int[]{6, 30, 54}, new b(20, new a(4, 81)), new b(30, new a(1, 50), new a(4, 51)), new b(28, new a(4, 22), new a(4, 23)), new b(24, new a(3, 12), new a(8, 13))), new C12620g(12, new int[]{6, 32, 58}, new b(24, new a(2, 92), new a(2, 93)), new b(22, new a(6, 36), new a(2, 37)), new b(26, new a(4, 20), new a(6, 21)), new b(28, new a(7, 14), new a(4, 15))), new C12620g(13, new int[]{6, 34, 62}, new b(26, new a(4, 107)), new b(22, new a(8, 37), new a(1, 38)), new b(24, new a(8, 20), new a(4, 21)), new b(22, new a(12, 11), new a(4, 12))), new C12620g(14, new int[]{6, 26, 46, 66}, new b(30, new a(3, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED), new a(1, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT)), new b(24, new a(4, 40), new a(5, 41)), new b(20, new a(11, 16), new a(5, 17)), new b(24, new a(11, 12), new a(5, 13))), new C12620g(15, new int[]{6, 26, 48, 70}, new b(22, new a(5, 87), new a(1, 88)), new b(24, new a(5, 41), new a(5, 42)), new b(30, new a(5, 24), new a(7, 25)), new b(24, new a(11, 12), new a(7, 13))), new C12620g(16, new int[]{6, 26, 50, 74}, new b(24, new a(5, 98), new a(1, 99)), new b(28, new a(7, 45), new a(3, 46)), new b(24, new a(15, 19), new a(2, 20)), new b(30, new a(3, 15), new a(13, 16))), new C12620g(17, new int[]{6, 30, 54, 78}, new b(28, new a(1, 107), new a(5, 108)), new b(28, new a(10, 46), new a(1, 47)), new b(28, new a(1, 22), new a(15, 23)), new b(28, new a(2, 14), new a(17, 15))), new C12620g(18, new int[]{6, 30, 56, 82}, new b(30, new a(5, 120), new a(1, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH)), new b(26, new a(9, 43), new a(4, 44)), new b(28, new a(17, 22), new a(1, 23)), new b(28, new a(2, 14), new a(19, 15))), new C12620g(19, new int[]{6, 30, 58, 86}, new b(28, new a(3, 113), new a(4, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED)), new b(26, new a(3, 44), new a(11, 45)), new b(26, new a(17, 21), new a(4, 22)), new b(26, new a(9, 13), new a(16, 14))), new C12620g(20, new int[]{6, 34, 62, 90}, new b(28, new a(3, 107), new a(5, 108)), new b(26, new a(3, 41), new a(13, 42)), new b(30, new a(15, 24), new a(5, 25)), new b(28, new a(15, 15), new a(10, 16))), new C12620g(21, new int[]{6, 28, 50, 72, 94}, new b(28, new a(4, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT), new a(4, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET)), new b(26, new a(17, 42)), new b(28, new a(17, 22), new a(6, 23)), new b(30, new a(19, 16), new a(6, 17))), new C12620g(22, new int[]{6, 26, 50, 74, 98}, new b(28, new a(2, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED), new a(7, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED)), new b(28, new a(17, 46)), new b(30, new a(7, 24), new a(16, 25)), new b(24, new a(34, 13))), new C12620g(23, new int[]{6, 30, 54, 78, 102}, new b(30, new a(4, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH), new a(5, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE)), new b(28, new a(4, 47), new a(14, 48)), new b(30, new a(11, 24), new a(14, 25)), new b(30, new a(16, 15), new a(14, 16))), new C12620g(24, new int[]{6, 28, 54, 80, 106}, new b(30, new a(6, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET), new a(4, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM)), new b(28, new a(6, 45), new a(14, 46)), new b(30, new a(11, 24), new a(16, 25)), new b(30, new a(30, 16), new a(2, 17))), new C12620g(25, new int[]{6, 32, 58, 84, 110}, new b(26, new a(8, 106), new a(4, 107)), new b(28, new a(8, 47), new a(13, 48)), new b(30, new a(7, 24), new a(22, 25)), new b(30, new a(22, 15), new a(13, 16))), new C12620g(26, new int[]{6, 30, 58, 86, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED}, new b(28, new a(10, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED), new a(2, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED)), new b(28, new a(19, 46), new a(4, 47)), new b(28, new a(28, 22), new a(6, 23)), new b(30, new a(33, 16), new a(4, 17))), new C12620g(27, new int[]{6, 34, 62, 90, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM}, new b(30, new a(8, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE), new a(4, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE)), new b(28, new a(22, 45), new a(3, 46)), new b(30, new a(8, 23), new a(26, 24)), new b(30, new a(12, 15), new a(28, 16))), new C12620g(28, new int[]{6, 26, 50, 74, 98, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE}, new b(30, new a(3, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET), new a(10, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM)), new b(28, new a(3, 45), new a(23, 46)), new b(30, new a(4, 24), new a(31, 25)), new b(30, new a(11, 15), new a(31, 16))), new C12620g(29, new int[]{6, 30, 54, 78, 102, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR}, new b(30, new a(7, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT), new a(7, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET)), new b(28, new a(21, 45), new a(7, 46)), new b(30, new a(1, 23), new a(37, 24)), new b(30, new a(19, 15), new a(26, 16))), new C12620g(30, new int[]{6, 26, 52, 78, 104, 130}, new b(30, new a(5, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED), new a(10, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT)), new b(28, new a(19, 47), new a(10, 48)), new b(30, new a(15, 24), new a(25, 25)), new b(30, new a(23, 15), new a(25, 16))), new C12620g(31, new int[]{6, 30, 56, 82, 108, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR}, new b(30, new a(13, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED), new a(3, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT)), new b(28, new a(2, 46), new a(29, 47)), new b(30, new a(42, 24), new a(1, 25)), new b(30, new a(23, 15), new a(28, 16))), new C12620g(32, new int[]{6, 34, 60, 86, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR}, new b(30, new a(17, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED)), new b(28, new a(10, 46), new a(23, 47)), new b(30, new a(10, 24), new a(35, 25)), new b(30, new a(19, 15), new a(35, 16))), new C12620g(33, new int[]{6, 30, 58, 86, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, 142}, new b(30, new a(17, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED), new a(1, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT)), new b(28, new a(14, 46), new a(21, 47)), new b(30, new a(29, 24), new a(19, 25)), new b(30, new a(11, 15), new a(46, 16))), new C12620g(34, new int[]{6, 34, 62, 90, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM, 146}, new b(30, new a(13, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED), new a(6, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT)), new b(28, new a(14, 46), new a(23, 47)), new b(30, new a(44, 24), new a(7, 25)), new b(30, new a(59, 16), new a(1, 17))), new C12620g(35, new int[]{6, 30, 54, 78, 102, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, 150}, new b(30, new a(12, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH), new a(7, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE)), new b(28, new a(12, 47), new a(26, 48)), new b(30, new a(39, 24), new a(14, 25)), new b(30, new a(22, 15), new a(41, 16))), new C12620g(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new b(30, new a(6, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH), new a(14, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE)), new b(28, new a(6, 47), new a(34, 48)), new b(30, new a(46, 24), new a(10, 25)), new b(30, new a(2, 15), new a(64, 16))), new C12620g(37, new int[]{6, 28, 54, 80, 106, SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR, 158}, new b(30, new a(17, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE), new a(4, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE)), new b(28, new a(29, 46), new a(14, 47)), new b(30, new a(49, 24), new a(10, 25)), new b(30, new a(24, 15), new a(46, 16))), new C12620g(38, new int[]{6, 32, 58, 84, 110, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, 162}, new b(30, new a(4, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE), new a(18, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE)), new b(28, new a(13, 46), new a(32, 47)), new b(30, new a(48, 24), new a(14, 25)), new b(30, new a(42, 15), new a(32, 16))), new C12620g(39, new int[]{6, 26, 54, 82, 110, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR, 166}, new b(30, new a(20, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET), new a(4, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM)), new b(28, new a(40, 47), new a(7, 48)), new b(30, new a(43, 24), new a(22, 25)), new b(30, new a(10, 15), new a(67, 16))), new C12620g(40, new int[]{6, 30, 58, 86, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, 142, 170}, new b(30, new a(19, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM), new a(6, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA)), new b(28, new a(18, 47), new a(31, 48)), new b(30, new a(34, 24), new a(34, 25)), new b(30, new a(20, 15), new a(61, 16)))};
    }

    /* renamed from: c */
    public static C12620g m45777c(int i11) {
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = f37779e;
            if (i13 >= iArr.length) {
                if (i12 <= 3) {
                    return m45779i(i14);
                }
                return null;
            }
            int i15 = iArr[i13];
            if (i15 == i11) {
                return m45779i(i13 + 7);
            }
            int iM45772e = C12618e.m45772e(i11, i15);
            if (iM45772e < i12) {
                i14 = i13 + 7;
                i12 = iM45772e;
            }
            i13++;
        }
    }

    /* renamed from: g */
    public static C12620g m45778g(int i11) throws FormatException {
        if (i11 % 4 != 1) {
            throw FormatException.getFormatInstance();
        }
        try {
            return m45779i((i11 - 17) / 4);
        } catch (IllegalArgumentException unused) {
            throw FormatException.getFormatInstance();
        }
    }

    /* renamed from: i */
    public static C12620g m45779i(int i11) {
        if (i11 <= 0 || i11 > 40) {
            throw new IllegalArgumentException();
        }
        return f37780f[i11 - 1];
    }

    /* renamed from: a */
    public C20666b m45780a() {
        int iM45782e = m45782e();
        C20666b c20666b = new C20666b(iM45782e);
        c20666b.m66134n(0, 0, 9, 9);
        int i11 = iM45782e - 8;
        c20666b.m66134n(i11, 0, 8, 9);
        c20666b.m66134n(0, i11, 9, 8);
        int length = this.f37782b.length;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = this.f37782b[i12] - 2;
            for (int i14 = 0; i14 < length; i14++) {
                if ((i12 != 0 || (i14 != 0 && i14 != length - 1)) && (i12 != length - 1 || i14 != 0)) {
                    c20666b.m66134n(this.f37782b[i14] - 2, i13, 5, 5);
                }
            }
        }
        int i15 = iM45782e - 17;
        c20666b.m66134n(6, 9, 1, i15);
        c20666b.m66134n(9, 6, i15, 1);
        if (this.f37781a > 6) {
            int i16 = iM45782e - 11;
            c20666b.m66134n(i16, 0, 3, 6);
            c20666b.m66134n(0, i16, 6, 3);
        }
        return c20666b;
    }

    /* renamed from: d */
    public int[] m45781d() {
        return this.f37782b;
    }

    /* renamed from: e */
    public int m45782e() {
        return (this.f37781a * 4) + 17;
    }

    /* renamed from: f */
    public b m45783f(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.f37783c[errorCorrectionLevel.ordinal()];
    }

    /* renamed from: h */
    public int m45784h() {
        return this.f37784d;
    }

    /* renamed from: j */
    public int m45785j() {
        return this.f37781a;
    }

    public String toString() {
        return String.valueOf(this.f37781a);
    }
}
