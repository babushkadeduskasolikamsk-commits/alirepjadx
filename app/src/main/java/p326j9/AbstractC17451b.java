package p326j9;

import java.io.UnsupportedEncodingException;
import kotlin.UByte;

/* renamed from: j9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC17451b {

    /* renamed from: j9.b$a */
    public static abstract class a {

        /* renamed from: a */
        public byte[] f50467a;

        /* renamed from: b */
        public int f50468b;
    }

    /* renamed from: j9.b$b */
    public static class b extends a {

        /* renamed from: f */
        public static final int[] f50469f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: g */
        public static final int[] f50470g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c */
        public int f50471c;

        /* renamed from: d */
        public int f50472d;

        /* renamed from: e */
        public final int[] f50473e;

        public b(int i11, byte[] bArr) {
            this.f50467a = bArr;
            this.f50473e = (i11 & 8) == 0 ? f50469f : f50470g;
            this.f50471c = 0;
            this.f50472d = 0;
        }

        /* renamed from: a */
        public boolean m57003a(byte[] bArr, int i11, int i12, boolean z11) {
            int i13 = this.f50471c;
            if (i13 == 6) {
                return false;
            }
            int i14 = i12 + i11;
            int i15 = this.f50472d;
            byte[] bArr2 = this.f50467a;
            int[] iArr = this.f50473e;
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
                                this.f50471c = 6;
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
                                this.f50471c = 6;
                                return false;
                            }
                        }
                        i23 |= i16 << 6;
                    } else if (i18 != 3) {
                        if (i18 != 4) {
                            if (i18 == 5 && i23 != -1) {
                                this.f50471c = 6;
                                return false;
                            }
                        } else if (i23 == -2) {
                            i18++;
                        } else if (i23 != -1) {
                            this.f50471c = 6;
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
                        this.f50471c = 6;
                        return false;
                    }
                    i18++;
                    i16 = i23;
                } else if (i23 >= 0) {
                    i18++;
                    i16 = i23;
                } else if (i23 != -1) {
                    this.f50471c = 6;
                    return false;
                }
                i19 = i22;
            }
            if (!z11) {
                this.f50471c = i18;
                this.f50472d = i16;
                this.f50468b = i17;
                return true;
            }
            if (i18 == 1) {
                this.f50471c = 6;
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
                this.f50471c = 6;
                return false;
            }
            this.f50471c = i18;
            this.f50468b = i17;
            return true;
        }
    }

    /* renamed from: j9.b$c */
    public static class c extends a {

        /* renamed from: j */
        public static final byte[] f50474j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: k */
        public static final byte[] f50475k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        public final byte[] f50476c;

        /* renamed from: d */
        public int f50477d;

        /* renamed from: e */
        public int f50478e;

        /* renamed from: f */
        public final boolean f50479f;

        /* renamed from: g */
        public final boolean f50480g;

        /* renamed from: h */
        public final boolean f50481h;

        /* renamed from: i */
        public final byte[] f50482i;

        public c(int i11, byte[] bArr) {
            this.f50467a = bArr;
            this.f50479f = (i11 & 1) == 0;
            boolean z11 = (i11 & 2) == 0;
            this.f50480g = z11;
            this.f50481h = (i11 & 4) != 0;
            this.f50482i = (i11 & 8) == 0 ? f50474j : f50475k;
            this.f50476c = new byte[2];
            this.f50477d = 0;
            this.f50478e = z11 ? 19 : -1;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m57004a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 489
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p326j9.AbstractC17451b.c.m57004a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: a */
    public static byte[] m56998a(byte[] bArr, int i11) {
        return m56999b(bArr, 0, bArr.length, i11);
    }

    /* renamed from: b */
    public static byte[] m56999b(byte[] bArr, int i11, int i12, int i13) {
        b bVar = new b(i13, new byte[(i12 * 3) / 4]);
        if (!bVar.m57003a(bArr, i11, i12, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i14 = bVar.f50468b;
        byte[] bArr2 = bVar.f50467a;
        if (i14 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i14];
        System.arraycopy(bArr2, 0, bArr3, 0, i14);
        return bArr3;
    }

    /* renamed from: c */
    public static byte[] m57000c(byte[] bArr, int i11) {
        return m57001d(bArr, 0, bArr.length, i11);
    }

    /* renamed from: d */
    public static byte[] m57001d(byte[] bArr, int i11, int i12, int i13) {
        c cVar = new c(i13, null);
        int i14 = (i12 / 3) * 4;
        if (!cVar.f50479f) {
            int i15 = i12 % 3;
            if (i15 == 1) {
                i14 += 2;
            } else if (i15 == 2) {
                i14 += 3;
            }
        } else if (i12 % 3 > 0) {
            i14 += 4;
        }
        if (cVar.f50480g && i12 > 0) {
            i14 += (((i12 - 1) / 57) + 1) * (cVar.f50481h ? 2 : 1);
        }
        cVar.f50467a = new byte[i14];
        cVar.m57004a(bArr, i11, i12, true);
        return cVar.f50467a;
    }

    /* renamed from: e */
    public static String m57002e(byte[] bArr, int i11) {
        try {
            return new String(m57000c(bArr, i11), "US-ASCII");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }
}
