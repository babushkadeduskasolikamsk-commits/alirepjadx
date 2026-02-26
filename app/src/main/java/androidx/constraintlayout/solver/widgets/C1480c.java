package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.c */
/* loaded from: classes.dex */
public class C1480c {

    /* renamed from: a */
    public ConstraintWidget f5485a;

    /* renamed from: b */
    public ConstraintWidget f5486b;

    /* renamed from: c */
    public ConstraintWidget f5487c;

    /* renamed from: d */
    public ConstraintWidget f5488d;

    /* renamed from: e */
    public ConstraintWidget f5489e;

    /* renamed from: f */
    public ConstraintWidget f5490f;

    /* renamed from: g */
    public ConstraintWidget f5491g;

    /* renamed from: h */
    public ArrayList f5492h;

    /* renamed from: i */
    public int f5493i;

    /* renamed from: j */
    public int f5494j;

    /* renamed from: k */
    public float f5495k = 0.0f;

    /* renamed from: l */
    public int f5496l;

    /* renamed from: m */
    public int f5497m;

    /* renamed from: n */
    public int f5498n;

    /* renamed from: o */
    public boolean f5499o;

    /* renamed from: p */
    public int f5500p;

    /* renamed from: q */
    public boolean f5501q;

    /* renamed from: r */
    public boolean f5502r;

    /* renamed from: s */
    public boolean f5503s;

    /* renamed from: t */
    public boolean f5504t;

    /* renamed from: u */
    public boolean f5505u;

    /* renamed from: v */
    public boolean f5506v;

    public C1480c(ConstraintWidget constraintWidget, int i11, boolean z11) {
        this.f5485a = constraintWidget;
        this.f5500p = i11;
        this.f5501q = z11;
    }

    /* renamed from: c */
    public static boolean m6232c(ConstraintWidget constraintWidget, int i11) {
        if (constraintWidget.m6079T() == 8 || constraintWidget.f5341U[i11] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            return false;
        }
        int i12 = constraintWidget.f5381r[i11];
        return i12 == 0 || i12 == 3;
    }

    /* renamed from: a */
    public void m6233a() {
        if (!this.f5506v) {
            m6234b();
        }
        this.f5506v = true;
    }

    /* renamed from: b */
    public final void m6234b() {
        int i11 = this.f5500p * 2;
        ConstraintWidget constraintWidget = this.f5485a;
        this.f5499o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z11 = false;
        while (!z11) {
            this.f5493i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.f5324H0;
            int i12 = this.f5500p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i12] = null;
            constraintWidget.f5322G0[i12] = null;
            if (constraintWidget.m6079T() != 8) {
                this.f5496l++;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v = constraintWidget.m6136v(this.f5500p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM6136v != dimensionBehaviour) {
                    this.f5497m += constraintWidget.m6051F(this.f5500p);
                }
                int iM6025f = this.f5497m + constraintWidget.f5338R[i11].m6025f();
                this.f5497m = iM6025f;
                int i13 = i11 + 1;
                this.f5497m = iM6025f + constraintWidget.f5338R[i13].m6025f();
                int iM6025f2 = this.f5498n + constraintWidget.f5338R[i11].m6025f();
                this.f5498n = iM6025f2;
                this.f5498n = iM6025f2 + constraintWidget.f5338R[i13].m6025f();
                if (this.f5486b == null) {
                    this.f5486b = constraintWidget;
                }
                this.f5488d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f5341U;
                int i14 = this.f5500p;
                if (dimensionBehaviourArr[i14] == dimensionBehaviour) {
                    int i15 = constraintWidget.f5381r[i14];
                    if (i15 == 0 || i15 == 3 || i15 == 2) {
                        this.f5494j++;
                        float f11 = constraintWidget.f5320F0[i14];
                        if (f11 > 0.0f) {
                            this.f5495k += f11;
                        }
                        if (m6232c(constraintWidget, i14)) {
                            if (f11 < 0.0f) {
                                this.f5502r = true;
                            } else {
                                this.f5503s = true;
                            }
                            if (this.f5492h == null) {
                                this.f5492h = new ArrayList();
                            }
                            this.f5492h.add(constraintWidget);
                        }
                        if (this.f5490f == null) {
                            this.f5490f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f5491g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.f5322G0[this.f5500p] = constraintWidget;
                        }
                        this.f5491g = constraintWidget;
                    }
                    if (this.f5500p == 0) {
                        if (constraintWidget.f5377p != 0 || constraintWidget.f5383s != 0 || constraintWidget.f5385t != 0) {
                            this.f5499o = false;
                        }
                    } else if (constraintWidget.f5379q != 0 || constraintWidget.f5389v != 0 || constraintWidget.f5391w != 0) {
                        this.f5499o = false;
                    }
                    if (constraintWidget.f5345Y != 0.0f) {
                        this.f5499o = false;
                        this.f5505u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.f5324H0[this.f5500p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.f5338R[i11 + 1].f5303f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f5301d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.f5338R[i11].f5303f;
                if (constraintAnchor2 != null && constraintAnchor2.f5301d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z11 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f5486b;
        if (constraintWidget6 != null) {
            this.f5497m -= constraintWidget6.f5338R[i11].m6025f();
        }
        ConstraintWidget constraintWidget7 = this.f5488d;
        if (constraintWidget7 != null) {
            this.f5497m -= constraintWidget7.f5338R[i11 + 1].m6025f();
        }
        this.f5487c = constraintWidget;
        if (this.f5500p == 0 && this.f5501q) {
            this.f5489e = constraintWidget;
        } else {
            this.f5489e = this.f5485a;
        }
        this.f5504t = this.f5503s && this.f5502r;
    }
}
