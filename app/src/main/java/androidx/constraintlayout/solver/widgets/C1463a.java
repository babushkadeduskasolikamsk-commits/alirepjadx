package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.HashMap;
import p319j2.C17384b;

/* renamed from: androidx.constraintlayout.solver.widgets.a */
/* loaded from: classes.dex */
public class C1463a extends C17384b {

    /* renamed from: P0 */
    public int f5401P0 = 0;

    /* renamed from: Q0 */
    public boolean f5402Q0 = true;

    /* renamed from: R0 */
    public int f5403R0 = 0;

    /* renamed from: S0 */
    public boolean f5404S0 = false;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo6106g(C1458c c1458c, boolean z11) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z12;
        int i11;
        int i12;
        int i13;
        ConstraintAnchor[] constraintAnchorArr2 = this.f5338R;
        constraintAnchorArr2[0] = this.f5327J;
        constraintAnchorArr2[2] = this.f5329K;
        constraintAnchorArr2[1] = this.f5331L;
        constraintAnchorArr2[3] = this.f5333M;
        int i14 = 0;
        while (true) {
            constraintAnchorArr = this.f5338R;
            if (i14 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i14];
            constraintAnchor.f5306i = c1458c.m5996q(constraintAnchor);
            i14++;
        }
        int i15 = this.f5401P0;
        if (i15 < 0 || i15 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i15];
        if (!this.f5404S0) {
            m6146g1();
        }
        if (this.f5404S0) {
            this.f5404S0 = false;
            int i16 = this.f5401P0;
            if (i16 == 0 || i16 == 1) {
                c1458c.m5985f(this.f5327J.f5306i, this.f5348a0);
                c1458c.m5985f(this.f5331L.f5306i, this.f5348a0);
                return;
            } else {
                if (i16 == 2 || i16 == 3) {
                    c1458c.m5985f(this.f5329K.f5306i, this.f5350b0);
                    c1458c.m5985f(this.f5333M.f5306i, this.f5350b0);
                    return;
                }
                return;
            }
        }
        for (int i17 = 0; i17 < this.f50351O0; i17++) {
            ConstraintWidget constraintWidget = this.f50350N0[i17];
            if ((this.f5402Q0 || constraintWidget.mo6108h()) && ((((i12 = this.f5401P0) == 0 || i12 == 1) && constraintWidget.m6043B() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f5327J.f5303f != null && constraintWidget.f5331L.f5303f != null) || (((i13 = this.f5401P0) == 2 || i13 == 3) && constraintWidget.m6075R() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f5329K.f5303f != null && constraintWidget.f5333M.f5303f != null))) {
                z12 = true;
                break;
            }
        }
        z12 = false;
        boolean z13 = this.f5327J.m6031l() || this.f5331L.m6031l();
        boolean z14 = this.f5329K.m6031l() || this.f5333M.m6031l();
        int i18 = !(!z12 && (((i11 = this.f5401P0) == 0 && z13) || ((i11 == 2 && z14) || ((i11 == 1 && z13) || (i11 == 3 && z14))))) ? 4 : 5;
        for (int i19 = 0; i19 < this.f50351O0; i19++) {
            ConstraintWidget constraintWidget2 = this.f50350N0[i19];
            if (this.f5402Q0 || constraintWidget2.mo6108h()) {
                SolverVariable solverVariableM5996q = c1458c.m5996q(constraintWidget2.f5338R[this.f5401P0]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.f5338R;
                int i21 = this.f5401P0;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i21];
                constraintAnchor3.f5306i = solverVariableM5996q;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.f5303f;
                int i22 = (constraintAnchor4 == null || constraintAnchor4.f5301d != this) ? 0 : constraintAnchor3.f5304g;
                if (i21 == 0 || i21 == 2) {
                    c1458c.m5988i(constraintAnchor2.f5306i, solverVariableM5996q, this.f5403R0 - i22, z12);
                } else {
                    c1458c.m5986g(constraintAnchor2.f5306i, solverVariableM5996q, this.f5403R0 + i22, z12);
                }
                c1458c.m5984e(constraintAnchor2.f5306i, solverVariableM5996q, this.f5403R0 + i22, i18);
            }
        }
        int i23 = this.f5401P0;
        if (i23 == 0) {
            c1458c.m5984e(this.f5331L.f5306i, this.f5327J.f5306i, 0, 8);
            c1458c.m5984e(this.f5327J.f5306i, this.f5342V.f5331L.f5306i, 0, 4);
            c1458c.m5984e(this.f5327J.f5306i, this.f5342V.f5327J.f5306i, 0, 0);
            return;
        }
        if (i23 == 1) {
            c1458c.m5984e(this.f5327J.f5306i, this.f5331L.f5306i, 0, 8);
            c1458c.m5984e(this.f5327J.f5306i, this.f5342V.f5327J.f5306i, 0, 4);
            c1458c.m5984e(this.f5327J.f5306i, this.f5342V.f5331L.f5306i, 0, 0);
        } else if (i23 == 2) {
            c1458c.m5984e(this.f5333M.f5306i, this.f5329K.f5306i, 0, 8);
            c1458c.m5984e(this.f5329K.f5306i, this.f5342V.f5333M.f5306i, 0, 4);
            c1458c.m5984e(this.f5329K.f5306i, this.f5342V.f5329K.f5306i, 0, 0);
        } else if (i23 == 3) {
            c1458c.m5984e(this.f5329K.f5306i, this.f5333M.f5306i, 0, 8);
            c1458c.m5984e(this.f5329K.f5306i, this.f5342V.f5329K.f5306i, 0, 4);
            c1458c.m5984e(this.f5329K.f5306i, this.f5342V.f5333M.f5306i, 0, 0);
        }
    }

    /* renamed from: g1 */
    public boolean m6146g1() {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        boolean z11 = true;
        while (true) {
            i11 = this.f50351O0;
            if (i14 >= i11) {
                break;
            }
            ConstraintWidget constraintWidget = this.f50350N0[i14];
            if ((this.f5402Q0 || constraintWidget.mo6108h()) && ((((i12 = this.f5401P0) == 0 || i12 == 1) && !constraintWidget.mo6109h0()) || (((i13 = this.f5401P0) == 2 || i13 == 3) && !constraintWidget.mo6111i0()))) {
                z11 = false;
            }
            i14++;
        }
        if (!z11 || i11 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z12 = false;
        for (int i15 = 0; i15 < this.f50351O0; i15++) {
            ConstraintWidget constraintWidget2 = this.f50350N0[i15];
            if (this.f5402Q0 || constraintWidget2.mo6108h()) {
                if (!z12) {
                    int i16 = this.f5401P0;
                    if (i16 == 0) {
                        iMax = constraintWidget2.mo6124p(ConstraintAnchor.Type.LEFT).m6024e();
                    } else if (i16 == 1) {
                        iMax = constraintWidget2.mo6124p(ConstraintAnchor.Type.RIGHT).m6024e();
                    } else if (i16 == 2) {
                        iMax = constraintWidget2.mo6124p(ConstraintAnchor.Type.TOP).m6024e();
                    } else if (i16 == 3) {
                        iMax = constraintWidget2.mo6124p(ConstraintAnchor.Type.BOTTOM).m6024e();
                    }
                    z12 = true;
                }
                int i17 = this.f5401P0;
                if (i17 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.mo6124p(ConstraintAnchor.Type.LEFT).m6024e());
                } else if (i17 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.mo6124p(ConstraintAnchor.Type.RIGHT).m6024e());
                } else if (i17 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.mo6124p(ConstraintAnchor.Type.TOP).m6024e());
                } else if (i17 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.mo6124p(ConstraintAnchor.Type.BOTTOM).m6024e());
                }
            }
        }
        int i18 = iMax + this.f5403R0;
        int i19 = this.f5401P0;
        if (i19 == 0 || i19 == 1) {
            m6133t0(i18, i18);
        } else {
            m6139w0(i18, i18);
        }
        this.f5404S0 = true;
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: h */
    public boolean mo6108h() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: h0 */
    public boolean mo6109h0() {
        return this.f5404S0;
    }

    /* renamed from: h1 */
    public boolean m6147h1() {
        return this.f5402Q0;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: i0 */
    public boolean mo6111i0() {
        return this.f5404S0;
    }

    /* renamed from: i1 */
    public int m6148i1() {
        return this.f5401P0;
    }

    /* renamed from: j1 */
    public int m6149j1() {
        return this.f5403R0;
    }

    /* renamed from: k1 */
    public int m6150k1() {
        int i11 = this.f5401P0;
        if (i11 == 0 || i11 == 1) {
            return 0;
        }
        return (i11 == 2 || i11 == 3) ? 1 : -1;
    }

    /* renamed from: l1 */
    public void m6151l1() {
        for (int i11 = 0; i11 < this.f50351O0; i11++) {
            ConstraintWidget constraintWidget = this.f50350N0[i11];
            int i12 = this.f5401P0;
            if (i12 == 0 || i12 == 1) {
                constraintWidget.m6054G0(0, true);
            } else if (i12 == 2 || i12 == 3) {
                constraintWidget.m6054G0(1, true);
            }
        }
    }

    @Override // p319j2.C17384b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: m */
    public void mo6118m(ConstraintWidget constraintWidget, HashMap map) {
        super.mo6118m(constraintWidget, map);
        C1463a c1463a = (C1463a) constraintWidget;
        this.f5401P0 = c1463a.f5401P0;
        this.f5402Q0 = c1463a.f5402Q0;
        this.f5403R0 = c1463a.f5403R0;
    }

    /* renamed from: m1 */
    public void m6152m1(boolean z11) {
        this.f5402Q0 = z11;
    }

    /* renamed from: n1 */
    public void m6153n1(int i11) {
        this.f5401P0 = i11;
    }

    /* renamed from: o1 */
    public void m6154o1(int i11) {
        this.f5403R0 = i11;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + m6134u() + " {";
        for (int i11 = 0; i11 < this.f50351O0; i11++) {
            ConstraintWidget constraintWidget = this.f50350N0[i11];
            if (i11 > 0) {
                str = str + AVFSCacheConstants.COMMA_SEP;
            }
            str = str + constraintWidget.m6134u();
        }
        return str + "}";
    }
}
