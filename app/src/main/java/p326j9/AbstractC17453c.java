package p326j9;

import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPOutputStream;
import kotlin.UByte;
import kotlin.p369io.encoding.Base64;

/* renamed from: j9.c */
/* loaded from: classes4.dex */
public abstract class AbstractC17453c {

    /* renamed from: a */
    public static final byte[] f50486a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b */
    public static final byte[] f50487b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: c */
    public static final byte[] f50488c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: d */
    public static final byte[] f50489d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: e */
    public static final byte[] f50490e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: f */
    public static final byte[] f50491f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: d */
    public static byte[] m57016d(byte[] bArr) {
        return m57017e(bArr, 0, bArr.length, 0);
    }

    /* renamed from: e */
    public static byte[] m57017e(byte[] bArr, int i11, int i12, int i13) throws IOException {
        int i14;
        if (bArr == null) {
            throw new NullPointerException("Cannot decode null source array.");
        }
        if (i11 < 0 || (i14 = i11 + i12) > bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        if (i12 == 0) {
            return new byte[0];
        }
        if (i12 < 4) {
            throw new IllegalArgumentException("Base64-encoded string must have at least four characters, but length specified was " + i12);
        }
        byte[] bArrM57026n = m57026n(i13);
        byte[] bArr2 = new byte[(i12 * 3) / 4];
        byte[] bArr3 = new byte[4];
        int i15 = 0;
        int iM57018f = 0;
        while (i11 < i14) {
            byte b11 = bArr[i11];
            byte b12 = bArrM57026n[b11 & UByte.MAX_VALUE];
            if (b12 < -5) {
                throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bArr[i11] & UByte.MAX_VALUE), Integer.valueOf(i11)));
            }
            if (b12 >= -1) {
                int i16 = i15 + 1;
                bArr3[i15] = b11;
                if (i16 > 3) {
                    iM57018f += m57018f(bArr3, 0, bArr2, iM57018f, i13);
                    if (bArr[i11] == 61) {
                        break;
                    }
                    i15 = 0;
                } else {
                    i15 = i16;
                }
            }
            i11++;
        }
        byte[] bArr4 = new byte[iM57018f];
        System.arraycopy(bArr2, 0, bArr4, 0, iM57018f);
        return bArr4;
    }

    /* renamed from: f */
    public static int m57018f(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        int i14;
        int i15;
        if (bArr == null) {
            throw new NullPointerException("Source array was null.");
        }
        if (bArr2 == null) {
            throw new NullPointerException("Destination array was null.");
        }
        if (i11 < 0 || (i14 = i11 + 3) >= bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and still process four bytes.", Integer.valueOf(bArr.length), Integer.valueOf(i11)));
        }
        if (i12 < 0 || (i15 = i12 + 2) >= bArr2.length) {
            throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(bArr2.length), Integer.valueOf(i12)));
        }
        byte[] bArrM57026n = m57026n(i13);
        byte b11 = bArr[i11 + 2];
        if (b11 == 61) {
            bArr2[i12] = (byte) ((((bArrM57026n[bArr[i11 + 1]] & UByte.MAX_VALUE) << 12) | ((bArrM57026n[bArr[i11]] & UByte.MAX_VALUE) << 18)) >>> 16);
            return 1;
        }
        byte b12 = bArr[i14];
        if (b12 == 61) {
            int i16 = ((bArrM57026n[bArr[i11 + 1]] & UByte.MAX_VALUE) << 12) | ((bArrM57026n[bArr[i11]] & UByte.MAX_VALUE) << 18) | ((bArrM57026n[b11] & UByte.MAX_VALUE) << 6);
            bArr2[i12] = (byte) (i16 >>> 16);
            bArr2[i12 + 1] = (byte) (i16 >>> 8);
            return 2;
        }
        int i17 = ((bArrM57026n[bArr[i11 + 1]] & UByte.MAX_VALUE) << 12) | ((bArrM57026n[bArr[i11]] & UByte.MAX_VALUE) << 18) | ((bArrM57026n[b11] & UByte.MAX_VALUE) << 6) | (bArrM57026n[b12] & UByte.MAX_VALUE);
        bArr2[i12] = (byte) (i17 >> 16);
        bArr2[i12 + 1] = (byte) (i17 >> 8);
        bArr2[i15] = (byte) i17;
        return 3;
    }

    /* renamed from: g */
    public static byte[] m57019g(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14) {
        byte[] bArrM57025m = m57025m(i14);
        int i15 = (i12 > 0 ? (bArr[i11] << 24) >>> 8 : 0) | (i12 > 1 ? (bArr[i11 + 1] << 24) >>> 16 : 0) | (i12 > 2 ? (bArr[i11 + 2] << 24) >>> 24 : 0);
        if (i12 == 1) {
            bArr2[i13] = bArrM57025m[i15 >>> 18];
            bArr2[i13 + 1] = bArrM57025m[(i15 >>> 12) & 63];
            bArr2[i13 + 2] = Base64.padSymbol;
            bArr2[i13 + 3] = Base64.padSymbol;
            return bArr2;
        }
        if (i12 == 2) {
            bArr2[i13] = bArrM57025m[i15 >>> 18];
            bArr2[i13 + 1] = bArrM57025m[(i15 >>> 12) & 63];
            bArr2[i13 + 2] = bArrM57025m[(i15 >>> 6) & 63];
            bArr2[i13 + 3] = Base64.padSymbol;
            return bArr2;
        }
        if (i12 != 3) {
            return bArr2;
        }
        bArr2[i13] = bArrM57025m[i15 >>> 18];
        bArr2[i13 + 1] = bArrM57025m[(i15 >>> 12) & 63];
        bArr2[i13 + 2] = bArrM57025m[(i15 >>> 6) & 63];
        bArr2[i13 + 3] = bArrM57025m[i15 & 63];
        return bArr2;
    }

    /* renamed from: h */
    public static byte[] m57020h(byte[] bArr, byte[] bArr2, int i11, int i12) {
        m57019g(bArr2, 0, i11, bArr, 0, i12);
        return bArr;
    }

    /* renamed from: i */
    public static String m57021i(byte[] bArr) {
        return (bArr == null || bArr.length <= 0) ? "" : m57022j(bArr);
    }

    /* renamed from: j */
    public static String m57022j(byte[] bArr) {
        try {
            return m57023k(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: k */
    public static String m57023k(byte[] bArr, int i11, int i12, int i13) throws Throwable {
        byte[] bArrM57024l = m57024l(bArr, i11, i12, i13);
        try {
            return new String(bArrM57024l, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArrM57024l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: l */
    public static byte[] m57024l(byte[] bArr, int i11, int i12, int i13) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        a aVar;
        ?? gZIPOutputStream;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Cannot have negative offset: " + i11);
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Cannot have length offset: " + i12);
        }
        if (i11 + i12 > bArr2.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(bArr2.length)));
        }
        if ((i13 & 2) == 0) {
            boolean z11 = (i13 & 8) != 0;
            int i14 = ((i12 / 3) * 4) + (i12 % 3 > 0 ? 4 : 0);
            if (z11) {
                i14 += i14 / 76;
            }
            int i15 = i14;
            byte[] bArr3 = new byte[i15];
            int i16 = i12 - 2;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i18 < i16) {
                m57019g(bArr2, i18 + i11, 3, bArr3, i17, i13);
                i19 += 4;
                if (z11 && i19 >= 76) {
                    bArr3[i17 + 4] = 10;
                    i17++;
                    i19 = 0;
                }
                i18 += 3;
                i17 += 4;
                bArr2 = bArr;
            }
            if (i18 < i12) {
                m57019g(bArr, i18 + i11, i12 - i18, bArr3, i17, i13);
                i17 += 4;
            }
            if (i17 > i15 - 1) {
                return bArr3;
            }
            byte[] bArr4 = new byte[i17];
            System.arraycopy(bArr3, 0, bArr4, 0, i17);
            return bArr4;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                aVar = new a(byteArrayOutputStream, i13 | 1);
            } catch (IOException e11) {
                e = e11;
                aVar = null;
                gZIPOutputStream = 0;
            } catch (Throwable th2) {
                th = th2;
                aVar = null;
            }
        } catch (IOException e12) {
            e = e12;
            aVar = null;
            gZIPOutputStream = 0;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            aVar = null;
        }
        try {
            gZIPOutputStream = new GZIPOutputStream(aVar);
            try {
                gZIPOutputStream.write(bArr2, i11, i12);
                gZIPOutputStream.close();
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused) {
                }
                try {
                    aVar.close();
                } catch (Exception unused2) {
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused3) {
                }
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e13) {
                e = e13;
                byteArrayOutputStream2 = byteArrayOutputStream;
                gZIPOutputStream = gZIPOutputStream;
                try {
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    byteArrayOutputStream2 = gZIPOutputStream;
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused4) {
                    }
                    try {
                        aVar.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (Exception unused6) {
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream2 = gZIPOutputStream;
                byteArrayOutputStream2.close();
                aVar.close();
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException e14) {
            e = e14;
            gZIPOutputStream = 0;
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream2.close();
            aVar.close();
            byteArrayOutputStream.close();
            throw th;
        }
    }

    /* renamed from: m */
    public static final byte[] m57025m(int i11) {
        return (i11 & 16) == 16 ? f50488c : (i11 & 32) == 32 ? f50490e : f50486a;
    }

    /* renamed from: n */
    public static final byte[] m57026n(int i11) {
        return (i11 & 16) == 16 ? f50489d : (i11 & 32) == 32 ? f50491f : f50487b;
    }

    /* renamed from: j9.c$a */
    public static class a extends FilterOutputStream {

        /* renamed from: a */
        public boolean f50492a;

        /* renamed from: b */
        public int f50493b;

        /* renamed from: c */
        public byte[] f50494c;

        /* renamed from: d */
        public int f50495d;

        /* renamed from: e */
        public int f50496e;

        /* renamed from: f */
        public boolean f50497f;

        /* renamed from: g */
        public byte[] f50498g;

        /* renamed from: h */
        public boolean f50499h;

        /* renamed from: i */
        public int f50500i;

        /* renamed from: j */
        public byte[] f50501j;

        public a(OutputStream outputStream, int i11) {
            super(outputStream);
            this.f50497f = (i11 & 8) != 0;
            boolean z11 = (i11 & 1) != 0;
            this.f50492a = z11;
            int i12 = z11 ? 3 : 4;
            this.f50495d = i12;
            this.f50494c = new byte[i12];
            this.f50493b = 0;
            this.f50496e = 0;
            this.f50499h = false;
            this.f50498g = new byte[4];
            this.f50500i = i11;
            this.f50501j = AbstractC17453c.m57026n(i11);
        }

        /* renamed from: a */
        public void m57027a() throws IOException {
            int i11 = this.f50493b;
            if (i11 > 0) {
                if (!this.f50492a) {
                    throw new IOException("Base64 input not properly padded.");
                }
                ((FilterOutputStream) this).out.write(AbstractC17453c.m57020h(this.f50498g, this.f50494c, i11, this.f50500i));
                this.f50493b = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            m57027a();
            super.close();
            this.f50494c = null;
            ((FilterOutputStream) this).out = null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i11) throws IOException {
            if (this.f50499h) {
                ((FilterOutputStream) this).out.write(i11);
                return;
            }
            if (!this.f50492a) {
                byte b11 = this.f50501j[i11 & 127];
                if (b11 <= -5) {
                    if (b11 != -5) {
                        throw new IOException("Invalid character in Base64 data.");
                    }
                    return;
                }
                byte[] bArr = this.f50494c;
                int i12 = this.f50493b;
                int i13 = i12 + 1;
                this.f50493b = i13;
                bArr[i12] = (byte) i11;
                if (i13 >= this.f50495d) {
                    ((FilterOutputStream) this).out.write(this.f50498g, 0, AbstractC17453c.m57018f(bArr, 0, this.f50498g, 0, this.f50500i));
                    this.f50493b = 0;
                    return;
                }
                return;
            }
            byte[] bArr2 = this.f50494c;
            int i14 = this.f50493b;
            int i15 = i14 + 1;
            this.f50493b = i15;
            bArr2[i14] = (byte) i11;
            int i16 = this.f50495d;
            if (i15 >= i16) {
                ((FilterOutputStream) this).out.write(AbstractC17453c.m57020h(this.f50498g, bArr2, i16, this.f50500i));
                int i17 = this.f50496e + 4;
                this.f50496e = i17;
                if (this.f50497f && i17 >= 76) {
                    ((FilterOutputStream) this).out.write(10);
                    this.f50496e = 0;
                }
                this.f50493b = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            if (this.f50499h) {
                ((FilterOutputStream) this).out.write(bArr, i11, i12);
                return;
            }
            for (int i13 = 0; i13 < i12; i13++) {
                write(bArr[i11 + i13]);
            }
        }
    }
}
