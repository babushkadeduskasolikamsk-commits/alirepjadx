package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.C1457b;
import java.util.Arrays;
import p286i2.C15291a;

/* renamed from: androidx.constraintlayout.solver.a */
/* loaded from: classes.dex */
public class C1456a implements C1457b.a {

    /* renamed from: l */
    public static float f5230l = 0.001f;

    /* renamed from: b */
    public final C1457b f5232b;

    /* renamed from: c */
    public final C15291a f5233c;

    /* renamed from: a */
    public int f5231a = 0;

    /* renamed from: d */
    public int f5234d = 8;

    /* renamed from: e */
    public SolverVariable f5235e = null;

    /* renamed from: f */
    public int[] f5236f = new int[8];

    /* renamed from: g */
    public int[] f5237g = new int[8];

    /* renamed from: h */
    public float[] f5238h = new float[8];

    /* renamed from: i */
    public int f5239i = -1;

    /* renamed from: j */
    public int f5240j = -1;

    /* renamed from: k */
    public boolean f5241k = false;

    public C1456a(C1457b c1457b, C15291a c15291a) {
        this.f5232b = c1457b;
        this.f5233c = c15291a;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: a */
    public SolverVariable mo5933a(int i11) {
        int i12 = this.f5239i;
        for (int i13 = 0; i12 != -1 && i13 < this.f5231a; i13++) {
            if (i13 == i11) {
                return this.f5233c.f45234d[this.f5236f[i12]];
            }
            i12 = this.f5237g[i12];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: b */
    public void mo5934b() {
        int i11 = this.f5239i;
        for (int i12 = 0; i11 != -1 && i12 < this.f5231a; i12++) {
            float[] fArr = this.f5238h;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f5237g[i11];
        }
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: c */
    public void mo5935c(SolverVariable solverVariable, float f11, boolean z11) {
        float f12 = f5230l;
        if (f11 <= (-f12) || f11 >= f12) {
            int i11 = this.f5239i;
            if (i11 == -1) {
                this.f5239i = 0;
                this.f5238h[0] = f11;
                this.f5236f[0] = solverVariable.f5215c;
                this.f5237g[0] = -1;
                solverVariable.f5225m++;
                solverVariable.m5927a(this.f5232b);
                this.f5231a++;
                if (this.f5241k) {
                    return;
                }
                int i12 = this.f5240j + 1;
                this.f5240j = i12;
                int[] iArr = this.f5236f;
                if (i12 >= iArr.length) {
                    this.f5241k = true;
                    this.f5240j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i13 = -1;
            for (int i14 = 0; i11 != -1 && i14 < this.f5231a; i14++) {
                int i15 = this.f5236f[i11];
                int i16 = solverVariable.f5215c;
                if (i15 == i16) {
                    float[] fArr = this.f5238h;
                    float f13 = fArr[i11] + f11;
                    float f14 = f5230l;
                    if (f13 > (-f14) && f13 < f14) {
                        f13 = 0.0f;
                    }
                    fArr[i11] = f13;
                    if (f13 == 0.0f) {
                        if (i11 == this.f5239i) {
                            this.f5239i = this.f5237g[i11];
                        } else {
                            int[] iArr2 = this.f5237g;
                            iArr2[i13] = iArr2[i11];
                        }
                        if (z11) {
                            solverVariable.m5928c(this.f5232b);
                        }
                        if (this.f5241k) {
                            this.f5240j = i11;
                        }
                        solverVariable.f5225m--;
                        this.f5231a--;
                        return;
                    }
                    return;
                }
                if (i15 < i16) {
                    i13 = i11;
                }
                i11 = this.f5237g[i11];
            }
            int length = this.f5240j;
            int i17 = length + 1;
            if (this.f5241k) {
                int[] iArr3 = this.f5236f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i17;
            }
            int[] iArr4 = this.f5236f;
            if (length >= iArr4.length && this.f5231a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f5236f;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        length = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.f5236f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i19 = this.f5234d * 2;
                this.f5234d = i19;
                this.f5241k = false;
                this.f5240j = length - 1;
                this.f5238h = Arrays.copyOf(this.f5238h, i19);
                this.f5236f = Arrays.copyOf(this.f5236f, this.f5234d);
                this.f5237g = Arrays.copyOf(this.f5237g, this.f5234d);
            }
            this.f5236f[length] = solverVariable.f5215c;
            this.f5238h[length] = f11;
            if (i13 != -1) {
                int[] iArr7 = this.f5237g;
                iArr7[length] = iArr7[i13];
                iArr7[i13] = length;
            } else {
                this.f5237g[length] = this.f5239i;
                this.f5239i = length;
            }
            solverVariable.f5225m++;
            solverVariable.m5927a(this.f5232b);
            this.f5231a++;
            if (!this.f5241k) {
                this.f5240j++;
            }
            int i21 = this.f5240j;
            int[] iArr8 = this.f5236f;
            if (i21 >= iArr8.length) {
                this.f5241k = true;
                this.f5240j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    public final void clear() {
        int i11 = this.f5239i;
        for (int i12 = 0; i11 != -1 && i12 < this.f5231a; i12++) {
            SolverVariable solverVariable = this.f5233c.f45234d[this.f5236f[i11]];
            if (solverVariable != null) {
                solverVariable.m5928c(this.f5232b);
            }
            i11 = this.f5237g[i11];
        }
        this.f5239i = -1;
        this.f5240j = -1;
        this.f5241k = false;
        this.f5231a = 0;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: d */
    public final float mo5936d(SolverVariable solverVariable) {
        int i11 = this.f5239i;
        for (int i12 = 0; i11 != -1 && i12 < this.f5231a; i12++) {
            if (this.f5236f[i11] == solverVariable.f5215c) {
                return this.f5238h[i11];
            }
            i11 = this.f5237g[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: e */
    public float mo5937e(C1457b c1457b, boolean z11) {
        float fMo5936d = mo5936d(c1457b.f5242a);
        mo5939g(c1457b.f5242a, z11);
        C1457b.a aVar = c1457b.f5246e;
        int iMo5940h = aVar.mo5940h();
        for (int i11 = 0; i11 < iMo5940h; i11++) {
            SolverVariable solverVariableMo5933a = aVar.mo5933a(i11);
            mo5935c(solverVariableMo5933a, aVar.mo5936d(solverVariableMo5933a) * fMo5936d, z11);
        }
        return fMo5936d;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: f */
    public final void mo5938f(SolverVariable solverVariable, float f11) {
        if (f11 == 0.0f) {
            mo5939g(solverVariable, true);
            return;
        }
        int i11 = this.f5239i;
        if (i11 == -1) {
            this.f5239i = 0;
            this.f5238h[0] = f11;
            this.f5236f[0] = solverVariable.f5215c;
            this.f5237g[0] = -1;
            solverVariable.f5225m++;
            solverVariable.m5927a(this.f5232b);
            this.f5231a++;
            if (this.f5241k) {
                return;
            }
            int i12 = this.f5240j + 1;
            this.f5240j = i12;
            int[] iArr = this.f5236f;
            if (i12 >= iArr.length) {
                this.f5241k = true;
                this.f5240j = iArr.length - 1;
                return;
            }
            return;
        }
        int i13 = -1;
        for (int i14 = 0; i11 != -1 && i14 < this.f5231a; i14++) {
            int i15 = this.f5236f[i11];
            int i16 = solverVariable.f5215c;
            if (i15 == i16) {
                this.f5238h[i11] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i11;
            }
            i11 = this.f5237g[i11];
        }
        int length = this.f5240j;
        int i17 = length + 1;
        if (this.f5241k) {
            int[] iArr2 = this.f5236f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i17;
        }
        int[] iArr3 = this.f5236f;
        if (length >= iArr3.length && this.f5231a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f5236f;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    length = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.f5236f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i19 = this.f5234d * 2;
            this.f5234d = i19;
            this.f5241k = false;
            this.f5240j = length - 1;
            this.f5238h = Arrays.copyOf(this.f5238h, i19);
            this.f5236f = Arrays.copyOf(this.f5236f, this.f5234d);
            this.f5237g = Arrays.copyOf(this.f5237g, this.f5234d);
        }
        this.f5236f[length] = solverVariable.f5215c;
        this.f5238h[length] = f11;
        if (i13 != -1) {
            int[] iArr6 = this.f5237g;
            iArr6[length] = iArr6[i13];
            iArr6[i13] = length;
        } else {
            this.f5237g[length] = this.f5239i;
            this.f5239i = length;
        }
        solverVariable.f5225m++;
        solverVariable.m5927a(this.f5232b);
        int i21 = this.f5231a + 1;
        this.f5231a = i21;
        if (!this.f5241k) {
            this.f5240j++;
        }
        int[] iArr7 = this.f5236f;
        if (i21 >= iArr7.length) {
            this.f5241k = true;
        }
        if (this.f5240j >= iArr7.length) {
            this.f5241k = true;
            this.f5240j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: g */
    public final float mo5939g(SolverVariable solverVariable, boolean z11) {
        if (this.f5235e == solverVariable) {
            this.f5235e = null;
        }
        int i11 = this.f5239i;
        if (i11 == -1) {
            return 0.0f;
        }
        int i12 = 0;
        int i13 = -1;
        while (i11 != -1 && i12 < this.f5231a) {
            if (this.f5236f[i11] == solverVariable.f5215c) {
                if (i11 == this.f5239i) {
                    this.f5239i = this.f5237g[i11];
                } else {
                    int[] iArr = this.f5237g;
                    iArr[i13] = iArr[i11];
                }
                if (z11) {
                    solverVariable.m5928c(this.f5232b);
                }
                solverVariable.f5225m--;
                this.f5231a--;
                this.f5236f[i11] = -1;
                if (this.f5241k) {
                    this.f5240j = i11;
                }
                return this.f5238h[i11];
            }
            i12++;
            i13 = i11;
            i11 = this.f5237g[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: h */
    public int mo5940h() {
        return this.f5231a;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: i */
    public float mo5941i(int i11) {
        int i12 = this.f5239i;
        for (int i13 = 0; i12 != -1 && i13 < this.f5231a; i13++) {
            if (i13 == i11) {
                return this.f5238h[i12];
            }
            i12 = this.f5237g[i12];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: j */
    public boolean mo5942j(SolverVariable solverVariable) {
        int i11 = this.f5239i;
        if (i11 == -1) {
            return false;
        }
        for (int i12 = 0; i11 != -1 && i12 < this.f5231a; i12++) {
            if (this.f5236f[i11] == solverVariable.f5215c) {
                return true;
            }
            i11 = this.f5237g[i11];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.C1457b.a
    /* renamed from: k */
    public void mo5943k(float f11) {
        int i11 = this.f5239i;
        for (int i12 = 0; i11 != -1 && i12 < this.f5231a; i12++) {
            float[] fArr = this.f5238h;
            fArr[i11] = fArr[i11] / f11;
            i11 = this.f5237g[i11];
        }
    }

    public String toString() {
        int i11 = this.f5239i;
        String str = "";
        for (int i12 = 0; i11 != -1 && i12 < this.f5231a; i12++) {
            str = ((str + " -> ") + this.f5238h[i11] + " : ") + this.f5233c.f45234d[this.f5236f[i11]];
            i11 = this.f5237g[i11];
        }
        return str;
    }
}
