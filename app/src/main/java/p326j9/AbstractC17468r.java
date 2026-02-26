package p326j9;

/* renamed from: j9.r */
/* loaded from: classes4.dex */
public abstract class AbstractC17468r {

    /* renamed from: j9.r$b */
    public static class b {

        /* renamed from: a */
        public int[] f50522a;

        /* renamed from: b */
        public int f50523b;

        /* renamed from: c */
        public int f50524c;

        public b() {
            this.f50522a = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m57082a(byte[] bArr, b bVar) {
        if (bArr == null || bVar == null) {
            return null;
        }
        int i11 = bVar.f50523b;
        int i12 = bVar.f50524c;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i11 = (i11 + 1) % 256;
            int[] iArr = bVar.f50522a;
            int i14 = iArr[i11];
            i12 = (i12 + i14) % 256;
            iArr[i11] = iArr[i12];
            iArr[i12] = i14;
            int i15 = (iArr[i11] + i14) % 256;
            bArr[i13] = (byte) (iArr[i15] ^ bArr[i13]);
        }
        bVar.f50523b = i11;
        bVar.f50524c = i12;
        return bArr;
    }

    /* renamed from: b */
    public static b m57083b(String str) {
        if (str == null) {
            return null;
        }
        b bVar = new b();
        for (int i11 = 0; i11 < 256; i11++) {
            bVar.f50522a[i11] = i11;
        }
        bVar.f50523b = 0;
        bVar.f50524c = 0;
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = bVar.f50522a;
                int i14 = iArr[i13];
                i12 = ((cCharAt + i14) + i12) % 256;
                iArr[i13] = iArr[i12];
                iArr[i12] = i14;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return bVar;
    }

    /* renamed from: c */
    public static byte[] m57084c(byte[] bArr) {
        return m57085d(bArr, "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK");
    }

    /* renamed from: d */
    public static byte[] m57085d(byte[] bArr, String str) {
        b bVarM57083b;
        if (bArr == null || str == null || (bVarM57083b = m57083b(str)) == null) {
            return null;
        }
        return m57082a(bArr, bVarM57083b);
    }
}
