package r50;

import com.google.zxing.AbstractC12595a;
import com.google.zxing.AbstractC12597c;
import com.google.zxing.NotFoundException;
import kotlin.UByte;

/* renamed from: r50.g */
/* loaded from: classes5.dex */
public abstract class AbstractC20671g extends AbstractC12595a {

    /* renamed from: d */
    public static final byte[] f60867d = new byte[0];

    /* renamed from: b */
    public byte[] f60868b;

    /* renamed from: c */
    public final int[] f60869c;

    public AbstractC20671g(AbstractC12597c abstractC12597c) {
        super(abstractC12597c);
        this.f60868b = f60867d;
        this.f60869c = new int[32];
    }

    /* renamed from: c */
    public static int m66150c(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = iArr[i14];
            if (i15 > i11) {
                i13 = i14;
                i11 = i15;
            }
            if (i15 > i12) {
                i12 = i15;
            }
        }
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < length; i18++) {
            int i19 = i18 - i13;
            int i21 = iArr[i18] * i19 * i19;
            if (i21 > i17) {
                i16 = i18;
                i17 = i21;
            }
        }
        if (i13 <= i16) {
            int i22 = i13;
            i13 = i16;
            i16 = i22;
        }
        if (i13 - i16 <= length / 16) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i23 = i13 - 1;
        int i24 = i23;
        int i25 = -1;
        while (i23 > i16) {
            int i26 = i23 - i16;
            int i27 = i26 * i26 * (i13 - i23) * (i12 - iArr[i23]);
            if (i27 > i25) {
                i24 = i23;
                i25 = i27;
            }
            i23--;
        }
        return i24 << 3;
    }

    @Override // com.google.zxing.AbstractC12595a
    /* renamed from: a */
    public C20666b mo45734a() throws NotFoundException {
        AbstractC12597c abstractC12597cM45735b = m45735b();
        int iM45740d = abstractC12597cM45735b.m45740d();
        int iM45737a = abstractC12597cM45735b.m45737a();
        C20666b c20666b = new C20666b(iM45740d, iM45737a);
        m66151d(iM45740d);
        int[] iArr = this.f60869c;
        for (int i11 = 1; i11 < 5; i11++) {
            byte[] bArrMo45739c = abstractC12597cM45735b.mo45739c((iM45737a * i11) / 5, this.f60868b);
            int i12 = (iM45740d << 2) / 5;
            for (int i13 = iM45740d / 5; i13 < i12; i13++) {
                int i14 = (bArrMo45739c[i13] & UByte.MAX_VALUE) >> 3;
                iArr[i14] = iArr[i14] + 1;
            }
        }
        int iM66150c = m66150c(iArr);
        byte[] bArrMo45738b = abstractC12597cM45735b.mo45738b();
        for (int i15 = 0; i15 < iM45737a; i15++) {
            int i16 = i15 * iM45740d;
            for (int i17 = 0; i17 < iM45740d; i17++) {
                if ((bArrMo45738b[i16 + i17] & UByte.MAX_VALUE) < iM66150c) {
                    c20666b.m66133m(i17, i15);
                }
            }
        }
        return c20666b;
    }

    /* renamed from: d */
    public final void m66151d(int i11) {
        if (this.f60868b.length < i11) {
            this.f60868b = new byte[i11];
        }
        for (int i12 = 0; i12 < 32; i12++) {
            this.f60869c[i12] = 0;
        }
    }
}
