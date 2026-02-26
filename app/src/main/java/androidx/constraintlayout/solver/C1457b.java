package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;
import p286i2.C15291a;

/* renamed from: androidx.constraintlayout.solver.b */
/* loaded from: classes.dex */
public class C1457b implements C1458c.a {

    /* renamed from: e */
    public a f5246e;

    /* renamed from: a */
    public SolverVariable f5242a = null;

    /* renamed from: b */
    public float f5243b = 0.0f;

    /* renamed from: c */
    public boolean f5244c = false;

    /* renamed from: d */
    public ArrayList f5245d = new ArrayList();

    /* renamed from: f */
    public boolean f5247f = false;

    /* renamed from: androidx.constraintlayout.solver.b$a */
    public interface a {
        /* renamed from: a */
        SolverVariable mo5933a(int i11);

        /* renamed from: b */
        void mo5934b();

        /* renamed from: c */
        void mo5935c(SolverVariable solverVariable, float f11, boolean z11);

        void clear();

        /* renamed from: d */
        float mo5936d(SolverVariable solverVariable);

        /* renamed from: e */
        float mo5937e(C1457b c1457b, boolean z11);

        /* renamed from: f */
        void mo5938f(SolverVariable solverVariable, float f11);

        /* renamed from: g */
        float mo5939g(SolverVariable solverVariable, boolean z11);

        /* renamed from: h */
        int mo5940h();

        /* renamed from: i */
        float mo5941i(int i11);

        /* renamed from: j */
        boolean mo5942j(SolverVariable solverVariable);

        /* renamed from: k */
        void mo5943k(float f11);
    }

    public C1457b() {
    }

    /* renamed from: A */
    public void m5944A(C1458c c1458c, SolverVariable solverVariable, boolean z11) {
        if (solverVariable.f5219g) {
            this.f5243b += solverVariable.f5218f * this.f5246e.mo5936d(solverVariable);
            this.f5246e.mo5939g(solverVariable, z11);
            if (z11) {
                solverVariable.m5928c(this);
            }
            if (C1458c.f5250t && this.f5246e.mo5940h() == 0) {
                this.f5247f = true;
                c1458c.f5256a = true;
            }
        }
    }

    /* renamed from: B */
    public void mo5945B(C1458c c1458c, C1457b c1457b, boolean z11) {
        this.f5243b += c1457b.f5243b * this.f5246e.mo5937e(c1457b, z11);
        if (z11) {
            c1457b.f5242a.m5928c(this);
        }
        if (C1458c.f5250t && this.f5242a != null && this.f5246e.mo5940h() == 0) {
            this.f5247f = true;
            c1458c.f5256a = true;
        }
    }

    /* renamed from: C */
    public void m5946C(C1458c c1458c, SolverVariable solverVariable, boolean z11) {
        if (solverVariable.f5226n) {
            float fMo5936d = this.f5246e.mo5936d(solverVariable);
            this.f5243b += solverVariable.f5228p * fMo5936d;
            this.f5246e.mo5939g(solverVariable, z11);
            if (z11) {
                solverVariable.m5928c(this);
            }
            this.f5246e.mo5935c(c1458c.f5269n.f45234d[solverVariable.f5227o], fMo5936d, z11);
            if (C1458c.f5250t && this.f5246e.mo5940h() == 0) {
                this.f5247f = true;
                c1458c.f5256a = true;
            }
        }
    }

    /* renamed from: D */
    public void m5947D(C1458c c1458c) {
        if (c1458c.f5262g.length == 0) {
            return;
        }
        boolean z11 = false;
        while (!z11) {
            int iMo5940h = this.f5246e.mo5940h();
            for (int i11 = 0; i11 < iMo5940h; i11++) {
                SolverVariable solverVariableMo5933a = this.f5246e.mo5933a(i11);
                if (solverVariableMo5933a.f5216d != -1 || solverVariableMo5933a.f5219g || solverVariableMo5933a.f5226n) {
                    this.f5245d.add(solverVariableMo5933a);
                }
            }
            int size = this.f5245d.size();
            if (size > 0) {
                for (int i12 = 0; i12 < size; i12++) {
                    SolverVariable solverVariable = (SolverVariable) this.f5245d.get(i12);
                    if (solverVariable.f5219g) {
                        m5944A(c1458c, solverVariable, true);
                    } else if (solverVariable.f5226n) {
                        m5946C(c1458c, solverVariable, true);
                    } else {
                        mo5945B(c1458c, c1458c.f5262g[solverVariable.f5216d], true);
                    }
                }
                this.f5245d.clear();
            } else {
                z11 = true;
            }
        }
        if (C1458c.f5250t && this.f5242a != null && this.f5246e.mo5940h() == 0) {
            this.f5247f = true;
            c1458c.f5256a = true;
        }
    }

