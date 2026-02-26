package r50;

import com.google.zxing.NotFoundException;

/* renamed from: r50.e */
/* loaded from: classes5.dex */
public final class C20669e extends AbstractC20672h {
    @Override // r50.AbstractC20672h
    /* renamed from: c */
    public C20666b mo66147c(C20666b c20666b, int i11, int i12, C20674j c20674j) throws NotFoundException {
        if (i11 <= 0 || i12 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        C20666b c20666b2 = new C20666b(i11, i12);
        int i13 = i11 * 2;
        float[] fArr = new float[i13];
        for (int i14 = 0; i14 < i12; i14++) {
            float f11 = i14 + 0.5f;
            for (int i15 = 0; i15 < i13; i15 += 2) {
                fArr[i15] = (i15 / 2) + 0.5f;
                fArr[i15 + 1] = f11;
            }
            c20674j.m66163f(fArr);
            AbstractC20672h.m66152a(c20666b, fArr);
            for (int i16 = 0; i16 < i13; i16 += 2) {
                try {
                    if (c20666b.m66128e((int) fArr[i16], (int) fArr[i16 + 1])) {
                        c20666b2.m66133m(i16 / 2, i14);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return c20666b2;
    }
}
