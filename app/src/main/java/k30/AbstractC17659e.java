package k30;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import kotlin.UByte;

/* renamed from: k30.e */
/* loaded from: classes.dex */
public abstract class AbstractC17659e {

    /* renamed from: a */
    public static final Charset f52444a = Charset.forName(Constants.ENCODING);

    /* renamed from: k30.e$a */
    public static abstract class a {

        /* renamed from: a */
        public byte[] f52445a;

        /* renamed from: b */
        public int f52446b;
    }

    /* renamed from: k30.e$b */
    /* loaded from: classes5.dex */
    public static class b extends a {

        /* renamed from: f */
        public static final int[] f52447f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: g */
        public static final int[] f52448g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c */
        public int f52449c;

        /* renamed from: d */
        public int f52450d;

        /* renamed from: e */
        public final int[] f52451e;

        public b(int i11, byte[] bArr) {
            this.f52445a = bArr;
            this.f52451e = (i11 & 8) == 0 ? f52447f : f52448g;
            this.f52449c = 0;
            this.f52450d = 0;
        }

        /* renamed from: a */
        public boolean m57547a(byte[] bArr, int i11, int i12, boolean z11) {
            int i13 = this.f52449c;
            if (i13 == 6) {
                return false;
            }
            int i14 = i12 + i11;
            int i15 = this.f52450d;
            byte[] bArr2 = this.f52445a;
            int[] iArr = this.f52451e;
            int i16 = i15;
            int i17 = 0;
            int i18 = i13;
            int i19 = i11;
            while (i19 < i14) {
                if (i18 == 0) {
                    while (true) {
                        int i21 = i19 + 4;
                        if (i21 > i14 || (i16 = (iArr[bArr[i19] & UByte.MAX_VALUE] << 18) | (iArr[bArr[i19 + 1] & UByte.MAX_VALUE] << 12) | (iArr[bArr[i19 + 2] & UByte.MAX_VALUE] << 6) | iArr[bArr[i19 + 3] & UByte.MAX_VALUE]) < 0) {
                            break;
                        }
                        bArr2[i17 + 2] = (byte) i16;
                        bArr2[i17 + 1] = (byte) (i16 >> 8);
                        bArr2[i17] = (byte) (i16 >> 16);
                        i17 += 3;
                        i19 = i21;
                    }
                    if (i19 >= i14) {
                        break;
                    }
                }
                int i22 = i19 + 1;
                int i23 = iArr[bArr[i19] & UByte.MAX_VALUE];
                if (i18 != 0) {
                    if (i18 == 1) {
                        if (i23 < 0) {
                            if (i23 != -1) {
                                this.f52449c = 6;
                                return false;
                            }
                        }
                        i23 |= i16 << 6;
                    } else if (i18 == 2) {
                        if (i23 < 0) {
                            if (i23 == -2) {
                                bArr2[i17] = (byte) (i16 >> 4);
                                i17++;
                                i18 = 4;
                            } else if (i23 != -1) {
                                this.f52449c = 6;
                                return false;
                            }
                        }
                        i23 |= i16 << 6;
                    } else if (i18 != 3) {
                        if (i18 != 4) {
                            if (i18 == 5 && i23 != -1) {
                                this.f52449c = 6;
                                return false;
                            }
                        } else if (i23 == -2) {
                            i18++;
                        } else if (i23 != -1) {
                            this.f52449c = 6;
                            return false;
                        }
                    } else if (i23 >= 0) {
                        int i24 = i23 | (i16 << 6);
                        bArr2[i17 + 2] = (byte) i24;
                        bArr2[i17 + 1] = (byte) (i24 >> 8);
                        bArr2[i17] = (byte) (i24 >> 16);
                        i17 += 3;
                        i16 = i24;
                        i18 = 0;
                    } else if (i23 == -2) {
                        bArr2[i17 + 1] = (byte) (i16 >> 2);
                        bArr2[i17] = (byte) (i16 >> 10);
                        i17 += 2;
                        i18 = 5;
                    } else if (i23 != -1) {
                        this.f52449c = 6;
                        return false;
                    }
                    i18++;
                    i16 = i23;
                } else if (i23 >= 0) {
                    i18++;
                    i16 = i23;
                } else if (i23 != -1) {
                    this.f52449c = 6;
                    return false;
                }
                i19 = i22;
            }
            if (!z11) {
                this.f52449c = i18;
                this.f52450d = i16;
                this.f52446b = i17;
                return true;
            }
            if (i18 == 1) {
                this.f52449c = 6;
                return false;
            }
            if (i18 == 2) {
                bArr2[i17] = (byte) (i16 >> 4);
                i17++;
            } else if (i18 == 3) {
                int i25 = i17 + 1;
                bArr2[i17] = (byte) (i16 >> 10);
                i17 += 2;
                bArr2[i25] = (byte) (i16 >> 2);
            } else if (i18 == 4) {
                this.f52449c = 6;
                return false;
            }
            this.f52449c = i18;
            this.f52446b = i17;
            return true;
        }
    }

