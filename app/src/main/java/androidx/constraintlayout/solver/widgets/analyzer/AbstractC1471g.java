package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1463a;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.C1466b;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.g */
/* loaded from: classes.dex */
public abstract class AbstractC1471g {

    /* renamed from: a */
    public static C1466b.a f5456a = new C1466b.a();

    /* renamed from: a */
    public static boolean m6198a(ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = constraintWidget.m6043B();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6075R = constraintWidget.m6075R();
        C1481d c1481d = constraintWidget.m6063L() != null ? (C1481d) constraintWidget.m6063L() : null;
        if (c1481d != null) {
            c1481d.m6043B();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (c1481d != null) {
            c1481d.m6075R();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z11 = dimensionBehaviourM6043B == dimensionBehaviour3 || dimensionBehaviourM6043B == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourM6043B == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f5377p == 0 && constraintWidget.f5345Y == 0.0f && constraintWidget.m6089Y(0)) || constraintWidget.mo6109h0();
        boolean z12 = dimensionBehaviourM6075R == dimensionBehaviour3 || dimensionBehaviourM6075R == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourM6075R == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f5379q == 0 && constraintWidget.f5345Y == 0.0f && constraintWidget.m6089Y(1)) || constraintWidget.mo6111i0();
        if (constraintWidget.f5345Y <= 0.0f || !(z11 || z12)) {
            return z11 && z12;
        }
        return true;
    }

