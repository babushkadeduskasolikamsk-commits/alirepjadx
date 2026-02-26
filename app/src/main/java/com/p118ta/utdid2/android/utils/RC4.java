package com.p118ta.utdid2.android.utils;

/* loaded from: classes.dex */
public class RC4 {
    private static final String RC4_PK = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK";

    /* renamed from: com.ta.utdid2.android.utils.RC4$b */
    public static class C12769b {

        /* renamed from: a */
        public int[] f38510a;

        /* renamed from: b */
        public int f38511b;

        /* renamed from: c */
        public int f38512c;

        public C12769b() {
            this.f38510a = new int[256];
        }
    }

    private static C12769b prepareKey(String str) {
        if (str == null) {
            return null;
        }
        C12769b c12769b = new C12769b();
        for (int i11 = 0; i11 < 256; i11++) {
            c12769b.f38510a[i11] = i11;
        }
        c12769b.f38511b = 0;
        c12769b.f38512c = 0;
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = c12769b.f38510a;
                int i14 = iArr[i13];
                i12 = ((cCharAt + i14) + i12) % 256;
                iArr[i13] = iArr[i12];
                iArr[i12] = i14;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return c12769b;
    }

    public static byte[] rc4(byte[] bArr) {
        C12769b c12769bPrepareKey;
        if (bArr == null || (c12769bPrepareKey = prepareKey(RC4_PK)) == null) {
            return null;
        }
        return rc4(bArr, c12769bPrepareKey);
    }

    private static byte[] rc4(byte[] bArr, C12769b c12769b) {
        if (bArr == null || c12769b == null) {
            return null;
        }
        int i11 = c12769b.f38511b;
        int i12 = c12769b.f38512c;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i11 = (i11 + 1) % 256;
            int[] iArr = c12769b.f38510a;
            int i14 = iArr[i11];
            i12 = (i12 + i14) % 256;
            iArr[i11] = iArr[i12];
            iArr[i12] = i14;
            int i15 = (iArr[i11] + i14) % 256;
            bArr[i13] = (byte) (iArr[i15] ^ bArr[i13]);
        }
        c12769b.f38511b = i11;
        c12769b.f38512c = i12;
        return bArr;
    }
}
