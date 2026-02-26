package r50;

import com.google.zxing.AbstractC12597c;
import java.lang.reflect.Array;
import kotlin.KotlinVersion;
import kotlin.UByte;

/* renamed from: r50.i */
/* loaded from: classes5.dex */
public final class C20673i extends AbstractC20671g {

    /* renamed from: e */
    public C20666b f60871e;

    public C20673i(AbstractC12597c abstractC12597c) {
        super(abstractC12597c);
    }

    /* renamed from: e */
    public static int[][] m66154e(byte[] bArr, int i11, int i12, int i13, int i14) {
        int i15 = 8;
        int i16 = i14 - 8;
        int i17 = i13 - 8;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i12, i11);
        int i18 = 0;
        while (i18 < i12) {
            int i19 = i18 << 3;
            if (i19 > i16) {
                i19 = i16;
            }
            int i21 = 0;
            while (i21 < i11) {
                int i22 = i21 << 3;
                if (i22 > i17) {
                    i22 = i17;
                }
                int i23 = (i19 * i13) + i22;
                int i24 = KotlinVersion.MAX_COMPONENT_VALUE;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                while (i25 < i15) {
                    int i28 = i27;
                    int i29 = 0;
                    while (i29 < i15) {
                        int i31 = bArr[i23 + i29] & UByte.MAX_VALUE;
                        i26 += i31;
                        if (i31 < i24) {
                            i24 = i31;
                        }
                        if (i31 > i28) {
                            i28 = i31;
                        }
                        i29++;
                        i15 = 8;
                    }
                    if (i28 - i24 > 24) {
                        while (true) {
                            i25++;
                            i23 += i13;
                            if (i25 < 8) {
                                int i32 = 0;
                                for (int i33 = 8; i32 < i33; i33 = 8) {
                                    i26 += bArr[i23 + i32] & UByte.MAX_VALUE;
                                    i32++;
                                }
                            }
                        }
                    }
                    i25++;
                    i23 += i13;
                    i27 = i28;
                    i15 = 8;
                }
                int i34 = i26 >> 6;
                if (i27 - i24 <= 24) {
                    i34 = i24 / 2;
                    if (i18 > 0 && i21 > 0) {
                        int[] iArr2 = iArr[i18 - 1];
                        int i35 = i21 - 1;
                        int i36 = ((iArr2[i21] + (iArr[i18][i35] * 2)) + iArr2[i35]) / 4;
                        if (i24 < i36) {
                            i34 = i36;
                        }
                    }
                }
                iArr[i18][i21] = i34;
                i21++;
                i15 = 8;
            }
            i18++;
            i15 = 8;
        }
        return iArr;
    }

    /* renamed from: f */
    public static void m66155f(byte[] bArr, int i11, int i12, int i13, int i14, int[][] iArr, C20666b c20666b) {
        int i15 = i14 - 8;
        int i16 = i13 - 8;
        for (int i17 = 0; i17 < i12; i17++) {
            int i18 = i17 << 3;
            int i19 = i18 > i15 ? i15 : i18;
            int iM66156g = m66156g(i17, 2, i12 - 3);
            for (int i21 = 0; i21 < i11; i21++) {
                int i22 = i21 << 3;
                int i23 = i22 > i16 ? i16 : i22;
                int iM66156g2 = m66156g(i21, 2, i11 - 3);
                int i24 = 0;
                for (int i25 = -2; i25 <= 2; i25++) {
                    int[] iArr2 = iArr[iM66156g + i25];
                    i24 += iArr2[iM66156g2 - 2] + iArr2[iM66156g2 - 1] + iArr2[iM66156g2] + iArr2[iM66156g2 + 1] + iArr2[iM66156g2 + 2];
                }
                m66157h(bArr, i23, i19, i24 / 25, i13, c20666b);
            }
        }
    }

    /* renamed from: g */
    public static int m66156g(int i11, int i12, int i13) {
        return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
    }

    /* renamed from: h */
    public static void m66157h(byte[] bArr, int i11, int i12, int i13, int i14, C20666b c20666b) {
        int i15 = (i12 * i14) + i11;
        int i16 = 0;
        while (i16 < 8) {
            for (int i17 = 0; i17 < 8; i17++) {
                if ((bArr[i15 + i17] & KotlinVersion.MAX_COMPONENT_VALUE) <= i13) {
                    c20666b.m66133m(i11 + i17, i12 + i16);
                }
            }
            i16++;
            i15 += i14;
        }
    }

    @Override // r50.AbstractC20671g, com.google.zxing.AbstractC12595a
    /* renamed from: a */
    public C20666b mo45734a() {
        C20666b c20666b = this.f60871e;
        if (c20666b != null) {
            return c20666b;
        }
        AbstractC12597c abstractC12597cM45735b = m45735b();
        int iM45740d = abstractC12597cM45735b.m45740d();
        int iM45737a = abstractC12597cM45735b.m45737a();
        if (iM45740d < 40 || iM45737a < 40) {
            this.f60871e = super.mo45734a();
        } else {
            byte[] bArrMo45738b = abstractC12597cM45735b.mo45738b();
            int i11 = iM45740d >> 3;
            if ((iM45740d & 7) != 0) {
                i11++;
            }
            int i12 = i11;
            int i13 = iM45737a >> 3;
            if ((iM45737a & 7) != 0) {
                i13++;
            }
            int i14 = i13;
            int[][] iArrM66154e = m66154e(bArrMo45738b, i12, i14, iM45740d, iM45737a);
            C20666b c20666b2 = new C20666b(iM45740d, iM45737a);
            m66155f(bArrMo45738b, i12, i14, iM45740d, iM45737a, iArrM66154e, c20666b2);
            this.f60871e = c20666b2;
        }
        return this.f60871e;
    }
}