    /* renamed from: b */
    public static void m6199b(ConstraintWidget constraintWidget, C1466b.b bVar, boolean z11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (!(constraintWidget instanceof C1481d) && constraintWidget.m6107g0() && m6198a(constraintWidget)) {
            C1481d.m6235F1(constraintWidget, bVar, new C1466b.a(), C1466b.a.f5431k);
        }
        ConstraintAnchor constraintAnchorMo6124p = constraintWidget.mo6124p(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorMo6124p2 = constraintWidget.mo6124p(ConstraintAnchor.Type.RIGHT);
        int iM6024e = constraintAnchorMo6124p.m6024e();
        int iM6024e2 = constraintAnchorMo6124p2.m6024e();
        if (constraintAnchorMo6124p.m6023d() != null && constraintAnchorMo6124p.m6033n()) {
            Iterator it = constraintAnchorMo6124p.m6023d().iterator();
            while (it.hasNext()) {
                ConstraintAnchor constraintAnchor6 = (ConstraintAnchor) it.next();
                ConstraintWidget constraintWidget2 = constraintAnchor6.f5301d;
                boolean zM6198a = m6198a(constraintWidget2);
                if (constraintWidget2.m6107g0() && zM6198a) {
                    C1481d.m6235F1(constraintWidget2, bVar, new C1466b.a(), C1466b.a.f5431k);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = constraintWidget2.m6043B();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM6043B != dimensionBehaviour || zM6198a) {
                    if (!constraintWidget2.m6107g0()) {
                        ConstraintAnchor constraintAnchor7 = constraintWidget2.f5327J;
                        if (constraintAnchor6 == constraintAnchor7 && constraintWidget2.f5331L.f5303f == null) {
                            int iM6025f = constraintAnchor7.m6025f() + iM6024e;
                            constraintWidget2.m6133t0(iM6025f, constraintWidget2.m6081U() + iM6025f);
                            m6199b(constraintWidget2, bVar, z11);
                        } else {
                            ConstraintAnchor constraintAnchor8 = constraintWidget2.f5331L;
                            if (constraintAnchor6 == constraintAnchor8 && constraintAnchor7.f5303f == null) {
                                int iM6025f2 = iM6024e - constraintAnchor8.m6025f();
                                constraintWidget2.m6133t0(iM6025f2 - constraintWidget2.m6081U(), iM6025f2);
                                m6199b(constraintWidget2, bVar, z11);
                            } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f5303f) != null && constraintAnchor3.m6033n() && !constraintWidget2.m6097c0()) {
                                m6201d(bVar, constraintWidget2, z11);
                            }
                        }
                    }
                } else if (constraintWidget2.m6043B() == dimensionBehaviour && constraintWidget2.f5385t >= 0 && constraintWidget2.f5383s >= 0 && (constraintWidget2.m6079T() == 8 || (constraintWidget2.f5377p == 0 && constraintWidget2.m6138w() == 0.0f))) {
                    if (!constraintWidget2.m6097c0() && !constraintWidget2.m6105f0() && ((constraintAnchor6 == constraintWidget2.f5327J && (constraintAnchor5 = constraintWidget2.f5331L.f5303f) != null && constraintAnchor5.m6033n()) || (constraintAnchor6 == constraintWidget2.f5331L && (constraintAnchor4 = constraintWidget2.f5327J.f5303f) != null && constraintAnchor4.m6033n()))) {
                        if (!constraintWidget2.m6097c0()) {
                            m6202e(constraintWidget, bVar, constraintWidget2, z11);
                        }
                    }
                }
            }
        }
        if ((constraintWidget instanceof C1483f) || constraintAnchorMo6124p2.m6023d() == null || !constraintAnchorMo6124p2.m6033n()) {
            return;
        }
        Iterator it2 = constraintAnchorMo6124p2.m6023d().iterator();
        while (it2.hasNext()) {
            ConstraintAnchor constraintAnchor9 = (ConstraintAnchor) it2.next();
            ConstraintWidget constraintWidget3 = constraintAnchor9.f5301d;
            boolean zM6198a2 = m6198a(constraintWidget3);
            if (constraintWidget3.m6107g0() && zM6198a2) {
                C1481d.m6235F1(constraintWidget3, bVar, new C1466b.a(), C1466b.a.f5431k);
            }
            boolean z12 = (constraintAnchor9 == constraintWidget3.f5327J && (constraintAnchor2 = constraintWidget3.f5331L.f5303f) != null && constraintAnchor2.m6033n()) || (constraintAnchor9 == constraintWidget3.f5331L && (constraintAnchor = constraintWidget3.f5327J.f5303f) != null && constraintAnchor.m6033n());
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B2 = constraintWidget3.m6043B();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviourM6043B2 != dimensionBehaviour2 || zM6198a2) {
                if (!constraintWidget3.m6107g0()) {
                    ConstraintAnchor constraintAnchor10 = constraintWidget3.f5327J;
                    if (constraintAnchor9 == constraintAnchor10 && constraintWidget3.f5331L.f5303f == null) {
                        int iM6025f3 = constraintAnchor10.m6025f() + iM6024e2;
                        constraintWidget3.m6133t0(iM6025f3, constraintWidget3.m6081U() + iM6025f3);
                        m6199b(constraintWidget3, bVar, z11);
                    } else {
                        ConstraintAnchor constraintAnchor11 = constraintWidget3.f5331L;
                        if (constraintAnchor9 == constraintAnchor11 && constraintAnchor10.f5303f == null) {
                            int iM6025f4 = iM6024e2 - constraintAnchor11.m6025f();
                            constraintWidget3.m6133t0(iM6025f4 - constraintWidget3.m6081U(), iM6025f4);
                            m6199b(constraintWidget3, bVar, z11);
                        } else if (z12 && !constraintWidget3.m6097c0()) {
                            m6201d(bVar, constraintWidget3, z11);
                        }
                    }
                }
            } else if (constraintWidget3.m6043B() == dimensionBehaviour2 && constraintWidget3.f5385t >= 0 && constraintWidget3.f5383s >= 0 && (constraintWidget3.m6079T() == 8 || (constraintWidget3.f5377p == 0 && constraintWidget3.m6138w() == 0.0f))) {
                if (!constraintWidget3.m6097c0() && !constraintWidget3.m6105f0() && z12 && !constraintWidget3.m6097c0()) {
                    m6202e(constraintWidget, bVar, constraintWidget3, z11);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m6200c(C1463a c1463a, C1466b.b bVar, int i11, boolean z11) {
        if (c1463a.m6146g1()) {
            if (i11 == 0) {
                m6199b(c1463a, bVar, z11);
            } else {
                m6206i(c1463a, bVar);
            }
        }
    }

    /* renamed from: d */
    public static void m6201d(C1466b.b bVar, ConstraintWidget constraintWidget, boolean z11) {
        float fM6144z = constraintWidget.m6144z();
        int iM6024e = constraintWidget.f5327J.f5303f.m6024e();
        int iM6024e2 = constraintWidget.f5331L.f5303f.m6024e();
        int iM6025f = constraintWidget.f5327J.m6025f() + iM6024e;
        int iM6025f2 = iM6024e2 - constraintWidget.f5331L.m6025f();
        if (iM6024e == iM6024e2) {
            fM6144z = 0.5f;
        } else {
            iM6024e = iM6025f;
            iM6024e2 = iM6025f2;
        }
        int iM6081U = constraintWidget.m6081U();
        int i11 = (iM6024e2 - iM6024e) - iM6081U;
        if (iM6024e > iM6024e2) {
            i11 = (iM6024e - iM6024e2) - iM6081U;
        }
        int i12 = ((int) ((fM6144z * i11) + 0.5f)) + iM6024e;
        int i13 = i12 + iM6081U;
        if (iM6024e > iM6024e2) {
            i13 = i12 - iM6081U;
        }
        constraintWidget.m6133t0(i12, i13);
        m6199b(constraintWidget, bVar, z11);
    }

    /* renamed from: e */
    public static void m6202e(ConstraintWidget constraintWidget, C1466b.b bVar, ConstraintWidget constraintWidget2, boolean z11) {
        float fM6144z = constraintWidget2.m6144z();
        int iM6024e = constraintWidget2.f5327J.f5303f.m6024e() + constraintWidget2.f5327J.m6025f();
        int iM6024e2 = constraintWidget2.f5331L.f5303f.m6024e() - constraintWidget2.f5331L.m6025f();
        if (iM6024e2 >= iM6024e) {
            int iM6081U = constraintWidget2.m6081U();
            if (constraintWidget2.m6079T() != 8) {
                int i11 = constraintWidget2.f5377p;
                if (i11 == 2) {
                    iM6081U = (int) (constraintWidget2.m6144z() * 0.5f * (constraintWidget instanceof C1481d ? constraintWidget.m6081U() : constraintWidget.m6063L().m6081U()));
                } else if (i11 == 0) {
                    iM6081U = iM6024e2 - iM6024e;
                }
                iM6081U = Math.max(constraintWidget2.f5383s, iM6081U);
                int i12 = constraintWidget2.f5385t;
                if (i12 > 0) {
                    iM6081U = Math.min(i12, iM6081U);
                }
            }
            int i13 = iM6024e + ((int) ((fM6144z * ((iM6024e2 - iM6024e) - iM6081U)) + 0.5f));
            constraintWidget2.m6133t0(i13, iM6081U + i13);
            m6199b(constraintWidget2, bVar, z11);
        }
    }

    /* renamed from: f */
    public static void m6203f(C1466b.b bVar, ConstraintWidget constraintWidget) {
        float fM6071P = constraintWidget.m6071P();
        int iM6024e = constraintWidget.f5329K.f5303f.m6024e();
        int iM6024e2 = constraintWidget.f5333M.f5303f.m6024e();
        int iM6025f = constraintWidget.f5329K.m6025f() + iM6024e;
        int iM6025f2 = iM6024e2 - constraintWidget.f5333M.m6025f();
        if (iM6024e == iM6024e2) {
            fM6071P = 0.5f;
        } else {
            iM6024e = iM6025f;
            iM6024e2 = iM6025f2;
        }
        int iM6142y = constraintWidget.m6142y();
        int i11 = (iM6024e2 - iM6024e) - iM6142y;
        if (iM6024e > iM6024e2) {
            i11 = (iM6024e - iM6024e2) - iM6142y;
        }
        int i12 = (int) ((fM6071P * i11) + 0.5f);
        int i13 = iM6024e + i12;
        int i14 = i13 + iM6142y;
        if (iM6024e > iM6024e2) {
            i13 = iM6024e - i12;
            i14 = i13 - iM6142y;
        }
        constraintWidget.m6139w0(i13, i14);
        m6206i(constraintWidget, bVar);
    }

    /* renamed from: g */
    public static void m6204g(ConstraintWidget constraintWidget, C1466b.b bVar, ConstraintWidget constraintWidget2) {
        float fM6071P = constraintWidget2.m6071P();
        int iM6024e = constraintWidget2.f5329K.f5303f.m6024e() + constraintWidget2.f5329K.m6025f();
        int iM6024e2 = constraintWidget2.f5333M.f5303f.m6024e() - constraintWidget2.f5333M.m6025f();
        if (iM6024e2 >= iM6024e) {
            int iM6142y = constraintWidget2.m6142y();
            if (constraintWidget2.m6079T() != 8) {
                int i11 = constraintWidget2.f5379q;
                if (i11 == 2) {
                    iM6142y = (int) (fM6071P * 0.5f * (constraintWidget instanceof C1481d ? constraintWidget.m6142y() : constraintWidget.m6063L().m6142y()));
                } else if (i11 == 0) {
                    iM6142y = iM6024e2 - iM6024e;
                }
                iM6142y = Math.max(constraintWidget2.f5389v, iM6142y);
                int i12 = constraintWidget2.f5391w;
                if (i12 > 0) {
                    iM6142y = Math.min(i12, iM6142y);
                }
            }
            int i13 = iM6024e + ((int) ((fM6071P * ((iM6024e2 - iM6024e) - iM6142y)) + 0.5f));
            constraintWidget2.m6139w0(i13, iM6142y + i13);
            m6206i(constraintWidget2, bVar);
        }
    }

    /* renamed from: h */
    public static void m6205h(C1481d c1481d, C1466b.b bVar) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = c1481d.m6043B();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6075R = c1481d.m6075R();
        c1481d.m6119m0();
        ArrayList arrayListM56584e1 = c1481d.m56584e1();
        int size = arrayListM56584e1.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((ConstraintWidget) arrayListM56584e1.get(i11)).m6119m0();
        }
        boolean zM6238C1 = c1481d.m6238C1();
        if (dimensionBehaviourM6043B == ConstraintWidget.DimensionBehaviour.FIXED) {
            c1481d.m6133t0(0, c1481d.m6081U());
        } else {
            c1481d.m6135u0(0);
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < size; i12++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM56584e1.get(i12);
            if (constraintWidget instanceof C1483f) {
                C1483f c1483f = (C1483f) constraintWidget;
                if (c1483f.m6324f1() == 1) {
                    if (c1483f.m6325g1() != -1) {
                        c1483f.m6328j1(c1483f.m6325g1());
                    } else if (c1483f.m6326h1() != -1 && c1481d.mo6109h0()) {
                        c1483f.m6328j1(c1481d.m6081U() - c1483f.m6326h1());
                    } else if (c1481d.mo6109h0()) {
                        c1483f.m6328j1((int) ((c1483f.m6327i1() * c1481d.m6081U()) + 0.5f));
                    }
                    z11 = true;
                }
            } else if ((constraintWidget instanceof C1463a) && ((C1463a) constraintWidget).m6150k1() == 0) {
                z12 = true;
            }
        }
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListM56584e1.get(i13);
                if (constraintWidget2 instanceof C1483f) {
                    C1483f c1483f2 = (C1483f) constraintWidget2;
                    if (c1483f2.m6324f1() == 1) {
                        m6199b(c1483f2, bVar, zM6238C1);
                    }
                }
            }
        }
        m6199b(c1481d, bVar, zM6238C1);
        if (z12) {
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListM56584e1.get(i14);
                if (constraintWidget3 instanceof C1463a) {
                    C1463a c1463a = (C1463a) constraintWidget3;
                    if (c1463a.m6150k1() == 0) {
                        m6200c(c1463a, bVar, 0, zM6238C1);
                    }
                }
            }
        }
        if (dimensionBehaviourM6075R == ConstraintWidget.DimensionBehaviour.FIXED) {
            c1481d.m6139w0(0, c1481d.m6142y());
        } else {
            c1481d.m6137v0(0);
        }
        boolean z13 = false;
        boolean z14 = false;
        for (int i15 = 0; i15 < size; i15++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) arrayListM56584e1.get(i15);
            if (constraintWidget4 instanceof C1483f) {
                C1483f c1483f3 = (C1483f) constraintWidget4;
                if (c1483f3.m6324f1() == 0) {
                    if (c1483f3.m6325g1() != -1) {
                        c1483f3.m6328j1(c1483f3.m6325g1());
                    } else if (c1483f3.m6326h1() != -1 && c1481d.mo6111i0()) {
                        c1483f3.m6328j1(c1481d.m6142y() - c1483f3.m6326h1());
                    } else if (c1481d.mo6111i0()) {
                        c1483f3.m6328j1((int) ((c1483f3.m6327i1() * c1481d.m6142y()) + 0.5f));
                    }
                    z13 = true;
                }
            } else if ((constraintWidget4 instanceof C1463a) && ((C1463a) constraintWidget4).m6150k1() == 1) {
                z14 = true;
            }
        }
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) arrayListM56584e1.get(i16);
                if (constraintWidget5 instanceof C1483f) {
                    C1483f c1483f4 = (C1483f) constraintWidget5;
                    if (c1483f4.m6324f1() == 0) {
                        m6206i(c1483f4, bVar);
                    }
                }
            }
        }
        m6206i(c1481d, bVar);
        if (z14) {
            for (int i17 = 0; i17 < size; i17++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) arrayListM56584e1.get(i17);
                if (constraintWidget6 instanceof C1463a) {
                    C1463a c1463a2 = (C1463a) constraintWidget6;
                    if (c1463a2.m6150k1() == 1) {
                        m6200c(c1463a2, bVar, 1, zM6238C1);
                    }
                }
            }
        }
        for (int i18 = 0; i18 < size; i18++) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) arrayListM56584e1.get(i18);
            if (constraintWidget7.m6107g0() && m6198a(constraintWidget7)) {
                C1481d.m6235F1(constraintWidget7, bVar, f5456a, C1466b.a.f5431k);
                m6199b(constraintWidget7, bVar, zM6238C1);
                m6206i(constraintWidget7, bVar);
            }
        }
    }

    /* renamed from: i */
    public static void m6206i(ConstraintWidget constraintWidget, C1466b.b bVar) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (!(constraintWidget instanceof C1481d) && constraintWidget.m6107g0() && m6198a(constraintWidget)) {
            C1481d.m6235F1(constraintWidget, bVar, new C1466b.a(), C1466b.a.f5431k);
        }
        ConstraintAnchor constraintAnchorMo6124p = constraintWidget.mo6124p(ConstraintAnchor.Type.TOP);
        ConstraintAnchor constraintAnchorMo6124p2 = constraintWidget.mo6124p(ConstraintAnchor.Type.BOTTOM);
        int iM6024e = constraintAnchorMo6124p.m6024e();
        int iM6024e2 = constraintAnchorMo6124p2.m6024e();
        if (constraintAnchorMo6124p.m6023d() != null && constraintAnchorMo6124p.m6033n()) {
            Iterator it = constraintAnchorMo6124p.m6023d().iterator();
            while (it.hasNext()) {
                ConstraintAnchor constraintAnchor6 = (ConstraintAnchor) it.next();
                ConstraintWidget constraintWidget2 = constraintAnchor6.f5301d;
                boolean zM6198a = m6198a(constraintWidget2);
                if (constraintWidget2.m6107g0() && zM6198a) {
                    C1481d.m6235F1(constraintWidget2, bVar, new C1466b.a(), C1466b.a.f5431k);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6075R = constraintWidget2.m6075R();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM6075R != dimensionBehaviour || zM6198a) {
                    if (!constraintWidget2.m6107g0()) {
                        ConstraintAnchor constraintAnchor7 = constraintWidget2.f5329K;
                        if (constraintAnchor6 == constraintAnchor7 && constraintWidget2.f5333M.f5303f == null) {
                            int iM6025f = constraintAnchor7.m6025f() + iM6024e;
                            constraintWidget2.m6139w0(iM6025f, constraintWidget2.m6142y() + iM6025f);
                            m6206i(constraintWidget2, bVar);
                        } else {
                            ConstraintAnchor constraintAnchor8 = constraintWidget2.f5333M;
                            if (constraintAnchor6 == constraintAnchor8 && constraintAnchor8.f5303f == null) {
                                int iM6025f2 = iM6024e - constraintAnchor8.m6025f();
                                constraintWidget2.m6139w0(iM6025f2 - constraintWidget2.m6142y(), iM6025f2);
                                m6206i(constraintWidget2, bVar);
                            } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f5303f) != null && constraintAnchor3.m6033n()) {
                                m6203f(bVar, constraintWidget2);
                            }
                        }
                    }
                } else if (constraintWidget2.m6075R() == dimensionBehaviour && constraintWidget2.f5391w >= 0 && constraintWidget2.f5389v >= 0 && (constraintWidget2.m6079T() == 8 || (constraintWidget2.f5379q == 0 && constraintWidget2.m6138w() == 0.0f))) {
                    if (!constraintWidget2.m6103e0() && !constraintWidget2.m6105f0() && ((constraintAnchor6 == constraintWidget2.f5329K && (constraintAnchor5 = constraintWidget2.f5333M.f5303f) != null && constraintAnchor5.m6033n()) || (constraintAnchor6 == constraintWidget2.f5333M && (constraintAnchor4 = constraintWidget2.f5329K.f5303f) != null && constraintAnchor4.m6033n()))) {
                        if (!constraintWidget2.m6103e0()) {
                            m6204g(constraintWidget, bVar, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof C1483f) {
            return;
        }
        if (constraintAnchorMo6124p2.m6023d() != null && constraintAnchorMo6124p2.m6033n()) {
            Iterator it2 = constraintAnchorMo6124p2.m6023d().iterator();
            while (it2.hasNext()) {
                ConstraintAnchor constraintAnchor9 = (ConstraintAnchor) it2.next();
                ConstraintWidget constraintWidget3 = constraintAnchor9.f5301d;
                boolean zM6198a2 = m6198a(constraintWidget3);
                if (constraintWidget3.m6107g0() && zM6198a2) {
                    C1481d.m6235F1(constraintWidget3, bVar, new C1466b.a(), C1466b.a.f5431k);
                }
                boolean z11 = (constraintAnchor9 == constraintWidget3.f5329K && (constraintAnchor2 = constraintWidget3.f5333M.f5303f) != null && constraintAnchor2.m6033n()) || (constraintAnchor9 == constraintWidget3.f5333M && (constraintAnchor = constraintWidget3.f5329K.f5303f) != null && constraintAnchor.m6033n());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6075R2 = constraintWidget3.m6075R();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM6075R2 != dimensionBehaviour2 || zM6198a2) {
                    if (!constraintWidget3.m6107g0()) {
                        ConstraintAnchor constraintAnchor10 = constraintWidget3.f5329K;
                        if (constraintAnchor9 == constraintAnchor10 && constraintWidget3.f5333M.f5303f == null) {
                            int iM6025f3 = constraintAnchor10.m6025f() + iM6024e2;
                            constraintWidget3.m6139w0(iM6025f3, constraintWidget3.m6142y() + iM6025f3);
                            m6206i(constraintWidget3, bVar);
                        } else {
                            ConstraintAnchor constraintAnchor11 = constraintWidget3.f5333M;
                            if (constraintAnchor9 == constraintAnchor11 && constraintAnchor10.f5303f == null) {
                                int iM6025f4 = iM6024e2 - constraintAnchor11.m6025f();
                                constraintWidget3.m6139w0(iM6025f4 - constraintWidget3.m6142y(), iM6025f4);
                                m6206i(constraintWidget3, bVar);
                            } else if (z11 && !constraintWidget3.m6103e0()) {
                                m6203f(bVar, constraintWidget3);
                            }
                        }
                    }
                } else if (constraintWidget3.m6075R() == dimensionBehaviour2 && constraintWidget3.f5391w >= 0 && constraintWidget3.f5389v >= 0 && (constraintWidget3.m6079T() == 8 || (constraintWidget3.f5379q == 0 && constraintWidget3.m6138w() == 0.0f))) {
                    if (!constraintWidget3.m6103e0() && !constraintWidget3.m6105f0() && z11 && !constraintWidget3.m6103e0()) {
                        m6204g(constraintWidget, bVar, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor constraintAnchorMo6124p3 = constraintWidget.mo6124p(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorMo6124p3.m6023d() == null || !constraintAnchorMo6124p3.m6033n()) {
            return;
        }
        int iM6024e3 = constraintAnchorMo6124p3.m6024e();
        Iterator it3 = constraintAnchorMo6124p3.m6023d().iterator();
        while (it3.hasNext()) {
            ConstraintAnchor constraintAnchor12 = (ConstraintAnchor) it3.next();
            ConstraintWidget constraintWidget4 = constraintAnchor12.f5301d;
            boolean zM6198a3 = m6198a(constraintWidget4);
            if (constraintWidget4.m6107g0() && zM6198a3) {
                C1481d.m6235F1(constraintWidget4, bVar, new C1466b.a(), C1466b.a.f5431k);
            }
            if (constraintWidget4.m6075R() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || zM6198a3) {
                if (!constraintWidget4.m6107g0() && constraintAnchor12 == constraintWidget4.f5334N) {
                    constraintWidget4.m6131s0(iM6024e3);
                    m6206i(constraintWidget4, bVar);
                }
            }
        }
    }
}
