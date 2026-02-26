package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.widgets.e */
/* loaded from: classes3.dex */
public class C1482e extends AbstractC1485h {

    /* renamed from: z1 */
    public ConstraintWidget[] f5559z1;

    /* renamed from: c1 */
    public int f5536c1 = -1;

    /* renamed from: d1 */
    public int f5537d1 = -1;

    /* renamed from: e1 */
    public int f5538e1 = -1;

    /* renamed from: f1 */
    public int f5539f1 = -1;

    /* renamed from: g1 */
    public int f5540g1 = -1;

    /* renamed from: h1 */
    public int f5541h1 = -1;

    /* renamed from: i1 */
    public float f5542i1 = 0.5f;

    /* renamed from: j1 */
    public float f5543j1 = 0.5f;

    /* renamed from: k1 */
    public float f5544k1 = 0.5f;

    /* renamed from: l1 */
    public float f5545l1 = 0.5f;

    /* renamed from: m1 */
    public float f5546m1 = 0.5f;

    /* renamed from: n1 */
    public float f5547n1 = 0.5f;

    /* renamed from: o1 */
    public int f5548o1 = 0;

    /* renamed from: p1 */
    public int f5549p1 = 0;

    /* renamed from: q1 */
    public int f5550q1 = 2;

    /* renamed from: r1 */
    public int f5551r1 = 2;

    /* renamed from: s1 */
    public int f5552s1 = 0;

    /* renamed from: t1 */
    public int f5553t1 = -1;

    /* renamed from: u1 */
    public int f5554u1 = 0;

    /* renamed from: v1 */
    public ArrayList f5555v1 = new ArrayList();

    /* renamed from: w1 */
    public ConstraintWidget[] f5556w1 = null;

    /* renamed from: x1 */
    public ConstraintWidget[] f5557x1 = null;

    /* renamed from: y1 */
    public int[] f5558y1 = null;

    /* renamed from: A1 */
    public int f5535A1 = 0;

    /* renamed from: androidx.constraintlayout.solver.widgets.e$a */
    public class a {

        /* renamed from: a */
        public int f5560a;

        /* renamed from: d */
        public ConstraintAnchor f5563d;

        /* renamed from: e */
        public ConstraintAnchor f5564e;

        /* renamed from: f */
        public ConstraintAnchor f5565f;

        /* renamed from: g */
        public ConstraintAnchor f5566g;

        /* renamed from: h */
        public int f5567h;

        /* renamed from: i */
        public int f5568i;

        /* renamed from: j */
        public int f5569j;

        /* renamed from: k */
        public int f5570k;

        /* renamed from: q */
        public int f5576q;

        /* renamed from: b */
        public ConstraintWidget f5561b = null;

        /* renamed from: c */
        public int f5562c = 0;

        /* renamed from: l */
        public int f5571l = 0;

        /* renamed from: m */
        public int f5572m = 0;

        /* renamed from: n */
        public int f5573n = 0;

        /* renamed from: o */
        public int f5574o = 0;

        /* renamed from: p */
        public int f5575p = 0;

        public a(int i11, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i12) {
            this.f5567h = 0;
            this.f5568i = 0;
            this.f5569j = 0;
            this.f5570k = 0;
            this.f5576q = 0;
            this.f5560a = i11;
            this.f5563d = constraintAnchor;
            this.f5564e = constraintAnchor2;
            this.f5565f = constraintAnchor3;
            this.f5566g = constraintAnchor4;
            this.f5567h = C1482e.this.m6342l1();
            this.f5568i = C1482e.this.m6344n1();
            this.f5569j = C1482e.this.m6343m1();
            this.f5570k = C1482e.this.m6341k1();
            this.f5576q = i12;
        }

        /* renamed from: b */
        public void m6314b(ConstraintWidget constraintWidget) {
            if (this.f5560a == 0) {
                int iM6289X1 = C1482e.this.m6289X1(constraintWidget, this.f5576q);
                if (constraintWidget.m6043B() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f5575p++;
                    iM6289X1 = 0;
                }
                this.f5571l += iM6289X1 + (constraintWidget.m6079T() != 8 ? C1482e.this.f5548o1 : 0);
                int iM6288W1 = C1482e.this.m6288W1(constraintWidget, this.f5576q);
                if (this.f5561b == null || this.f5562c < iM6288W1) {
                    this.f5561b = constraintWidget;
                    this.f5562c = iM6288W1;
                    this.f5572m = iM6288W1;
                }
            } else {
                int iM6289X12 = C1482e.this.m6289X1(constraintWidget, this.f5576q);
                int iM6288W12 = C1482e.this.m6288W1(constraintWidget, this.f5576q);
                if (constraintWidget.m6075R() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f5575p++;
                    iM6288W12 = 0;
                }
                this.f5572m += iM6288W12 + (constraintWidget.m6079T() != 8 ? C1482e.this.f5549p1 : 0);
                if (this.f5561b == null || this.f5562c < iM6289X12) {
                    this.f5561b = constraintWidget;
                    this.f5562c = iM6289X12;
                    this.f5571l = iM6289X12;
                }
            }
            this.f5574o++;
        }

