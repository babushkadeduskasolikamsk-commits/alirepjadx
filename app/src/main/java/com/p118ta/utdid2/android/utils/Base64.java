package com.p118ta.utdid2.android.utils;

import android.annotation.SuppressLint;
import java.io.UnsupportedEncodingException;
import kotlin.UByte;

/* loaded from: classes.dex */
public class Base64 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    /* renamed from: com.ta.utdid2.android.utils.Base64$a */
    public static abstract class AbstractC12765a {

        /* renamed from: a */
        public byte[] f38494a;

        /* renamed from: b */
        public int f38495b;
    }

    /* renamed from: com.ta.utdid2.android.utils.Base64$b */
    /* loaded from: classes5.dex */
    public static class C12766b extends AbstractC12765a {

        /* renamed from: f */
        public static final int[] f38496f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: g */
        public static final int[] f38497g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c */
        public int f38498c;

        /* renamed from: d */
        public int f38499d;

        /* renamed from: e */
        public final int[] f38500e;

        public C12766b(int i11, byte[] bArr) {
            this.f38494a = bArr;
            this.f38500e = (i11 & 8) == 0 ? f38496f : f38497g;
            this.f38498c = 0;
            this.f38499d = 0;
        }

        /* renamed from: a */
        public boolean m46562a(byte[] bArr, int i11, int i12, boolean z11) {
            int i13 = this.f38498c;
            if (i13 == 6) {
                return false;
            }
            int i14 = i12 + i11;
            int i15 = this.f38499d;
            byte[] bArr2 = this.f38494a;
            int[] iArr = this.f38500e;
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
                                this.f38498c = 6;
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
                                this.f38498c = 6;
                                return false;
                            }
                        }
                        i23 |= i16 << 6;
                    } else if (i18 != 3) {
                        if (i18 != 4) {
                            if (i18 == 5 && i23 != -1) {
                                this.f38498c = 6;
                                return false;
                            }
                        } else if (i23 == -2) {
                            i18++;
                        } else if (i23 != -1) {
                            this.f38498c = 6;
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
                        this.f38498c = 6;
                        return false;
                    }
                    i18++;
                    i16 = i23;
                } else if (i23 >= 0) {
                    i18++;
                    i16 = i23;
                } else if (i23 != -1) {
                    this.f38498c = 6;
                    return false;
                }
                i19 = i22;
            }
            if (!z11) {
                this.f38498c = i18;
                this.f38499d = i16;
                this.f38495b = i17;
                return true;
            }
            if (i18 == 1) {
                this.f38498c = 6;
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
                this.f38498c = 6;
                return false;
            }
            this.f38498c = i18;
            this.f38495b = i17;
            return true;
        }
    }

    /* renamed from: com.ta.utdid2.android.utils.Base64$c */
    public static class C12767c extends AbstractC12765a {

        /* renamed from: j */
        public static final byte[] f38501j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: k */
        public static final byte[] f38502k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        public final byte[] f38503c;

        /* renamed from: d */
        public int f38504d;

        /* renamed from: e */
        public int f38505e;

        /* renamed from: f */
        public final boolean f38506f;

        /* renamed from: g */
        public final boolean f38507g;

        /* renamed from: h */
        public final boolean f38508h;

        /* renamed from: i */
        public final byte[] f38509i;

        public C12767c(int i11, byte[] bArr) {
            this.f38494a = bArr;
            this.f38506f = (i11 & 1) == 0;
            boolean z11 = (i11 & 2) == 0;
            this.f38507g = z11;
            this.f38508h = (i11 & 4) != 0;
            this.f38509i = (i11 & 8) == 0 ? f38501j : f38502k;
            this.f38503c = new byte[2];
            this.f38504d = 0;
            this.f38505e = z11 ? 19 : -1;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m46563a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 489
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p118ta.utdid2.android.utils.Base64.C12767c.m46563a(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    public static byte[] decode(String str, int i11) {
        return decode(str.getBytes(), i11);
    }

    public static byte[] encode(byte[] bArr, int i11) {
        return encode(bArr, 0, bArr.length, i11);
    }

    public static String encodeToString(byte[] bArr, int i11) {
        try {
            return new String(encode(bArr, i11), "US-ASCII");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }

    public static byte[] decode(byte[] bArr, int i11) {
        return decode(bArr, 0, bArr.length, i11);
    }

    @SuppressLint({"Assert"})
    public static byte[] encode(byte[] bArr, int i11, int i12, int i13) {
        C12767c c12767c = new C12767c(i13, null);
        int i14 = (i12 / 3) * 4;
        if (!c12767c.f38506f) {
            int i15 = i12 % 3;
            if (i15 == 1) {
                i14 += 2;
            } else if (i15 == 2) {
                i14 += 3;
            }
        } else if (i12 % 3 > 0) {
            i14 += 4;
        }
        if (c12767c.f38507g && i12 > 0) {
            i14 += (((i12 - 1) / 57) + 1) * (c12767c.f38508h ? 2 : 1);
        }
        c12767c.f38494a = new byte[i14];
        c12767c.m46563a(bArr, i11, i12, true);
        return c12767c.f38494a;
    }

    public static byte[] decode(byte[] bArr, int i11, int i12, int i13) {
        C12766b c12766b = new C12766b(i13, new byte[(i12 * 3) / 4]);
        if (c12766b.m46562a(bArr, i11, i12, true)) {
            int i14 = c12766b.f38495b;
            byte[] bArr2 = c12766b.f38494a;
            if (i14 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i14];
            System.arraycopy(bArr2, 0, bArr3, 0, i14);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    public static String encodeToString(byte[] bArr, int i11, int i12, int i13) {
        try {
            return new String(encode(bArr, i11, i12, i13), "US-ASCII");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }
}
