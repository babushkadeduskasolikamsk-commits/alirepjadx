package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.widgets.f */
/* loaded from: classes.dex */
public class C1483f extends ConstraintWidget {

    /* renamed from: N0 */
    public float f5578N0 = -1.0f;

    /* renamed from: O0 */
    public int f5579O0 = -1;

    /* renamed from: P0 */
    public int f5580P0 = -1;

    /* renamed from: Q0 */
    public ConstraintAnchor f5581Q0 = this.f5329K;

    /* renamed from: R0 */
    public int f5582R0 = 0;

    /* renamed from: S0 */
    public int f5583S0 = 0;

    /* renamed from: T0 */
    public boolean f5584T0;

    /* renamed from: androidx.constraintlayout.solver.widgets.f$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5585a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f5585a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5585a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5585a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5585a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5585a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5585a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5585a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5585a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5585a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C1483f() {
        this.f5339S.clear();
        this.f5339S.add(this.f5581Q0);
        int length = this.f5338R.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f5338R[i11] = this.f5581Q0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: d1 */
    public void mo6101d1(C1458c c1458c, boolean z11) {
        if (m6063L() == null) {
            return;
        }
        int iM6001x = c1458c.m6001x(this.f5581Q0);
        if (this.f5582R0 == 1) {
            m6092Z0(iM6001x);
            m6094a1(0);
            m6145z0(m6063L().m6142y());
            m6090Y0(0);
            return;
        }
        m6092Z0(0);
        m6094a1(iM6001x);
        m6090Y0(m6063L().m6081U());
        m6145z0(0);
    }

    /* renamed from: e1 */
    public ConstraintAnchor m6323e1() {
        return this.f5581Q0;
    }

    /* renamed from: f1 */
    public int m6324f1() {
        return this.f5582R0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo6106g(C1458c c1458c, boolean z11) {
        C1481d c1481d = (C1481d) m6063L();
        if (c1481d == null) {
            return;
        }
        ConstraintAnchor constraintAnchorMo6124p = c1481d.mo6124p(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorMo6124p2 = c1481d.mo6124p(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f5342V;
        boolean z12 = constraintWidget != null && constraintWidget.f5341U[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f5582R0 == 0) {
            constraintAnchorMo6124p = c1481d.mo6124p(ConstraintAnchor.Type.TOP);
            constraintAnchorMo6124p2 = c1481d.mo6124p(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f5342V;
            z12 = constraintWidget2 != null && constraintWidget2.f5341U[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f5584T0 && this.f5581Q0.m6033n()) {
            SolverVariable solverVariableM5996q = c1458c.m5996q(this.f5581Q0);
            c1458c.m5985f(solverVariableM5996q, this.f5581Q0.m6024e());
            if (this.f5579O0 != -1) {
                if (z12) {
                    c1458c.m5987h(c1458c.m5996q(constraintAnchorMo6124p2), solverVariableM5996q, 0, 5);
                }
            } else if (this.f5580P0 != -1 && z12) {
                SolverVariable solverVariableM5996q2 = c1458c.m5996q(constraintAnchorMo6124p2);
                c1458c.m5987h(solverVariableM5996q, c1458c.m5996q(constraintAnchorMo6124p), 0, 5);
                c1458c.m5987h(solverVariableM5996q2, solverVariableM5996q, 0, 5);
            }
            this.f5584T0 = false;
            return;
        }
        if (this.f5579O0 != -1) {
            SolverVariable solverVariableM5996q3 = c1458c.m5996q(this.f5581Q0);
            c1458c.m5984e(solverVariableM5996q3, c1458c.m5996q(constraintAnchorMo6124p), this.f5579O0, 8);
            if (z12) {
                c1458c.m5987h(c1458c.m5996q(constraintAnchorMo6124p2), solverVariableM5996q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f5580P0 == -1) {
            if (this.f5578N0 != -1.0f) {
                c1458c.m5983d(C1458c.m5974s(c1458c, c1458c.m5996q(this.f5581Q0), c1458c.m5996q(constraintAnchorMo6124p2), this.f5578N0));
                return;
            }
            return;
        }
        SolverVariable solverVariableM5996q4 = c1458c.m5996q(this.f5581Q0);
        SolverVariable solverVariableM5996q5 = c1458c.m5996q(constraintAnchorMo6124p2);
        c1458c.m5984e(solverVariableM5996q4, solverVariableM5996q5, -this.f5580P0, 8);
        if (z12) {
            c1458c.m5987h(solverVariableM5996q4, c1458c.m5996q(constraintAnchorMo6124p), 0, 5);
            c1458c.m5987h(solverVariableM5996q5, solverVariableM5996q4, 0, 5);
        }
    }

    /* renamed from: g1 */
    public int m6325g1() {
        return this.f5579O0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: h */
    public boolean mo6108h() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: h0 */
    public boolean mo6109h0() {
        return this.f5584T0;
    }

    /* renamed from: h1 */
    public int m6326h1() {
        return this.f5580P0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: i0 */
    public boolean mo6111i0() {
        return this.f5584T0;
    }

    /* renamed from: i1 */
    public float m6327i1() {
        return this.f5578N0;
    }

    /* renamed from: j1 */
    public void m6328j1(int i11) {
        this.f5581Q0.m6039t(i11);
        this.f5584T0 = true;
    }

    /* renamed from: k1 */
    public void m6329k1(int i11) {
        if (i11 > -1) {
            this.f5578N0 = -1.0f;
            this.f5579O0 = i11;
            this.f5580P0 = -1;
        }
    }

    /* renamed from: l1 */
    public void m6330l1(int i11) {
        if (i11 > -1) {
            this.f5578N0 = -1.0f;
            this.f5579O0 = -1;
            this.f5580P0 = i11;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: m */
    public void mo6118m(ConstraintWidget constraintWidget, HashMap map) {
        super.mo6118m(constraintWidget, map);
        C1483f c1483f = (C1483f) constraintWidget;
        this.f5578N0 = c1483f.f5578N0;
        this.f5579O0 = c1483f.f5579O0;
        this.f5580P0 = c1483f.f5580P0;
        m6332n1(c1483f.f5582R0);
    }

    /* renamed from: m1 */
    public void m6331m1(float f11) {
        if (f11 > -1.0f) {
            this.f5578N0 = f11;
            this.f5579O0 = -1;
            this.f5580P0 = -1;
        }
    }

    /* renamed from: n1 */
    public void m6332n1(int i11) {
        if (this.f5582R0 == i11) {
            return;
        }
        this.f5582R0 = i11;
        this.f5339S.clear();
        if (this.f5582R0 == 1) {
            this.f5581Q0 = this.f5327J;
        } else {
            this.f5581Q0 = this.f5329K;
        }
        this.f5339S.add(this.f5581Q0);
        int length = this.f5338R.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f5338R[i12] = this.f5581Q0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: p */
    public ConstraintAnchor mo6124p(ConstraintAnchor.Type type) {
        switch (a.f5585a[type.ordinal()]) {
            case 1:
            case 2:
                if (this.f5582R0 == 1) {
                    return this.f5581Q0;
                }
                break;
            case 3:
            case 4:
                if (this.f5582R0 == 0) {
                    return this.f5581Q0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }
}