        /* renamed from: c */
        public void m6315c() {
            this.f5562c = 0;
            this.f5561b = null;
            this.f5571l = 0;
            this.f5572m = 0;
            this.f5573n = 0;
            this.f5574o = 0;
            this.f5575p = 0;
        }

        /* renamed from: d */
        public void m6316d(boolean z11, int i11, boolean z12) {
            ConstraintWidget constraintWidget;
            int i12 = this.f5574o;
            for (int i13 = 0; i13 < i12 && this.f5573n + i13 < C1482e.this.f5535A1; i13++) {
                ConstraintWidget constraintWidget2 = C1482e.this.f5559z1[this.f5573n + i13];
                if (constraintWidget2 != null) {
                    constraintWidget2.m6117l0();
                }
            }
            if (i12 == 0 || this.f5561b == null) {
                return;
            }
            boolean z13 = z12 && i11 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z11 ? (i12 - 1) - i16 : i16;
                if (this.f5573n + i17 >= C1482e.this.f5535A1) {
                    break;
                }
                if (C1482e.this.f5559z1[this.f5573n + i17].m6079T() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            ConstraintWidget constraintWidget3 = null;
            if (this.f5560a != 0) {
                ConstraintWidget constraintWidget4 = this.f5561b;
                constraintWidget4.m6044B0(C1482e.this.f5536c1);
                int i18 = this.f5567h;
                if (i11 > 0) {
                    i18 += C1482e.this.f5548o1;
                }
                if (z11) {
                    constraintWidget4.f5331L.m6020a(this.f5565f, i18);
                    if (z12) {
                        constraintWidget4.f5327J.m6020a(this.f5563d, this.f5569j);
                    }
                    if (i11 > 0) {
                        this.f5565f.f5301d.f5327J.m6020a(constraintWidget4.f5331L, 0);
                    }
                } else {
                    constraintWidget4.f5327J.m6020a(this.f5563d, i18);
                    if (z12) {
                        constraintWidget4.f5331L.m6020a(this.f5565f, this.f5569j);
                    }
                    if (i11 > 0) {
                        this.f5563d.f5301d.f5331L.m6020a(constraintWidget4.f5327J, 0);
                    }
                }
                int i19 = 0;
                while (i19 < i12 && this.f5573n + i19 < C1482e.this.f5535A1) {
                    ConstraintWidget constraintWidget5 = C1482e.this.f5559z1[this.f5573n + i19];
                    if (i19 == 0) {
                        constraintWidget5.m6114k(constraintWidget5.f5329K, this.f5564e, this.f5568i);
                        int i21 = C1482e.this.f5537d1;
                        float f11 = C1482e.this.f5543j1;
                        if (this.f5573n == 0 && C1482e.this.f5539f1 != -1) {
                            i21 = C1482e.this.f5539f1;
                            f11 = C1482e.this.f5545l1;
                        } else if (z12 && C1482e.this.f5541h1 != -1) {
                            i21 = C1482e.this.f5541h1;
                            f11 = C1482e.this.f5547n1;
                        }
                        constraintWidget5.m6078S0(i21);
                        constraintWidget5.m6076R0(f11);
                    }
                    if (i19 == i12 - 1) {
                        constraintWidget5.m6114k(constraintWidget5.f5333M, this.f5566g, this.f5570k);
                    }
                    if (constraintWidget3 != null) {
                        constraintWidget5.f5329K.m6020a(constraintWidget3.f5333M, C1482e.this.f5549p1);
                        if (i19 == i14) {
                            constraintWidget5.f5329K.m6040u(this.f5568i);
                        }
                        constraintWidget3.f5333M.m6020a(constraintWidget5.f5329K, 0);
                        if (i19 == i15 + 1) {
                            constraintWidget3.f5333M.m6040u(this.f5570k);
                        }
                    }
                    if (constraintWidget5 != constraintWidget4) {
                        if (z11) {
                            int i22 = C1482e.this.f5550q1;
                            if (i22 == 0) {
                                constraintWidget5.f5331L.m6020a(constraintWidget4.f5331L, 0);
                            } else if (i22 == 1) {
                                constraintWidget5.f5327J.m6020a(constraintWidget4.f5327J, 0);
                            } else if (i22 == 2) {
                                constraintWidget5.f5327J.m6020a(constraintWidget4.f5327J, 0);
                                constraintWidget5.f5331L.m6020a(constraintWidget4.f5331L, 0);
                            }
                        } else {
                            int i23 = C1482e.this.f5550q1;
                            if (i23 == 0) {
                                constraintWidget5.f5327J.m6020a(constraintWidget4.f5327J, 0);
                            } else if (i23 == 1) {
                                constraintWidget5.f5331L.m6020a(constraintWidget4.f5331L, 0);
                            } else if (i23 == 2) {
                                if (z13) {
                                    constraintWidget5.f5327J.m6020a(this.f5563d, this.f5567h);
                                    constraintWidget5.f5331L.m6020a(this.f5565f, this.f5569j);
                                } else {
                                    constraintWidget5.f5327J.m6020a(constraintWidget4.f5327J, 0);
                                    constraintWidget5.f5331L.m6020a(constraintWidget4.f5331L, 0);
                                }
                            }
                        }
                    }
                    i19++;
                    constraintWidget3 = constraintWidget5;
                }
                return;
            }
            ConstraintWidget constraintWidget6 = this.f5561b;
            constraintWidget6.m6078S0(C1482e.this.f5537d1);
            int i24 = this.f5568i;
            if (i11 > 0) {
                i24 += C1482e.this.f5549p1;
            }
            constraintWidget6.f5329K.m6020a(this.f5564e, i24);
            if (z12) {
                constraintWidget6.f5333M.m6020a(this.f5566g, this.f5570k);
            }
            if (i11 > 0) {
                this.f5564e.f5301d.f5333M.m6020a(constraintWidget6.f5329K, 0);
            }
            if (C1482e.this.f5551r1 != 3 || constraintWidget6.m6087X()) {
                constraintWidget = constraintWidget6;
            } else {
                for (int i25 = 0; i25 < i12; i25++) {
                    int i26 = z11 ? (i12 - 1) - i25 : i25;
                    if (this.f5573n + i26 >= C1482e.this.f5535A1) {
                        break;
                    }
                    constraintWidget = C1482e.this.f5559z1[this.f5573n + i26];
                    if (constraintWidget.m6087X()) {
                        break;
                    }
                }
                constraintWidget = constraintWidget6;
            }
            int i27 = 0;
            while (i27 < i12) {
                int i28 = z11 ? (i12 - 1) - i27 : i27;
                if (this.f5573n + i28 >= C1482e.this.f5535A1) {
                    return;
                }
                ConstraintWidget constraintWidget7 = C1482e.this.f5559z1[this.f5573n + i28];
                if (i27 == 0) {
                    constraintWidget7.m6114k(constraintWidget7.f5327J, this.f5563d, this.f5567h);
                }
                if (i28 == 0) {
                    int i29 = C1482e.this.f5536c1;
                    float f12 = C1482e.this.f5542i1;
                    if (this.f5573n == 0 && C1482e.this.f5538e1 != -1) {
                        i29 = C1482e.this.f5538e1;
                        f12 = C1482e.this.f5544k1;
                    } else if (z12 && C1482e.this.f5540g1 != -1) {
                        i29 = C1482e.this.f5540g1;
                        f12 = C1482e.this.f5546m1;
                    }
                    constraintWidget7.m6044B0(i29);
                    constraintWidget7.m6042A0(f12);
                }
                if (i27 == i12 - 1) {
                    constraintWidget7.m6114k(constraintWidget7.f5331L, this.f5565f, this.f5569j);
                }
                if (constraintWidget3 != null) {
                    constraintWidget7.f5327J.m6020a(constraintWidget3.f5331L, C1482e.this.f5548o1);
                    if (i27 == i14) {
                        constraintWidget7.f5327J.m6040u(this.f5567h);
                    }
                    constraintWidget3.f5331L.m6020a(constraintWidget7.f5327J, 0);
                    if (i27 == i15 + 1) {
                        constraintWidget3.f5331L.m6040u(this.f5569j);
                    }
                }
                if (constraintWidget7 != constraintWidget6) {
                    if (C1482e.this.f5551r1 == 3 && constraintWidget.m6087X() && constraintWidget7 != constraintWidget && constraintWidget7.m6087X()) {
                        constraintWidget7.f5334N.m6020a(constraintWidget.f5334N, 0);
                    } else {
                        int i31 = C1482e.this.f5551r1;
                        if (i31 == 0) {
                            constraintWidget7.f5329K.m6020a(constraintWidget6.f5329K, 0);
                        } else if (i31 == 1) {
                            constraintWidget7.f5333M.m6020a(constraintWidget6.f5333M, 0);
                        } else if (z13) {
                            constraintWidget7.f5329K.m6020a(this.f5564e, this.f5568i);
                            constraintWidget7.f5333M.m6020a(this.f5566g, this.f5570k);
                        } else {
                            constraintWidget7.f5329K.m6020a(constraintWidget6.f5329K, 0);
                            constraintWidget7.f5333M.m6020a(constraintWidget6.f5333M, 0);
                        }
                    }
                }
                i27++;
                constraintWidget3 = constraintWidget7;
            }
        }

        /* renamed from: e */
        public int m6317e() {
            return this.f5560a == 1 ? this.f5572m - C1482e.this.f5549p1 : this.f5572m;
        }

        /* renamed from: f */
        public int m6318f() {
            return this.f5560a == 0 ? this.f5571l - C1482e.this.f5548o1 : this.f5571l;
        }

        /* renamed from: g */
        public void m6319g(int i11) {
            int i12 = this.f5575p;
            if (i12 == 0) {
                return;
            }
            int i13 = this.f5574o;
            int i14 = i11 / i12;
            for (int i15 = 0; i15 < i13 && this.f5573n + i15 < C1482e.this.f5535A1; i15++) {
                ConstraintWidget constraintWidget = C1482e.this.f5559z1[this.f5573n + i15];
                if (this.f5560a == 0) {
                    if (constraintWidget != null && constraintWidget.m6043B() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f5377p == 0) {
                        C1482e.this.m6345p1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i14, constraintWidget.m6075R(), constraintWidget.m6142y());
                    }
                } else if (constraintWidget != null && constraintWidget.m6075R() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f5379q == 0) {
                    int i16 = i14;
                    C1482e.this.m6345p1(constraintWidget, constraintWidget.m6043B(), constraintWidget.m6081U(), ConstraintWidget.DimensionBehaviour.FIXED, i16);
                    i14 = i16;
                }
            }
            m6320h();
        }

