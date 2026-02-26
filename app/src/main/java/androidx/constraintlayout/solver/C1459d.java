package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.C1457b;
import java.util.Arrays;
import java.util.Comparator;
import p286i2.C15291a;

/* renamed from: androidx.constraintlayout.solver.d */
/* loaded from: classes.dex */
public class C1459d extends C1457b {

    /* renamed from: g */
    public int f5274g;

    /* renamed from: h */
    public SolverVariable[] f5275h;

    /* renamed from: i */
    public SolverVariable[] f5276i;

    /* renamed from: j */
    public int f5277j;

    /* renamed from: k */
    public b f5278k;

    /* renamed from: l */
    public C15291a f5279l;

    /* renamed from: androidx.constraintlayout.solver.d$a */
    /* loaded from: classes3.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f5215c - solverVariable2.f5215c;
        }
    }

    /* renamed from: androidx.constraintlayout.solver.d$b */
    public class b implements Comparable {

        /* renamed from: a */
        public SolverVariable f5281a;

        /* renamed from: b */
        public C1459d f5282b;

        public b(C1459d c1459d) {
            this.f5282b = c1459d;
        }

        /* renamed from: a */
        public boolean m6008a(SolverVariable solverVariable, float f11) {
            boolean z11 = true;
            if (!this.f5281a.f5213a) {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f12 = solverVariable.f5221i[i11];
                    if (f12 != 0.0f) {
                        float f13 = f12 * f11;
                        if (Math.abs(f13) < 1.0E-4f) {
                            f13 = 0.0f;
                        }
                        this.f5281a.f5221i[i11] = f13;
                    } else {
                        this.f5281a.f5221i[i11] = 0.0f;
                    }
                }
                return true;
            }
            for (int i12 = 0; i12 < 9; i12++) {
                float[] fArr = this.f5281a.f5221i;
                float f14 = fArr[i12] + (solverVariable.f5221i[i12] * f11);
                fArr[i12] = f14;
                if (Math.abs(f14) < 1.0E-4f) {
                    this.f5281a.f5221i[i12] = 0.0f;
                } else {
                    z11 = false;
                }
            }
            if (z11) {
                C1459d.this.m6006G(this.f5281a);
            }
            return false;
        }

        /* renamed from: b */
        public void m6009b(SolverVariable solverVariable) {
            this.f5281a = solverVariable;
        }