    @Override // androidx.constraintlayout.solver.C1458c.a
    /* renamed from: a */
    public void mo5948a(C1458c.a aVar) {
        if (aVar instanceof C1457b) {
            C1457b c1457b = (C1457b) aVar;
            this.f5242a = null;
            this.f5246e.clear();
            for (int i11 = 0; i11 < c1457b.f5246e.mo5940h(); i11++) {
                this.f5246e.mo5935c(c1457b.f5246e.mo5933a(i11), c1457b.f5246e.mo5941i(i11), true);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.C1458c.a
    /* renamed from: b */
    public void mo5949b(SolverVariable solverVariable) {
        int i11 = solverVariable.f5217e;
        float f11 = 1.0f;
        if (i11 != 1) {
            if (i11 == 2) {
                f11 = 1000.0f;
            } else if (i11 == 3) {
                f11 = 1000000.0f;
            } else if (i11 == 4) {
                f11 = 1.0E9f;
            } else if (i11 == 5) {
                f11 = 1.0E12f;
            }
        }
        this.f5246e.mo5938f(solverVariable, f11);
    }

    @Override // androidx.constraintlayout.solver.C1458c.a
    /* renamed from: c */
    public SolverVariable mo5950c(C1458c c1458c, boolean[] zArr) {
        return m5970w(zArr, null);
    }

    @Override // androidx.constraintlayout.solver.C1458c.a
    public void clear() {
        this.f5246e.clear();
        this.f5242a = null;
        this.f5243b = 0.0f;
    }

    /* renamed from: d */
    public C1457b m5951d(C1458c c1458c, int i11) {
        this.f5246e.mo5938f(c1458c.m5994o(i11, "ep"), 1.0f);
        this.f5246e.mo5938f(c1458c.m5994o(i11, "em"), -1.0f);
        return this;
    }

    /* renamed from: e */
    public C1457b m5952e(SolverVariable solverVariable, int i11) {
        this.f5246e.mo5938f(solverVariable, i11);
        return this;
    }

    /* renamed from: f */
    public boolean m5953f(C1458c c1458c) {
        boolean z11;
        SolverVariable solverVariableM5954g = m5954g(c1458c);
        if (solverVariableM5954g == null) {
            z11 = true;
        } else {
            m5971x(solverVariableM5954g);
            z11 = false;
        }
        if (this.f5246e.mo5940h() == 0) {
            this.f5247f = true;
        }
        return z11;
    }

    /* renamed from: g */
    public SolverVariable m5954g(C1458c c1458c) {
        int iMo5940h = this.f5246e.mo5940h();
        SolverVariable solverVariable = null;
        SolverVariable solverVariable2 = null;
        boolean z11 = false;
        boolean z12 = false;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i11 = 0; i11 < iMo5940h; i11++) {
            float fMo5941i = this.f5246e.mo5941i(i11);
            SolverVariable solverVariableMo5933a = this.f5246e.mo5933a(i11);
            if (solverVariableMo5933a.f5222j == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f11 > fMo5941i) {
                    boolean zM5968u = m5968u(solverVariableMo5933a, c1458c);
                    z11 = zM5968u;
                    f11 = fMo5941i;
                    solverVariable = solverVariableMo5933a;
                } else if (!z11 && m5968u(solverVariableMo5933a, c1458c)) {
                    f11 = fMo5941i;
                    solverVariable = solverVariableMo5933a;
                    z11 = true;
                }
            } else if (solverVariable == null && fMo5941i < 0.0f) {
                if (solverVariable2 == null || f12 > fMo5941i) {
                    boolean zM5968u2 = m5968u(solverVariableMo5933a, c1458c);
                    z12 = zM5968u2;
                    f12 = fMo5941i;
                    solverVariable2 = solverVariableMo5933a;
                } else if (!z12 && m5968u(solverVariableMo5933a, c1458c)) {
                    f12 = fMo5941i;
                    solverVariable2 = solverVariableMo5933a;
                    z12 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.solver.C1458c.a
    public SolverVariable getKey() {
        return this.f5242a;
    }

    /* renamed from: h */
    public C1457b m5955h(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, float f11, SolverVariable solverVariable3, SolverVariable solverVariable4, int i12) {
        if (solverVariable2 == solverVariable3) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable4, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -2.0f);
            return this;
        }
        if (f11 == 0.5f) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            this.f5246e.mo5938f(solverVariable3, -1.0f);
            this.f5246e.mo5938f(solverVariable4, 1.0f);
            if (i11 > 0 || i12 > 0) {
                this.f5243b = (-i11) + i12;
                return this;
            }
        } else {
            if (f11 <= 0.0f) {
                this.f5246e.mo5938f(solverVariable, -1.0f);
                this.f5246e.mo5938f(solverVariable2, 1.0f);
                this.f5243b = i11;
                return this;
            }
            if (f11 >= 1.0f) {
                this.f5246e.mo5938f(solverVariable4, -1.0f);
                this.f5246e.mo5938f(solverVariable3, 1.0f);
                this.f5243b = -i12;
                return this;
            }
            float f12 = 1.0f - f11;
            this.f5246e.mo5938f(solverVariable, f12 * 1.0f);
            this.f5246e.mo5938f(solverVariable2, f12 * (-1.0f));
            this.f5246e.mo5938f(solverVariable3, (-1.0f) * f11);
            this.f5246e.mo5938f(solverVariable4, 1.0f * f11);
            if (i11 > 0 || i12 > 0) {
                this.f5243b = ((-i11) * f12) + (i12 * f11);
                return this;
            }
        }
        return this;
    }

    /* renamed from: i */
    public C1457b m5956i(SolverVariable solverVariable, int i11) {
        this.f5242a = solverVariable;
        float f11 = i11;
        solverVariable.f5218f = f11;
        this.f5243b = f11;
        this.f5247f = true;
        return this;
    }

    @Override // androidx.constraintlayout.solver.C1458c.a
    public boolean isEmpty() {
        return this.f5242a == null && this.f5243b == 0.0f && this.f5246e.mo5940h() == 0;
    }

    /* renamed from: j */
    public C1457b m5957j(SolverVariable solverVariable, SolverVariable solverVariable2, float f11) {
        this.f5246e.mo5938f(solverVariable, -1.0f);
        this.f5246e.mo5938f(solverVariable2, f11);
        return this;
    }

    /* renamed from: k */
    public C1457b m5958k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f11) {
        this.f5246e.mo5938f(solverVariable, -1.0f);
        this.f5246e.mo5938f(solverVariable2, 1.0f);
        this.f5246e.mo5938f(solverVariable3, f11);
        this.f5246e.mo5938f(solverVariable4, -f11);
        return this;
    }

    /* renamed from: l */
    public C1457b m5959l(float f11, float f12, float f13, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f5243b = 0.0f;
        if (f12 == 0.0f || f11 == f13) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            this.f5246e.mo5938f(solverVariable4, 1.0f);
            this.f5246e.mo5938f(solverVariable3, -1.0f);
            return this;
        }
        if (f11 == 0.0f) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            return this;
        }
        if (f13 == 0.0f) {
            this.f5246e.mo5938f(solverVariable3, 1.0f);
            this.f5246e.mo5938f(solverVariable4, -1.0f);
            return this;
        }
        float f14 = (f11 / f12) / (f13 / f12);
        this.f5246e.mo5938f(solverVariable, 1.0f);
        this.f5246e.mo5938f(solverVariable2, -1.0f);
        this.f5246e.mo5938f(solverVariable4, f14);
        this.f5246e.mo5938f(solverVariable3, -f14);
        return this;
    }

    /* renamed from: m */
    public C1457b m5960m(SolverVariable solverVariable, int i11) {
        if (i11 < 0) {
            this.f5243b = i11 * (-1);
            this.f5246e.mo5938f(solverVariable, 1.0f);
            return this;
        }
        this.f5243b = i11;
        this.f5246e.mo5938f(solverVariable, -1.0f);
        return this;
    }

    /* renamed from: n */
    public C1457b m5961n(SolverVariable solverVariable, SolverVariable solverVariable2, int i11) {
        boolean z11 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z11 = true;
            }
            this.f5243b = i11;
        }
        if (z11) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            return this;
        }
        this.f5246e.mo5938f(solverVariable, -1.0f);
        this.f5246e.mo5938f(solverVariable2, 1.0f);
        return this;
    }

    /* renamed from: o */
    public C1457b m5962o(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i11) {
        boolean z11 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z11 = true;
            }
            this.f5243b = i11;
        }
        if (z11) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            this.f5246e.mo5938f(solverVariable3, -1.0f);
            return this;
        }
        this.f5246e.mo5938f(solverVariable, -1.0f);
        this.f5246e.mo5938f(solverVariable2, 1.0f);
        this.f5246e.mo5938f(solverVariable3, 1.0f);
        return this;
    }

    /* renamed from: p */
    public C1457b m5963p(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i11) {
        boolean z11 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z11 = true;
            }
            this.f5243b = i11;
        }
        if (z11) {
            this.f5246e.mo5938f(solverVariable, 1.0f);
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            this.f5246e.mo5938f(solverVariable3, 1.0f);
            return this;
        }
        this.f5246e.mo5938f(solverVariable, -1.0f);
        this.f5246e.mo5938f(solverVariable2, 1.0f);
        this.f5246e.mo5938f(solverVariable3, -1.0f);
        return this;
    }

    /* renamed from: q */
    public C1457b m5964q(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f11) {
        this.f5246e.mo5938f(solverVariable3, 0.5f);
        this.f5246e.mo5938f(solverVariable4, 0.5f);
        this.f5246e.mo5938f(solverVariable, -0.5f);
        this.f5246e.mo5938f(solverVariable2, -0.5f);
        this.f5243b = -f11;
        return this;
    }

    /* renamed from: r */
    public void m5965r() {
        float f11 = this.f5243b;
        if (f11 < 0.0f) {
            this.f5243b = f11 * (-1.0f);
            this.f5246e.mo5934b();
        }
    }

    /* renamed from: s */
    public boolean m5966s() {
        SolverVariable solverVariable = this.f5242a;
        if (solverVariable != null) {
            return solverVariable.f5222j == SolverVariable.Type.UNRESTRICTED || this.f5243b >= 0.0f;
        }
        return false;
    }

    /* renamed from: t */
    public boolean m5967t(SolverVariable solverVariable) {
        return this.f5246e.mo5942j(solverVariable);
    }

    public String toString() {
        return m5973z();
    }

    /* renamed from: u */
    public final boolean m5968u(SolverVariable solverVariable, C1458c c1458c) {
        return solverVariable.f5225m <= 1;
    }

    /* renamed from: v */
    public SolverVariable m5969v(SolverVariable solverVariable) {
        return m5970w(null, solverVariable);
    }

    /* renamed from: w */
    public final SolverVariable m5970w(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int iMo5940h = this.f5246e.mo5940h();
        SolverVariable solverVariable2 = null;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < iMo5940h; i11++) {
            float fMo5941i = this.f5246e.mo5941i(i11);
            if (fMo5941i < 0.0f) {
                SolverVariable solverVariableMo5933a = this.f5246e.mo5933a(i11);
                if ((zArr == null || !zArr[solverVariableMo5933a.f5215c]) && solverVariableMo5933a != solverVariable && (((type = solverVariableMo5933a.f5222j) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fMo5941i < f11)) {
                    f11 = fMo5941i;
                    solverVariable2 = solverVariableMo5933a;
                }
            }
        }
        return solverVariable2;
    }

    /* renamed from: x */
    public void m5971x(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f5242a;
        if (solverVariable2 != null) {
            this.f5246e.mo5938f(solverVariable2, -1.0f);
            this.f5242a.f5216d = -1;
            this.f5242a = null;
        }
        float fMo5939g = this.f5246e.mo5939g(solverVariable, true) * (-1.0f);
        this.f5242a = solverVariable;
        if (fMo5939g == 1.0f) {
            return;
        }
        this.f5243b /= fMo5939g;
        this.f5246e.mo5943k(fMo5939g);
    }

    /* renamed from: y */
    public void m5972y() {
        this.f5242a = null;
        this.f5246e.clear();
        this.f5243b = 0.0f;
        this.f5247f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m5973z() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.C1457b.m5973z():java.lang.String");
    }

    public C1457b(C15291a c15291a) {
        this.f5246e = new C1456a(this, c15291a);
    }
}