        /* renamed from: h */
        public final void m6320h() {
            this.f5571l = 0;
            this.f5572m = 0;
            this.f5561b = null;
            this.f5562c = 0;
            int i11 = this.f5574o;
            for (int i12 = 0; i12 < i11 && this.f5573n + i12 < C1482e.this.f5535A1; i12++) {
                ConstraintWidget constraintWidget = C1482e.this.f5559z1[this.f5573n + i12];
                if (this.f5560a == 0) {
                    int iM6081U = constraintWidget.m6081U();
                    int i13 = C1482e.this.f5548o1;
                    if (constraintWidget.m6079T() == 8) {
                        i13 = 0;
                    }
                    this.f5571l += iM6081U + i13;
                    int iM6288W1 = C1482e.this.m6288W1(constraintWidget, this.f5576q);
                    if (this.f5561b == null || this.f5562c < iM6288W1) {
                        this.f5561b = constraintWidget;
                        this.f5562c = iM6288W1;
                        this.f5572m = iM6288W1;
                    }
                } else {
                    int iM6289X1 = C1482e.this.m6289X1(constraintWidget, this.f5576q);
                    int iM6288W12 = C1482e.this.m6288W1(constraintWidget, this.f5576q);
                    int i14 = C1482e.this.f5549p1;
                    if (constraintWidget.m6079T() == 8) {
                        i14 = 0;
                    }
                    this.f5572m += iM6288W12 + i14;
                    if (this.f5561b == null || this.f5562c < iM6289X1) {
                        this.f5561b = constraintWidget;
                        this.f5562c = iM6289X1;
                        this.f5571l = iM6289X1;
                    }
                }
            }
        }

