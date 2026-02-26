package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: androidx.constraintlayout.solver.widgets.g */
/* loaded from: classes.dex */
public abstract class AbstractC1484g {

    /* renamed from: a */
    public static boolean[] f5586a = new boolean[3];

    /* renamed from: a */
    public static void m6333a(C1481d c1481d, C1458c c1458c, ConstraintWidget constraintWidget) {
        constraintWidget.f5373n = -1;
        constraintWidget.f5375o = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = c1481d.f5341U[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f5341U[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i11 = constraintWidget.f5327J.f5304g;
            int iM6081U = c1481d.m6081U() - constraintWidget.f5331L.f5304g;
            ConstraintAnchor constraintAnchor = constraintWidget.f5327J;
            constraintAnchor.f5306i = c1458c.m5996q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.f5331L;
            constraintAnchor2.f5306i = c1458c.m5996q(constraintAnchor2);
            c1458c.m5985f(constraintWidget.f5327J.f5306i, i11);
            c1458c.m5985f(constraintWidget.f5331L.f5306i, iM6081U);
            constraintWidget.f5373n = 2;
            constraintWidget.m6046C0(i11, iM6081U);
        }
        if (c1481d.f5341U[1] == dimensionBehaviour2 || constraintWidget.f5341U[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i12 = constraintWidget.f5329K.f5304g;
        int iM6142y = c1481d.m6142y() - constraintWidget.f5333M.f5304g;
        ConstraintAnchor constraintAnchor3 = constraintWidget.f5329K;
        constraintAnchor3.f5306i = c1458c.m5996q(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.f5333M;
        constraintAnchor4.f5306i = c1458c.m5996q(constraintAnchor4);
        c1458c.m5985f(constraintWidget.f5329K.f5306i, i12);
        c1458c.m5985f(constraintWidget.f5333M.f5306i, iM6142y);
        if (constraintWidget.f5360g0 > 0 || constraintWidget.m6079T() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.f5334N;
            constraintAnchor5.f5306i = c1458c.m5996q(constraintAnchor5);
            c1458c.m5985f(constraintWidget.f5334N.f5306i, constraintWidget.f5360g0 + i12);
        }
        constraintWidget.f5375o = 2;
        constraintWidget.m6080T0(i12, iM6142y);
    }

    /* renamed from: b */
    public static final boolean m6334b(int i11, int i12) {
        return (i11 & i12) == i12;
    }
}