    /* renamed from: k30.e$c */
    public static class c extends a {

        /* renamed from: j */
        public static final byte[] f52452j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: k */
        public static final byte[] f52453k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        public final byte[] f52454c;

        /* renamed from: d */
        public int f52455d;

        /* renamed from: e */
        public int f52456e;

        /* renamed from: f */
        public final boolean f52457f;

        /* renamed from: g */
        public final boolean f52458g;

        /* renamed from: h */
        public final boolean f52459h;

        /* renamed from: i */
        public final byte[] f52460i;

        public c(int i11, byte[] bArr) {
            this.f52445a = bArr;
            this.f52457f = (i11 & 1) == 0;
            boolean z11 = (i11 & 2) == 0;
            this.f52458g = z11;
            this.f52459h = (i11 & 4) != 0;
            this.f52460i = (i11 & 8) == 0 ? f52452j : f52453k;
            this.f52454c = new byte[2];
            this.f52455d = 0;
            this.f52456e = z11 ? 19 : -1;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m57548a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 489
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: k30.AbstractC17659e.c.m57548a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: a */
    public static byte[] m57540a(String str, int i11) {
        return m57541b(str.getBytes(f52444a), i11);
    }

    /* renamed from: b */
    public static byte[] m57541b(byte[] bArr, int i11) {
        return m57542c(bArr, 0, bArr.length, i11);
    }

    /* renamed from: c */
    public static byte[] m57542c(byte[] bArr, int i11, int i12, int i13) {
        b bVar = new b(i13, new byte[(i12 * 3) / 4]);
        if (!bVar.m57547a(bArr, i11, i12, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i14 = bVar.f52446b;
        byte[] bArr2 = bVar.f52445a;
        if (i14 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i14];
        System.arraycopy(bArr2, 0, bArr3, 0, i14);
        return bArr3;
    }

    /* renamed from: d */
    public static String m57543d(byte[] bArr) {
        return m57546g(bArr, 2);
    }

    /* renamed from: e */
    public static byte[] m57544e(byte[] bArr, int i11) {
        return m57545f(bArr, 0, bArr.length, i11);
    }

    /* renamed from: f */
    public static byte[] m57545f(byte[] bArr, int i11, int i12, int i13) {
        c cVar = new c(i13, null);
        int i14 = (i12 / 3) * 4;
        if (!cVar.f52457f) {
            int i15 = i12 % 3;
            if (i15 == 1) {
                i14 += 2;
            } else if (i15 == 2) {
                i14 += 3;
            }
        } else if (i12 % 3 > 0) {
            i14 += 4;
        }
        if (cVar.f52458g && i12 > 0) {
            i14 += (((i12 - 1) / 57) + 1) * (cVar.f52459h ? 2 : 1);
        }
        cVar.f52445a = new byte[i14];
        cVar.m57548a(bArr, i11, i12, true);
        return cVar.f52445a;
    }

    /* renamed from: g */
    public static String m57546g(byte[] bArr, int i11) {
        try {
            return new String(m57544e(bArr, i11), "US-ASCII");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }
}
