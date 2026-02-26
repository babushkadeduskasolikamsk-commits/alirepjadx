package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.C1466b;
import p319j2.C17384b;

/* renamed from: androidx.constraintlayout.solver.widgets.h */
/* loaded from: classes.dex */
public abstract class AbstractC1485h extends C17384b {

    /* renamed from: P0 */
    public int f5587P0 = 0;

    /* renamed from: Q0 */
    public int f5588Q0 = 0;

    /* renamed from: R0 */
    public int f5589R0 = 0;

    /* renamed from: S0 */
    public int f5590S0 = 0;

    /* renamed from: T0 */
    public int f5591T0 = 0;

    /* renamed from: U0 */
    public int f5592U0 = 0;

    /* renamed from: V0 */
    public int f5593V0 = 0;

    /* renamed from: W0 */
    public int f5594W0 = 0;

    /* renamed from: X0 */
    public boolean f5595X0 = false;

    /* renamed from: Y0 */
    public int f5596Y0 = 0;

    /* renamed from: Z0 */
    public int f5597Z0 = 0;

    /* renamed from: a1 */
    public C1466b.a f5598a1 = new C1466b.a();

    /* renamed from: b1 */
    public C1466b.b f5599b1 = null;

    /* renamed from: A1 */
    public void m6335A1(int i11) {
        this.f5587P0 = i11;
    }

    @Override // p319j2.C17384b, p319j2.InterfaceC17383a
    /* renamed from: c */
    public void mo6336c(C1481d c1481d) {
        m6338h1();
    }

    /* renamed from: g1 */
    public void m6337g1(boolean z11) {
        int i11 = this.f5591T0;
        if (i11 > 0 || this.f5592U0 > 0) {
            if (z11) {
                this.f5593V0 = this.f5592U0;
                this.f5594W0 = i11;
            } else {
                this.f5593V0 = i11;
                this.f5594W0 = this.f5592U0;
            }
        }
    }

    /* renamed from: h1 */
    public void m6338h1() {
        for (int i11 = 0; i11 < this.f50351O0; i11++) {
            ConstraintWidget constraintWidget = this.f50350N0[i11];
            if (constraintWidget != null) {
                constraintWidget.m6058I0(true);
            }
        }
    }

    /* renamed from: i1 */
    public int m6339i1() {
        return this.f5597Z0;
    }

    /* renamed from: j1 */
    public int m6340j1() {
        return this.f5596Y0;
    }

    /* renamed from: k1 */
    public int m6341k1() {
        return this.f5588Q0;
    }

    /* renamed from: l1 */
    public int m6342l1() {
        return this.f5593V0;
    }

    /* renamed from: m1 */
    public int m6343m1() {
        return this.f5594W0;
    }

    /* renamed from: n1 */
    public int m6344n1() {
        return this.f5587P0;
    }

    /* renamed from: o1 */
    public abstract void mo6306o1(int i11, int i12, int i13, int i14);

    /* renamed from: p1 */
    public void m6345p1(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i11, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i12) {
        while (this.f5599b1 == null && m6063L() != null) {
            this.f5599b1 = ((C1481d) m6063L()).m6262v1();
        }
        C1466b.a aVar = this.f5598a1;
        aVar.f5434a = dimensionBehaviour;
        aVar.f5435b = dimensionBehaviour2;
        aVar.f5436c = i11;
        aVar.f5437d = i12;
        this.f5599b1.mo6180b(constraintWidget, aVar);
        constraintWidget.m6090Y0(this.f5598a1.f5438e);
        constraintWidget.m6145z0(this.f5598a1.f5439f);
        constraintWidget.m6143y0(this.f5598a1.f5441h);
        constraintWidget.m6123o0(this.f5598a1.f5440g);
    }

    /* renamed from: q1 */
    public boolean m6346q1() {
        ConstraintWidget constraintWidget = this.f5342V;
        C1466b.b bVarM6262v1 = constraintWidget != null ? ((C1481d) constraintWidget).m6262v1() : null;
        if (bVarM6262v1 == null) {
            return false;
        }
        for (int i11 = 0; i11 < this.f50351O0; i11++) {
            ConstraintWidget constraintWidget2 = this.f50350N0[i11];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof C1483f)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v = constraintWidget2.m6136v(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v2 = constraintWidget2.m6136v(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM6136v != dimensionBehaviour || constraintWidget2.f5377p == 1 || dimensionBehaviourM6136v2 != dimensionBehaviour || constraintWidget2.f5379q == 1) {
                    if (dimensionBehaviourM6136v == dimensionBehaviour) {
                        dimensionBehaviourM6136v = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (dimensionBehaviourM6136v2 == dimensionBehaviour) {
                        dimensionBehaviourM6136v2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    C1466b.a aVar = this.f5598a1;
                    aVar.f5434a = dimensionBehaviourM6136v;
                    aVar.f5435b = dimensionBehaviourM6136v2;
                    aVar.f5436c = constraintWidget2.m6081U();
                    this.f5598a1.f5437d = constraintWidget2.m6142y();
                    bVarM6262v1.mo6180b(constraintWidget2, this.f5598a1);
                    constraintWidget2.m6090Y0(this.f5598a1.f5438e);
                    constraintWidget2.m6145z0(this.f5598a1.f5439f);
                    constraintWidget2.m6123o0(this.f5598a1.f5440g);
                }
            }
        }
        return true;
    }

    /* renamed from: r1 */
    public boolean m6347r1() {
        return this.f5595X0;
    }

    /* renamed from: s1 */
    public void m6348s1(boolean z11) {
        this.f5595X0 = z11;
    }

    /* renamed from: t1 */
    public void m6349t1(int i11, int i12) {
        this.f5596Y0 = i11;
        this.f5597Z0 = i12;
    }

    /* renamed from: u1 */
    public void m6350u1(int i11) {
        this.f5589R0 = i11;
        this.f5587P0 = i11;
        this.f5590S0 = i11;
        this.f5588Q0 = i11;
        this.f5591T0 = i11;
        this.f5592U0 = i11;
    }

    /* renamed from: v1 */
    public void m6351v1(int i11) {
        this.f5588Q0 = i11;
    }

    /* renamed from: w1 */
    public void m6352w1(int i11) {
        this.f5592U0 = i11;
    }

    /* renamed from: x1 */
    public void m6353x1(int i11) {
        this.f5589R0 = i11;
        this.f5593V0 = i11;
    }

    /* renamed from: y1 */
    public void m6354y1(int i11) {
        this.f5590S0 = i11;
        this.f5594W0 = i11;
    }

    /* renamed from: z1 */
    public void m6355z1(int i11) {
        this.f5591T0 = i11;
        this.f5593V0 = i11;
        this.f5594W0 = i11;
    }
}
