package t50;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* renamed from: t50.c */
/* loaded from: classes5.dex */
public final class C21770c {

    /* renamed from: a */
    public final C21768a f64206a;

    public C21770c(C21768a c21768a) {
        this.f64206a = c21768a;
    }

    /* renamed from: a */
    public void m69620a(int[] iArr, int i11) throws ReedSolomonException {
        C21769b c21769b = new C21769b(this.f64206a, iArr);
        int[] iArr2 = new int[i11];
        boolean z11 = true;
        for (int i12 = 0; i12 < i11; i12++) {
            C21768a c21768a = this.f64206a;
            int iM69612c = c21769b.m69612c(c21768a.m69602c(c21768a.m69603d() + i12));
            iArr2[(i11 - 1) - i12] = iM69612c;
            if (iM69612c != 0) {
                z11 = false;
            }
        }
        if (z11) {
            return;
        }
        C21769b[] c21769bArrM69623d = m69623d(this.f64206a.m69601b(i11, 1), new C21769b(this.f64206a, iArr2), i11);
        C21769b c21769b2 = c21769bArrM69623d[0];
        C21769b c21769b3 = c21769bArrM69623d[1];
        int[] iArrM69621b = m69621b(c21769b2);
        int[] iArrM69622c = m69622c(c21769b3, iArrM69621b);
        for (int i13 = 0; i13 < iArrM69621b.length; i13++) {
            int length = (iArr.length - 1) - this.f64206a.m69608i(iArrM69621b[i13]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = C21768a.m69600a(iArr[length], iArrM69622c[i13]);
        }
    }

    /* renamed from: b */
    public final int[] m69621b(C21769b c21769b) throws ReedSolomonException {
        int iM69615f = c21769b.m69615f();
        if (iM69615f == 1) {
            return new int[]{c21769b.m69613d(1)};
        }
        int[] iArr = new int[iM69615f];
        int i11 = 0;
        for (int i12 = 1; i12 < this.f64206a.m69605f() && i11 < iM69615f; i12++) {
            if (c21769b.m69612c(i12) == 0) {
                iArr[i11] = this.f64206a.m69607h(i12);
                i11++;
            }
        }
        if (i11 == iM69615f) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    /* renamed from: c */
    public final int[] m69622c(C21769b c21769b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            int iM69607h = this.f64206a.m69607h(iArr[i11]);
            int iM69609j = 1;
            for (int i12 = 0; i12 < length; i12++) {
                if (i11 != i12) {
                    int iM69609j2 = this.f64206a.m69609j(iArr[i12], iM69607h);
                    iM69609j = this.f64206a.m69609j(iM69609j, (iM69609j2 & 1) == 0 ? iM69609j2 | 1 : iM69609j2 & (-2));
                }
            }
            iArr2[i11] = this.f64206a.m69609j(c21769b.m69612c(iM69607h), this.f64206a.m69607h(iM69609j));
            if (this.f64206a.m69603d() != 0) {
                iArr2[i11] = this.f64206a.m69609j(iArr2[i11], iM69607h);
            }
        }
        return iArr2;
    }

    /* renamed from: d */
    public final C21769b[] m69623d(C21769b c21769b, C21769b c21769b2, int i11) throws ReedSolomonException {
        if (c21769b.m69615f() < c21769b2.m69615f()) {
            c21769b2 = c21769b;
            c21769b = c21769b2;
        }
        C21769b c21769bM69606g = this.f64206a.m69606g();
        C21769b c21769bM69604e = this.f64206a.m69604e();
        do {
            C21769b c21769b3 = c21769b2;
            c21769b2 = c21769b;
            c21769b = c21769b3;
            C21769b c21769b4 = c21769bM69604e;
            C21769b c21769b5 = c21769bM69606g;
            c21769bM69606g = c21769b4;
            if (c21769b.m69615f() < i11 / 2) {
                int iM69613d = c21769bM69606g.m69613d(0);
                if (iM69613d == 0) {
                    throw new ReedSolomonException("sigmaTilde(0) was zero");
                }
                int iM69607h = this.f64206a.m69607h(iM69613d);
                return new C21769b[]{c21769bM69606g.m69617h(iM69607h), c21769b.m69617h(iM69607h)};
            }
            if (c21769b.m69616g()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            C21769b c21769bM69606g2 = this.f64206a.m69606g();
            int iM69607h2 = this.f64206a.m69607h(c21769b.m69613d(c21769b.m69615f()));
            while (c21769b2.m69615f() >= c21769b.m69615f() && !c21769b2.m69616g()) {
                int iM69615f = c21769b2.m69615f() - c21769b.m69615f();
                int iM69609j = this.f64206a.m69609j(c21769b2.m69613d(c21769b2.m69615f()), iM69607h2);
                c21769bM69606g2 = c21769bM69606g2.m69610a(this.f64206a.m69601b(iM69615f, iM69609j));
                c21769b2 = c21769b2.m69610a(c21769b.m69619j(iM69615f, iM69609j));
            }
            c21769bM69604e = c21769bM69606g2.m69618i(c21769bM69606g).m69610a(c21769b5);
        } while (c21769b2.m69615f() < c21769b.m69615f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }
}
