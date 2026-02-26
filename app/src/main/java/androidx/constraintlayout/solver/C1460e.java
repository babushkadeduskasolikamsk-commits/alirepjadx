package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.C1457b;
import java.util.Arrays;
import p286i2.C15291a;

/* renamed from: androidx.constraintlayout.solver.e */
/* loaded from: classes3.dex */
public class C1460e implements C1457b.a {

    /* renamed from: n */
    public static float f5284n = 0.001f;

    /* renamed from: a */
    public final int f5285a = -1;

    /* renamed from: b */
    public int f5286b = 16;

    /* renamed from: c */
    public int f5287c = 16;

    /* renamed from: d */
    public int[] f5288d = new int[16];

    /* renamed from: e */
    public int[] f5289e = new int[16];

    /* renamed from: f */
    public int[] f5290f = new int[16];

    /* renamed from: g */
    public float[] f5291g = new float[16];

    /* renamed from: h */
    public int[] f5292h = new int[16];

    /* renamed from: i */
    public int[] f5293i = new int[16];

    /* renamed from: j */
    public int f5294j = 0;

    /* renamed from: k */
    public int f5295k = -1;

    /* renamed from: l */
    public final C1457b f5296l;

    /* renamed from: m */
    public final C15291a f5297m;

    public C1460e(C1457b c1457b, C15291a c15291a) {
        this.f5296l = c1457b;
        this.f5297m = c15291a;
        clear();
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: a */
    public SolverVariable mo5933a(int i11) {
        int i12 = this.f5294j;
        if (i12 == 0) {
            return null;
        }
        int i13 = this.f5295k;
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 == i11 && i13 != -1) {
                return this.f5297m.f45234d[this.f5290f[i13]];
            }
            i13 = this.f5293i[i13];
            if (i13 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: b */
    public void mo5934b() {
        int i11 = this.f5294j;
        int i12 = this.f5295k;
        for (int i13 = 0; i13 < i11; i13++) {
            float[] fArr = this.f5291g;
            fArr[i12] = fArr[i12] * (-1.0f);
            i12 = this.f5293i[i12];
            if (i12 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: c */
    public void mo5935c(SolverVariable solverVariable, float f11, boolean z11) {
        float f12 = f5284n;
        if (f11 <= (-f12) || f11 >= f12) {
            int iM6017p = m6017p(solverVariable);
            if (iM6017p == -1) {
                mo5938f(solverVariable, f11);
                return;
            }
            float[] fArr = this.f5291g;
            float f13 = fArr[iM6017p] + f11;
            fArr[iM6017p] = f13;
            float f14 = f5284n;
            if (f13 <= (-f14) || f13 >= f14) {
                return;
            }
            fArr[iM6017p] = 0.0f;
            mo5939g(solverVariable, z11);
        }
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    public void clear() {
        int i11 = this.f5294j;
        for (int i12 = 0; i12 < i11; i12++) {
            SolverVariable solverVariableMo5933a = mo5933a(i12);
            if (solverVariableMo5933a != null) {
                solverVariableMo5933a.m5928c(this.f5296l);
            }
        }
        for (int i13 = 0; i13 < this.f5286b; i13++) {
            this.f5290f[i13] = -1;
            this.f5289e[i13] = -1;
        }
        for (int i14 = 0; i14 < this.f5287c; i14++) {
            this.f5288d[i14] = -1;
        }
        this.f5294j = 0;
        this.f5295k = -1;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: d */
    public float mo5936d(SolverVariable solverVariable) {
        int iM6017p = m6017p(solverVariable);
        if (iM6017p != -1) {
            return this.f5291g[iM6017p];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: e */
    public float mo5937e(C1457b c1457b, boolean z11) {
        float fMo5936d = mo5936d(c1457b.f5242a);
        mo5939g(c1457b.f5242a, z11);
        C1460e c1460e = (C1460e) c1457b.f5246e;
        int iMo5940h = c1460e.mo5940h();
        int i11 = 0;
        int i12 = 0;
        while (i11 < iMo5940h) {
            int i13 = c1460e.f5290f[i12];
            if (i13 != -1) {
                mo5935c(this.f5297m.f45234d[i13], c1460e.f5291g[i12] * fMo5936d, z11);
                i11++;
            }
            i12++;
        }
        return fMo5936d;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: f */
    public void mo5938f(SolverVariable solverVariable, float f11) {
        float f12 = f5284n;
        if (f11 > (-f12) && f11 < f12) {
            mo5939g(solverVariable, true);
            return;
        }
        if (this.f5294j == 0) {
            m6014m(0, solverVariable, f11);
            m6013l(solverVariable, 0);
            this.f5295k = 0;
            return;
        }
        int iM6017p = m6017p(solverVariable);
        if (iM6017p != -1) {
            this.f5291g[iM6017p] = f11;
            return;
        }
        if (this.f5294j + 1 >= this.f5286b) {
            m6016o();
        }
        int i11 = this.f5294j;
        int i12 = this.f5295k;
        int i13 = -1;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = this.f5290f[i12];
            int i16 = solverVariable.f5215c;
            if (i15 == i16) {
                this.f5291g[i12] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i12;
            }
            i12 = this.f5293i[i12];
            if (i12 == -1) {
                break;
            }
        }
        m6018q(i13, solverVariable, f11);
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: g */
    public float mo5939g(SolverVariable solverVariable, boolean z11) {
        int iM6017p = m6017p(solverVariable);
        if (iM6017p == -1) {
            return 0.0f;
        }
        m6019r(solverVariable);
        float f11 = this.f5291g[iM6017p];
        if (this.f5295k == iM6017p) {
            this.f5295k = this.f5293i[iM6017p];
        }
        this.f5290f[iM6017p] = -1;
        int[] iArr = this.f5292h;
        int i11 = iArr[iM6017p];
        if (i11 != -1) {
            int[] iArr2 = this.f5293i;
            iArr2[i11] = iArr2[iM6017p];
        }
        int i12 = this.f5293i[iM6017p];
        if (i12 != -1) {
            iArr[i12] = iArr[iM6017p];
        }
        this.f5294j--;
        solverVariable.f5225m--;
        if (z11) {
            solverVariable.m5928c(this.f5296l);
        }
        return f11;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: h */
    public int mo5940h() {
        return this.f5294j;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: i */
    public float mo5941i(int i11) {
        int i12 = this.f5294j;
        int i13 = this.f5295k;
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 == i11) {
                return this.f5291g[i13];
            }
            i13 = this.f5293i[i13];
            if (i13 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: j */
    public boolean mo5942j(SolverVariable solverVariable) {
        return m6017p(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: k */
    public void mo5943k(float f11) {
        int i11 = this.f5294j;
        int i12 = this.f5295k;
        for (int i13 = 0; i13 < i11; i13++) {
            float[] fArr = this.f5291g;
            fArr[i12] = fArr[i12] / f11;
            i12 = this.f5293i[i12];
            if (i12 == -1) {
                return;
            }
        }
    }

    /* renamed from: l */
    public final void m6013l(SolverVariable solverVariable, int i11) {
        int[] iArr;
        int i12 = solverVariable.f5215c % this.f5287c;
        int[] iArr2 = this.f5288d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            iArr2[i12] = i11;
        } else {
            while (true) {
                iArr = this.f5289e;
                int i14 = iArr[i13];
                if (i14 == -1) {
                    break;
                } else {
                    i13 = i14;
                }
            }
            iArr[i13] = i11;
        }
        this.f5289e[i11] = -1;
    }

    /* renamed from: m */
    public final void m6014m(int i11, SolverVariable solverVariable, float f11) {
        this.f5290f[i11] = solverVariable.f5215c;
        this.f5291g[i11] = f11;
        this.f5292h[i11] = -1;
        this.f5293i[i11] = -1;
        solverVariable.m5927a(this.f5296l);
        solverVariable.f5225m++;
        this.f5294j++;
    }

    /* renamed from: n */
    public final int m6015n() {
        for (int i11 = 0; i11 < this.f5286b; i11++) {
            if (this.f5290f[i11] == -1) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: o */
    public final void m6016o() {
        int i11 = this.f5286b * 2;
        this.f5290f = Arrays.copyOf(this.f5290f, i11);
        this.f5291g = Arrays.copyOf(this.f5291g, i11);
        this.f5292h = Arrays.copyOf(this.f5292h, i11);
        this.f5293i = Arrays.copyOf(this.f5293i, i11);
        this.f5289e = Arrays.copyOf(this.f5289e, i11);
        for (int i12 = this.f5286b; i12 < i11; i12++) {
            this.f5290f[i12] = -1;
            this.f5289e[i12] = -1;
        }
        this.f5286b = i11;
    }

    /* renamed from: p */
    public int m6017p(SolverVariable solverVariable) {
        if (this.f5294j != 0 && solverVariable != null) {
            int i11 = solverVariable.f5215c;
            int i12 = this.f5288d[i11 % this.f5287c];
            if (i12 == -1) {
                return -1;
            }
            if (this.f5290f[i12] == i11) {
                return i12;
            }
            do {
                i12 = this.f5289e[i12];
                if (i12 == -1) {
                    break;
                }
            } while (this.f5290f[i12] != i11);
            if (i12 != -1 && this.f5290f[i12] == i11) {
                return i12;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public final void m6018q(int i11, SolverVariable solverVariable, float f11) {
        int iM6015n = m6015n();
        m6014m(iM6015n, solverVariable, f11);
        if (i11 != -1) {
            this.f5292h[iM6015n] = i11;
            int[] iArr = this.f5293i;
            iArr[iM6015n] = iArr[i11];
            iArr[i11] = iM6015n;
        } else {
            this.f5292h[iM6015n] = -1;
            if (this.f5294j > 0) {
                this.f5293i[iM6015n] = this.f5295k;
                this.f5295k = iM6015n;
            } else {
                this.f5293i[iM6015n] = -1;
            }
        }
        int i12 = this.f5293i[iM6015n];
        if (i12 != -1) {
            this.f5292h[i12] = iM6015n;
        }
        m6013l(solverVariable, iM6015n);
    }

    /* renamed from: r */
    public final void m6019r(SolverVariable solverVariable) {
        int[] iArr;
        int i11;
        int i12 = solverVariable.f5215c;
        int i13 = i12 % this.f5287c;
        int[] iArr2 = this.f5288d;
        int i14 = iArr2[i13];
        if (i14 == -1) {
            return;
        }
        if (this.f5290f[i14] == i12) {
            int[] iArr3 = this.f5289e;
            iArr2[i13] = iArr3[i14];
            iArr3[i14] = -1;
            return;
        }
        while (true) {
            iArr = this.f5289e;
            i11 = iArr[i14];
            if (i11 == -1 || this.f5290f[i11] == i12) {
                break;
            } else {
                i14 = i11;
            }
        }
        if (i11 == -1 || this.f5290f[i11] != i12) {
            return;
        }
        iArr[i14] = iArr[i11];
        iArr[i11] = -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i11 = this.f5294j;
        for (int i12 = 0; i12 < i11; i12++) {
            SolverVariable solverVariableMo5933a = mo5933a(i12);
            if (solverVariableMo5933a != null) {
                String str2 = str + solverVariableMo5933a + " = " + mo5941i(i12) + " ";
                int iM6017p = m6017p(solverVariableMo5933a);
                String str3 = str2 + "[p: ";
                String str4 = (this.f5292h[iM6017p] != -1 ? str3 + this.f5297m.f45234d[this.f5290f[this.f5292h[iM6017p]]] : str3 + "none") + ", n: ";
                str = (this.f5293i[iM6017p] != -1 ? str4 + this.f5297m.f45234d[this.f5290f[this.f5293i[iM6017p]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