        /* renamed from: i */
        public void m6321i(int i11) {
            this.f5573n = i11;
        }

        /* renamed from: j */
        public void m6322j(int i11, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i12, int i13, int i14, int i15, int i16) {
            this.f5560a = i11;
            this.f5563d = constraintAnchor;
            this.f5564e = constraintAnchor2;
            this.f5565f = constraintAnchor3;
            this.f5566g = constraintAnchor4;
            this.f5567h = i12;
            this.f5568i = i13;
            this.f5569j = i14;
            this.f5570k = i15;
            this.f5576q = i16;
        }
    }

    /* renamed from: V1 */
    public final void m6287V1(boolean z11) {
        ConstraintWidget constraintWidget;
        if (this.f5558y1 == null || this.f5557x1 == null || this.f5556w1 == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f5535A1; i11++) {
            this.f5559z1[i11].m6117l0();
        }
        int[] iArr = this.f5558y1;
        int i12 = iArr[0];
        int i13 = iArr[1];
        ConstraintWidget constraintWidget2 = null;
        for (int i14 = 0; i14 < i12; i14++) {
            ConstraintWidget constraintWidget3 = this.f5557x1[z11 ? (i12 - i14) - 1 : i14];
            if (constraintWidget3 != null && constraintWidget3.m6079T() != 8) {
                if (i14 == 0) {
                    constraintWidget3.m6114k(constraintWidget3.f5327J, this.f5327J, m6342l1());
                    constraintWidget3.m6044B0(this.f5536c1);
                    constraintWidget3.m6042A0(this.f5542i1);
                }
                if (i14 == i12 - 1) {
                    constraintWidget3.m6114k(constraintWidget3.f5331L, this.f5331L, m6343m1());
                }
                if (i14 > 0) {
                    constraintWidget3.m6114k(constraintWidget3.f5327J, constraintWidget2.f5331L, this.f5548o1);
                    constraintWidget2.m6114k(constraintWidget2.f5331L, constraintWidget3.f5327J, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
        }
        for (int i15 = 0; i15 < i13; i15++) {
            ConstraintWidget constraintWidget4 = this.f5556w1[i15];
            if (constraintWidget4 != null && constraintWidget4.m6079T() != 8) {
                if (i15 == 0) {
                    constraintWidget4.m6114k(constraintWidget4.f5329K, this.f5329K, m6344n1());
                    constraintWidget4.m6078S0(this.f5537d1);
                    constraintWidget4.m6076R0(this.f5543j1);
                }
                if (i15 == i13 - 1) {
                    constraintWidget4.m6114k(constraintWidget4.f5333M, this.f5333M, m6341k1());
                }
                if (i15 > 0) {
                    constraintWidget4.m6114k(constraintWidget4.f5329K, constraintWidget2.f5333M, this.f5549p1);
                    constraintWidget2.m6114k(constraintWidget2.f5333M, constraintWidget4.f5329K, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.f5554u1 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                ConstraintWidget[] constraintWidgetArr = this.f5559z1;
                if (i18 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i18]) != null && constraintWidget.m6079T() != 8) {
                    ConstraintWidget constraintWidget5 = this.f5557x1[i16];
                    ConstraintWidget constraintWidget6 = this.f5556w1[i17];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.m6114k(constraintWidget.f5327J, constraintWidget5.f5327J, 0);
                        constraintWidget.m6114k(constraintWidget.f5331L, constraintWidget5.f5331L, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.m6114k(constraintWidget.f5329K, constraintWidget6.f5329K, 0);
                        constraintWidget.m6114k(constraintWidget.f5333M, constraintWidget6.f5333M, 0);
                    }
                }
            }
        }
    }

    /* renamed from: W1 */
    public final int m6288W1(ConstraintWidget constraintWidget, int i11) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m6075R() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i12 = constraintWidget.f5379q;
            if (i12 == 0) {
                return 0;
            }
            if (i12 == 2) {
                int i13 = (int) (constraintWidget.f5393x * i11);
                if (i13 != constraintWidget.m6142y()) {
                    constraintWidget.m6066M0(true);
                    m6345p1(constraintWidget, constraintWidget.m6043B(), constraintWidget.m6081U(), ConstraintWidget.DimensionBehaviour.FIXED, i13);
                }
                return i13;
            }
            constraintWidget2 = constraintWidget;
            if (i12 == 1) {
                return constraintWidget2.m6142y();
            }
            if (i12 == 3) {
                return (int) ((constraintWidget2.m6081U() * constraintWidget2.f5345Y) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.m6142y();
    }

    /* renamed from: X1 */
    public final int m6289X1(ConstraintWidget constraintWidget, int i11) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m6043B() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i12 = constraintWidget.f5377p;
            if (i12 == 0) {
                return 0;
            }
            if (i12 == 2) {
                int i13 = (int) (constraintWidget.f5387u * i11);
                if (i13 != constraintWidget.m6081U()) {
                    constraintWidget.m6066M0(true);
                    m6345p1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i13, constraintWidget.m6075R(), constraintWidget.m6142y());
                }
                return i13;
            }
            constraintWidget2 = constraintWidget;
            if (i12 == 1) {
                return constraintWidget2.m6081U();
            }
            if (i12 == 3) {
                return (int) ((constraintWidget2.m6142y() * constraintWidget2.f5345Y) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.m6081U();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* renamed from: Y1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6290Y1(androidx.constraintlayout.solver.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.C1482e.m6290Y1(androidx.constraintlayout.solver.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    /* renamed from: Z1 */
    public final void m6291Z1(ConstraintWidget[] constraintWidgetArr, int i11, int i12, int i13, int[] iArr) {
        int i14;
        C1482e c1482e;
        int i15;
        ConstraintAnchor constraintAnchor;
        int i16;
        C1482e c1482e2 = this;
        if (i11 == 0) {
            return;
        }
        c1482e2.f5555v1.clear();
        int i17 = i13;
        a aVar = c1482e2.new a(i12, c1482e2.f5327J, c1482e2.f5329K, c1482e2.f5331L, c1482e2.f5333M, i17);
        c1482e2.f5555v1.add(aVar);
        if (i12 == 0) {
            i14 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i11) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i19];
                int iM6289X1 = c1482e2.m6289X1(constraintWidget, i17);
                if (constraintWidget.m6043B() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i14++;
                }
                int i21 = i14;
                boolean z11 = (i18 == i17 || (c1482e2.f5548o1 + i18) + iM6289X1 > i17) && aVar.f5561b != null;
                if (!z11 && i19 > 0 && (i16 = c1482e2.f5553t1) > 0 && i19 % i16 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = c1482e2.new a(i12, c1482e2.f5327J, c1482e2.f5329K, c1482e2.f5331L, c1482e2.f5333M, i17);
                    aVar.m6321i(i19);
                    c1482e2.f5555v1.add(aVar);
                } else {
                    if (i19 > 0) {
                        i18 += c1482e2.f5548o1 + iM6289X1;
                    }
                    aVar.m6314b(constraintWidget);
                    i19++;
                    i14 = i21;
                }
                i18 = iM6289X1;
                aVar.m6314b(constraintWidget);
                i19++;
                i14 = i21;
            }
        } else {
            i14 = 0;
            int i22 = 0;
            int i23 = 0;
            while (i23 < i11) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i23];
                int iM6288W1 = c1482e2.m6288W1(constraintWidget2, i17);
                if (constraintWidget2.m6075R() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i14++;
                }
                int i24 = i14;
                boolean z12 = (i22 == i17 || (c1482e2.f5549p1 + i22) + iM6288W1 > i17) && aVar.f5561b != null;
                if (!z12 && i23 > 0 && (i15 = c1482e2.f5553t1) > 0 && i23 % i15 == 0) {
                    z12 = true;
                }
                if (z12) {
                    aVar = c1482e2.new a(i12, c1482e2.f5327J, c1482e2.f5329K, c1482e2.f5331L, c1482e2.f5333M, i17);
                    c1482e = c1482e2;
                    aVar.m6321i(i23);
                    c1482e.f5555v1.add(aVar);
                } else {
                    c1482e = c1482e2;
                    if (i23 > 0) {
                        i22 += c1482e.f5549p1 + iM6288W1;
                    }
                    aVar.m6314b(constraintWidget2);
                    i23++;
                    i17 = i13;
                    i14 = i24;
                    c1482e2 = c1482e;
                }
                i22 = iM6288W1;
                aVar.m6314b(constraintWidget2);
                i23++;
                i17 = i13;
                i14 = i24;
                c1482e2 = c1482e;
            }
        }
        C1482e c1482e3 = c1482e2;
        int size = c1482e3.f5555v1.size();
        ConstraintAnchor constraintAnchor2 = c1482e3.f5327J;
        ConstraintAnchor constraintAnchor3 = c1482e3.f5329K;
        ConstraintAnchor constraintAnchor4 = c1482e3.f5331L;
        ConstraintAnchor constraintAnchor5 = c1482e3.f5333M;
        int iM6342l1 = c1482e3.m6342l1();
        int iM6344n1 = c1482e3.m6344n1();
        int iM6343m1 = c1482e3.m6343m1();
        int iM6341k1 = c1482e3.m6341k1();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = c1482e3.m6043B();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z13 = dimensionBehaviourM6043B == dimensionBehaviour || c1482e3.m6075R() == dimensionBehaviour;
        if (i14 > 0 && z13) {
            for (int i25 = 0; i25 < size; i25++) {
                a aVar2 = (a) c1482e3.f5555v1.get(i25);
                if (i12 == 0) {
                    aVar2.m6319g(i13 - aVar2.m6318f());
                } else {
                    aVar2.m6319g(i13 - aVar2.m6317e());
                }
            }
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchor2;
        int iM6341k12 = iM6341k1;
        int i26 = 0;
        int iM6343m12 = iM6343m1;
        int i27 = iM6344n1;
        int i28 = iM6342l1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor5;
        ConstraintAnchor constraintAnchor8 = constraintAnchor4;
        ConstraintAnchor constraintAnchor9 = constraintAnchor3;
        int i29 = 0;
        for (int i31 = 0; i31 < size; i31++) {
            a aVar3 = (a) c1482e3.f5555v1.get(i31);
            if (i12 == 0) {
                if (i31 < size - 1) {
                    constraintAnchor7 = ((a) c1482e3.f5555v1.get(i31 + 1)).f5561b.f5329K;
                    iM6341k12 = 0;
                } else {
                    constraintAnchor7 = c1482e3.f5333M;
                    iM6341k12 = c1482e3.m6341k1();
                }
                ConstraintAnchor constraintAnchor10 = aVar3.f5561b.f5333M;
                int i32 = i29;
                aVar3.m6322j(i12, constraintAnchor6, constraintAnchor9, constraintAnchor8, constraintAnchor7, i28, i27, iM6343m12, iM6341k12, i13);
                int iMax = Math.max(i26, aVar3.m6318f());
                int iM6317e = aVar3.m6317e() + i32;
                if (i31 > 0) {
                    iM6317e += c1482e3.f5549p1;
                }
                i29 = iM6317e;
                i26 = iMax;
                constraintAnchor9 = constraintAnchor10;
                i27 = 0;
            } else {
                int i33 = i26;
                int i34 = i29;
                if (i31 < size - 1) {
                    constraintAnchor = ((a) c1482e3.f5555v1.get(i31 + 1)).f5561b.f5327J;
                    iM6343m12 = 0;
                } else {
                    constraintAnchor = c1482e3.f5331L;
                    iM6343m12 = c1482e3.m6343m1();
                }
                constraintAnchor8 = constraintAnchor;
                ConstraintAnchor constraintAnchor11 = aVar3.f5561b.f5331L;
                aVar3.m6322j(i12, constraintAnchor6, constraintAnchor9, constraintAnchor8, constraintAnchor7, i28, i27, iM6343m12, iM6341k12, i13);
                int iM6318f = aVar3.m6318f() + i33;
                int iMax2 = Math.max(i34, aVar3.m6317e());
                if (i31 > 0) {
                    iM6318f += c1482e3.f5548o1;
                }
                int i35 = iM6318f;
                i29 = iMax2;
                i26 = i35;
                constraintAnchor6 = constraintAnchor11;
                i28 = 0;
            }
        }
        iArr[0] = i26;
        iArr[1] = i29;
    }

    /* renamed from: a2 */
    public final void m6292a2(ConstraintWidget[] constraintWidgetArr, int i11, int i12, int i13, int[] iArr) {
        a aVar;
        if (i11 == 0) {
            return;
        }
        if (this.f5555v1.size() == 0) {
            aVar = new a(i12, this.f5327J, this.f5329K, this.f5331L, this.f5333M, i13);
            this.f5555v1.add(aVar);
        } else {
            a aVar2 = (a) this.f5555v1.get(0);
            aVar2.m6315c();
            aVar2.m6322j(i12, this.f5327J, this.f5329K, this.f5331L, this.f5333M, m6342l1(), m6344n1(), m6343m1(), m6341k1(), i13);
            aVar = aVar2;
        }
        for (int i14 = 0; i14 < i11; i14++) {
            aVar.m6314b(constraintWidgetArr[i14]);
        }
        iArr[0] = aVar.m6318f();
        iArr[1] = aVar.m6317e();
    }

    /* renamed from: b2 */
    public void m6293b2(float f11) {
        this.f5544k1 = f11;
    }

    /* renamed from: c2 */
    public void m6294c2(int i11) {
        this.f5538e1 = i11;
    }

    /* renamed from: d2 */
    public void m6295d2(float f11) {
        this.f5545l1 = f11;
    }

    /* renamed from: e2 */
    public void m6296e2(int i11) {
        this.f5539f1 = i11;
    }

    /* renamed from: f2 */
    public void m6297f2(int i11) {
        this.f5550q1 = i11;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: g */
    public void mo6106g(C1458c c1458c, boolean z11) {
        super.mo6106g(c1458c, z11);
        boolean zM6238C1 = m6063L() != null ? ((C1481d) m6063L()).m6238C1() : false;
        int i11 = this.f5552s1;
        if (i11 != 0) {
            if (i11 == 1) {
                int size = this.f5555v1.size();
                int i12 = 0;
                while (i12 < size) {
                    ((a) this.f5555v1.get(i12)).m6316d(zM6238C1, i12, i12 == size + (-1));
                    i12++;
                }
            } else if (i11 == 2) {
                m6287V1(zM6238C1);
            }
        } else if (this.f5555v1.size() > 0) {
            ((a) this.f5555v1.get(0)).m6316d(zM6238C1, 0, true);
        }
        m6348s1(false);
    }

    /* renamed from: g2 */
    public void m6298g2(float f11) {
        this.f5542i1 = f11;
    }

    /* renamed from: h2 */
    public void m6299h2(int i11) {
        this.f5548o1 = i11;
    }

    /* renamed from: i2 */
    public void m6300i2(int i11) {
        this.f5536c1 = i11;
    }

    /* renamed from: j2 */
    public void m6301j2(float f11) {
        this.f5546m1 = f11;
    }

    /* renamed from: k2 */
    public void m6302k2(int i11) {
        this.f5540g1 = i11;
    }

    /* renamed from: l2 */
    public void m6303l2(float f11) {
        this.f5547n1 = f11;
    }

    @Override // p319j2.C17384b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: m */
    public void mo6118m(ConstraintWidget constraintWidget, HashMap map) {
        super.mo6118m(constraintWidget, map);
        C1482e c1482e = (C1482e) constraintWidget;
        this.f5536c1 = c1482e.f5536c1;
        this.f5537d1 = c1482e.f5537d1;
        this.f5538e1 = c1482e.f5538e1;
        this.f5539f1 = c1482e.f5539f1;
        this.f5540g1 = c1482e.f5540g1;
        this.f5541h1 = c1482e.f5541h1;
        this.f5542i1 = c1482e.f5542i1;
        this.f5543j1 = c1482e.f5543j1;
        this.f5544k1 = c1482e.f5544k1;
        this.f5545l1 = c1482e.f5545l1;
        this.f5546m1 = c1482e.f5546m1;
        this.f5547n1 = c1482e.f5547n1;
        this.f5548o1 = c1482e.f5548o1;
        this.f5549p1 = c1482e.f5549p1;
        this.f5550q1 = c1482e.f5550q1;
        this.f5551r1 = c1482e.f5551r1;
        this.f5552s1 = c1482e.f5552s1;
        this.f5553t1 = c1482e.f5553t1;
        this.f5554u1 = c1482e.f5554u1;
    }

    /* renamed from: m2 */
    public void m6304m2(int i11) {
        this.f5541h1 = i11;
    }

    /* renamed from: n2 */
    public void m6305n2(int i11) {
        this.f5553t1 = i11;
    }

    @Override // androidx.constraintlayout.solver.widgets.AbstractC1485h
    /* renamed from: o1 */
    public void mo6306o1(int i11, int i12, int i13, int i14) {
        int i15;
        ConstraintWidget[] constraintWidgetArr;
        if (this.f50351O0 > 0 && !m6346q1()) {
            m6349t1(0, 0);
            m6348s1(false);
            return;
        }
        int iM6342l1 = m6342l1();
        int iM6343m1 = m6343m1();
        int iM6344n1 = m6344n1();
        int iM6341k1 = m6341k1();
        int[] iArr = new int[2];
        int i16 = (i12 - iM6342l1) - iM6343m1;
        int i17 = this.f5554u1;
        if (i17 == 1) {
            i16 = (i14 - iM6344n1) - iM6341k1;
        }
        int i18 = i16;
        if (i17 == 0) {
            if (this.f5536c1 == -1) {
                this.f5536c1 = 0;
            }
            if (this.f5537d1 == -1) {
                this.f5537d1 = 0;
            }
        } else {
            if (this.f5536c1 == -1) {
                this.f5536c1 = 0;
            }
            if (this.f5537d1 == -1) {
                this.f5537d1 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f50350N0;
        int i19 = 0;
        int i21 = 0;
        while (true) {
            i15 = this.f50351O0;
            if (i19 >= i15) {
                break;
            }
            if (this.f50350N0[i19].m6079T() == 8) {
                i21++;
            }
            i19++;
        }
        if (i21 > 0) {
            ConstraintWidget[] constraintWidgetArr3 = new ConstraintWidget[i15 - i21];
            int i22 = 0;
            i15 = 0;
            while (i22 < this.f50351O0) {
                ConstraintWidget constraintWidget = this.f50350N0[i22];
                ConstraintWidget[] constraintWidgetArr4 = constraintWidgetArr3;
                if (constraintWidget.m6079T() != 8) {
                    constraintWidgetArr4[i15] = constraintWidget;
                    i15++;
                }
                i22++;
                constraintWidgetArr3 = constraintWidgetArr4;
            }
            constraintWidgetArr = constraintWidgetArr3;
        } else {
            constraintWidgetArr = constraintWidgetArr2;
        }
        int i23 = i15;
        this.f5559z1 = constraintWidgetArr;
        this.f5535A1 = i23;
        int i24 = this.f5552s1;
        if (i24 == 0) {
            m6292a2(constraintWidgetArr, i23, this.f5554u1, i18, iArr);
        } else if (i24 == 1) {
            m6291Z1(constraintWidgetArr, i23, this.f5554u1, i18, iArr);
        } else if (i24 == 2) {
            m6290Y1(constraintWidgetArr, i23, this.f5554u1, i18, iArr);
        }
        int iMin = iArr[0] + iM6342l1 + iM6343m1;
        int iMin2 = iArr[1] + iM6344n1 + iM6341k1;
        if (i11 == 1073741824) {
            iMin = i12;
        } else if (i11 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i12);
        } else if (i11 != 0) {
            iMin = 0;
        }
        if (i13 == 1073741824) {
            iMin2 = i14;
        } else if (i13 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i14);
        } else if (i13 != 0) {
            iMin2 = 0;
        }
        m6349t1(iMin, iMin2);
        m6090Y0(iMin);
        m6145z0(iMin2);
        m6348s1(this.f50351O0 > 0);
    }

    /* renamed from: o2 */
    public void m6307o2(int i11) {
        this.f5554u1 = i11;
    }

    /* renamed from: p2 */
    public void m6308p2(int i11) {
        this.f5551r1 = i11;
    }

    /* renamed from: q2 */
    public void m6309q2(float f11) {
        this.f5543j1 = f11;
    }

    /* renamed from: r2 */
    public void m6310r2(int i11) {
        this.f5549p1 = i11;
    }

    /* renamed from: s2 */
    public void m6311s2(int i11) {
        this.f5537d1 = i11;
    }

    /* renamed from: t2 */
    public void m6312t2(int i11) {
        this.f5552s1 = i11;
    }
}
