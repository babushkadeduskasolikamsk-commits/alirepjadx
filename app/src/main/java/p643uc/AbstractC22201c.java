package p643uc;

/* renamed from: uc.c */
/* loaded from: classes4.dex */
public abstract class AbstractC22201c {

    /* renamed from: uc.c$b */
    public static class b {

        /* renamed from: a */
        public int[] f65843a;

        /* renamed from: b */
        public int f65844b;

        /* renamed from: c */
        public int f65845c;

        public b() {
            this.f65843a = new int[256];
        }
    }

    /* renamed from: a */
    public static b m70728a(String str) {
        if (str == null) {
            return null;
        }
        b bVar = new b();
        for (int i11 = 0; i11 < 256; i11++) {
            bVar.f65843a[i11] = i11;
        }
        bVar.f65844b = 0;
        bVar.f65845c = 0;
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = bVar.f65843a;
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

    /* renamed from: b */
    public static byte[] m70729b(byte[] bArr) {
        b bVarM70728a;
        if (bArr == null || (bVarM70728a = m70728a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m70730c(bArr, bVarM70728a);
    }

    /* renamed from: c */
    public static byte[] m70730c(byte[] bArr, b bVar) {
        if (bArr == null || bVar == null) {
            return null;
        }
        int i11 = bVar.f65844b;
        int i12 = bVar.f65845c;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i11 = (i11 + 1) % 256;
            int[] iArr = bVar.f65843a;
            int i14 = iArr[i11];
            i12 = (i12 + i14) % 256;
            iArr[i11] = iArr[i12];
            iArr[i12] = i14;
            int i15 = (iArr[i11] + i14) % 256;
            bArr[i13] = (byte) (iArr[i15] ^ bArr[i13]);
        }
        bVar.f65844b = i11;
        bVar.f65845c = i12;
        return bArr;
    }
}