        /* renamed from: c */
        public final boolean m6010c() {
            for (int i11 = 8; i11 >= 0; i11--) {
                float f11 = this.f5281a.f5221i[i11];
                if (f11 > 0.0f) {
                    return false;
                }
                if (f11 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f5281a.f5215c - ((SolverVariable) obj).f5215c;
        }

        /* renamed from: e */
        public final boolean m6011e(SolverVariable solverVariable) {
            int i11 = 8;
            while (true) {
                if (i11 < 0) {
                    break;
                }
                float f11 = solverVariable.f5221i[i11];
                float f12 = this.f5281a.f5221i[i11];
                if (f12 == f11) {
                    i11--;
                } else if (f12 < f11) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: i */
        public void m6012i() {
            Arrays.fill(this.f5281a.f5221i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f5281a != null) {
                for (int i11 = 0; i11 < 9; i11++) {
                    str = str + this.f5281a.f5221i[i11] + " ";
                }
            }
            return str + "] " + this.f5281a;
        }
    }

    public C1459d(C15291a c15291a) {
        super(c15291a);
        this.f5274g = 128;
        this.f5275h = new SolverVariable[128];
        this.f5276i = new SolverVariable[128];
        this.f5277j = 0;
        this.f5278k = new b(this);
        this.f5279l = c15291a;
    }

    @Override // androidx.constraintlayout.solver.C1457b
    /* renamed from: B */
    public void mo5945B(C1458c c1458c, C1457b c1457b, boolean z11) {
        SolverVariable solverVariable = c1457b.f5242a;
        if (solverVariable == null) {
            return;
        }
        C1457b.a aVar = c1457b.f5246e;
        int iMo5940h = aVar.mo5940h();
        for (int i11 = 0; i11 < iMo5940h; i11++) {
            SolverVariable solverVariableMo5933a = aVar.mo5933a(i11);
            float fMo5941i = aVar.mo5941i(i11);
            this.f5278k.m6009b(solverVariableMo5933a);
            if (this.f5278k.m6008a(solverVariable, fMo5941i)) {
                m6005F(solverVariableMo5933a);
            }
            this.f5243b += c1457b.f5243b * fMo5941i;
        }
        m6006G(solverVariable);
    }

    /* renamed from: F */
    public final void m6005F(SolverVariable solverVariable) {
        int i11;
        int i12 = this.f5277j + 1;
        SolverVariable[] solverVariableArr = this.f5275h;
        if (i12 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f5275h = solverVariableArr2;
            this.f5276i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f5275h;
        int i13 = this.f5277j;
        solverVariableArr3[i13] = solverVariable;
        int i14 = i13 + 1;
        this.f5277j = i14;
        if (i14 > 1 && solverVariableArr3[i13].f5215c > solverVariable.f5215c) {
            int i15 = 0;
            while (true) {
                i11 = this.f5277j;
                if (i15 >= i11) {
                    break;
                }
                this.f5276i[i15] = this.f5275h[i15];
                i15++;
            }
            Arrays.sort(this.f5276i, 0, i11, new a());
            for (int i16 = 0; i16 < this.f5277j; i16++) {
                this.f5275h[i16] = this.f5276i[i16];
            }
        }
        solverVariable.f5213a = true;
        solverVariable.m5927a(this);
    }

    /* renamed from: G */
    public final void m6006G(SolverVariable solverVariable) {
        int i11 = 0;
        while (i11 < this.f5277j) {
            if (this.f5275h[i11] == solverVariable) {
                while (true) {
                    int i12 = this.f5277j;
                    if (i11 >= i12 - 1) {
                        this.f5277j = i12 - 1;
                        solverVariable.f5213a = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f5275h;
                        int i13 = i11 + 1;
                        solverVariableArr[i11] = solverVariableArr[i13];
                        i11 = i13;
                    }
                }
            } else {
                i11++;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.C1457b, androidx.constraintlayout.solver.C1458c.a
    /* renamed from: b */
    public void mo5949b(SolverVariable solverVariable) {
        this.f5278k.m6009b(solverVariable);
        this.f5278k.m6012i();
        solverVariable.f5221i[solverVariable.f5217e] = 1.0f;
        m6005F(solverVariable);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // androidx.constraintlayout.solver.C1457b, androidx.constraintlayout.solver.C1458c.a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.constraintlayout.solver.SolverVariable mo5950c(androidx.constraintlayout.solver.C1458c r5, boolean[] r6) {
        /*
            r4 = this;
            r5 = -1
            r0 = 0
            r1 = -1
        L3:
            int r2 = r4.f5277j
            if (r0 >= r2) goto L32
            androidx.constraintlayout.solver.SolverVariable[] r2 = r4.f5275h
            r2 = r2[r0]
            int r3 = r2.f5215c
            boolean r3 = r6[r3]
            if (r3 == 0) goto L12
            goto L2f
        L12:
            androidx.constraintlayout.solver.d$b r3 = r4.f5278k
            r3.m6009b(r2)
            if (r1 != r5) goto L22
            androidx.constraintlayout.solver.d$b r2 = r4.f5278k
            boolean r2 = r2.m6010c()
            if (r2 == 0) goto L2f
            goto L2e
        L22:
            androidx.constraintlayout.solver.d$b r2 = r4.f5278k
            androidx.constraintlayout.solver.SolverVariable[] r3 = r4.f5275h
            r3 = r3[r1]
            boolean r2 = r2.m6011e(r3)
            if (r2 == 0) goto L2f
        L2e:
            r1 = r0
        L2f:
            int r0 = r0 + 1
            goto L3
        L32:
            if (r1 != r5) goto L36
            r5 = 0
            return r5
        L36:
            androidx.constraintlayout.solver.SolverVariable[] r5 = r4.f5275h
            r5 = r5[r1]
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.C1459d.mo5950c(androidx.constraintlayout.solver.c, boolean[]):androidx.constraintlayout.solver.SolverVariable");
    }

    @Override // androidx.constraintlayout.solver.C1457b, androidx.constraintlayout.solver.C1458c.a
    public void clear() {
        this.f5277j = 0;
        this.f5243b = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.C1457b, androidx.constraintlayout.solver.C1458c.a
    public boolean isEmpty() {
        return this.f5277j == 0;
    }

    @Override // androidx.constraintlayout.solver.C1457b
    public String toString() {
        String str = " goal -> (" + this.f5243b + ") : ";
        for (int i11 = 0; i11 < this.f5277j; i11++) {
            this.f5278k.m6009b(this.f5275h[i11]);
            str = str + this.f5278k + " ";
        }
        return str;
    }
}
