package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import p319j2.InterfaceC17383a;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.k */
/* loaded from: classes.dex */
public class C1475k extends WidgetRun {

    /* renamed from: k */
    public static int[] f5457k = new int[2];

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.k$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5458a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f5458a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5458a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5458a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1475k(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f5424h.f5409e = DependencyNode.Type.LEFT;
        this.f5425i.f5409e = DependencyNode.Type.RIGHT;
        this.f5422f = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02ce  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6155a(androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d r14) {
        /*
            Method dump skipped, instructions count: 1075
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.C1475k.mo6155a(androidx.constraintlayout.solver.widgets.analyzer.d):void");
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: d */
    public void mo6161d() {
        ConstraintWidget constraintWidgetM6063L;
        ConstraintWidget constraintWidgetM6063L2;
        ConstraintWidget constraintWidget = this.f5418b;
        if (constraintWidget.f5347a) {
            this.f5421e.mo6158d(constraintWidget.m6081U());
        }
        if (this.f5421e.f5414j) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f5420d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (((constraintWidgetM6063L = this.f5418b.m6063L()) != null && constraintWidgetM6063L.m6043B() == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidgetM6063L.m6043B() == dimensionBehaviour2)) {
                m6159b(this.f5424h, constraintWidgetM6063L.f5355e.f5424h, this.f5418b.f5327J.m6025f());
                m6159b(this.f5425i, constraintWidgetM6063L.f5355e.f5425i, -this.f5418b.f5331L.m6025f());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = this.f5418b.m6043B();
            this.f5420d = dimensionBehaviourM6043B;
            if (dimensionBehaviourM6043B != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviourM6043B == dimensionBehaviour3 && (((constraintWidgetM6063L2 = this.f5418b.m6063L()) != null && constraintWidgetM6063L2.m6043B() == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidgetM6063L2.m6043B() == dimensionBehaviour3)) {
                    int iM6081U = (constraintWidgetM6063L2.m6081U() - this.f5418b.f5327J.m6025f()) - this.f5418b.f5331L.m6025f();
                    m6159b(this.f5424h, constraintWidgetM6063L2.f5355e.f5424h, this.f5418b.f5327J.m6025f());
                    m6159b(this.f5425i, constraintWidgetM6063L2.f5355e.f5425i, -this.f5418b.f5331L.m6025f());
                    this.f5421e.mo6158d(iM6081U);
                    return;
                }
                if (this.f5420d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f5421e.mo6158d(this.f5418b.m6081U());
                }
            }
        }
        C1470f c1470f = this.f5421e;
        if (c1470f.f5414j) {
            ConstraintWidget constraintWidget2 = this.f5418b;
            if (constraintWidget2.f5347a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f5338R;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f5303f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f5303f != null) {
                    if (constraintWidget2.m6097c0()) {
                        this.f5424h.f5410f = this.f5418b.f5338R[0].m6025f();
                        this.f5425i.f5410f = -this.f5418b.f5338R[1].m6025f();
                        return;
                    }
                    DependencyNode dependencyNodeM6165h = m6165h(this.f5418b.f5338R[0]);
                    if (dependencyNodeM6165h != null) {
                        m6159b(this.f5424h, dependencyNodeM6165h, this.f5418b.f5338R[0].m6025f());
                    }
                    DependencyNode dependencyNodeM6165h2 = m6165h(this.f5418b.f5338R[1]);
                    if (dependencyNodeM6165h2 != null) {
                        m6159b(this.f5425i, dependencyNodeM6165h2, -this.f5418b.f5338R[1].m6025f());
                    }
                    this.f5424h.f5406b = true;
                    this.f5425i.f5406b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeM6165h3 = m6165h(constraintAnchor);
                    if (dependencyNodeM6165h3 != null) {
                        m6159b(this.f5424h, dependencyNodeM6165h3, this.f5418b.f5338R[0].m6025f());
                        m6159b(this.f5425i, this.f5424h, this.f5421e.f5411g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f5303f != null) {
                    DependencyNode dependencyNodeM6165h4 = m6165h(constraintAnchor3);
                    if (dependencyNodeM6165h4 != null) {
                        m6159b(this.f5425i, dependencyNodeM6165h4, -this.f5418b.f5338R[1].m6025f());
                        m6159b(this.f5424h, this.f5425i, -this.f5421e.f5411g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof InterfaceC17383a) || constraintWidget2.m6063L() == null || this.f5418b.mo6124p(ConstraintAnchor.Type.CENTER).f5303f != null) {
                    return;
                }
                m6159b(this.f5424h, this.f5418b.m6063L().f5355e.f5424h, this.f5418b.m6083V());
                m6159b(this.f5425i, this.f5424h, this.f5421e.f5411g);
                return;
            }
        }
        if (this.f5420d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f5418b;
            int i11 = constraintWidget3.f5377p;
            if (i11 == 2) {
                ConstraintWidget constraintWidgetM6063L3 = constraintWidget3.m6063L();
                if (constraintWidgetM6063L3 != null) {
                    C1470f c1470f2 = constraintWidgetM6063L3.f5357f.f5421e;
                    this.f5421e.f5416l.add(c1470f2);
                    c1470f2.f5415k.add(this.f5421e);
                    C1470f c1470f3 = this.f5421e;
                    c1470f3.f5406b = true;
                    c1470f3.f5415k.add(this.f5424h);
                    this.f5421e.f5415k.add(this.f5425i);
                }
            } else if (i11 == 3) {
                if (constraintWidget3.f5379q == 3) {
                    this.f5424h.f5405a = this;
                    this.f5425i.f5405a = this;
                    C1477m c1477m = constraintWidget3.f5357f;
                    c1477m.f5424h.f5405a = this;
                    c1477m.f5425i.f5405a = this;
                    c1470f.f5405a = this;
                    if (constraintWidget3.m6103e0()) {
                        this.f5421e.f5416l.add(this.f5418b.f5357f.f5421e);
                        this.f5418b.f5357f.f5421e.f5415k.add(this.f5421e);
                        C1477m c1477m2 = this.f5418b.f5357f;
                        c1477m2.f5421e.f5405a = this;
                        this.f5421e.f5416l.add(c1477m2.f5424h);
                        this.f5421e.f5416l.add(this.f5418b.f5357f.f5425i);
                        this.f5418b.f5357f.f5424h.f5415k.add(this.f5421e);
                        this.f5418b.f5357f.f5425i.f5415k.add(this.f5421e);
                    } else if (this.f5418b.m6097c0()) {
                        this.f5418b.f5357f.f5421e.f5416l.add(this.f5421e);
                        this.f5421e.f5415k.add(this.f5418b.f5357f.f5421e);
                    } else {
                        this.f5418b.f5357f.f5421e.f5416l.add(this.f5421e);
                    }
                } else {
                    C1470f c1470f4 = constraintWidget3.f5357f.f5421e;
                    c1470f.f5416l.add(c1470f4);
                    c1470f4.f5415k.add(this.f5421e);
                    this.f5418b.f5357f.f5424h.f5415k.add(this.f5421e);
                    this.f5418b.f5357f.f5425i.f5415k.add(this.f5421e);
                    C1470f c1470f5 = this.f5421e;
                    c1470f5.f5406b = true;
                    c1470f5.f5415k.add(this.f5424h);
                    this.f5421e.f5415k.add(this.f5425i);
                    this.f5424h.f5416l.add(this.f5421e);
                    this.f5425i.f5416l.add(this.f5421e);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f5418b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.f5338R;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f5303f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f5303f != null) {
            if (constraintWidget4.m6097c0()) {
                this.f5424h.f5410f = this.f5418b.f5338R[0].m6025f();
                this.f5425i.f5410f = -this.f5418b.f5338R[1].m6025f();
                return;
            }
            DependencyNode dependencyNodeM6165h5 = m6165h(this.f5418b.f5338R[0]);
            DependencyNode dependencyNodeM6165h6 = m6165h(this.f5418b.f5338R[1]);
            dependencyNodeM6165h5.m6156b(this);
            dependencyNodeM6165h6.m6156b(this);
            this.f5426j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeM6165h7 = m6165h(constraintAnchor4);
            if (dependencyNodeM6165h7 != null) {
                m6159b(this.f5424h, dependencyNodeM6165h7, this.f5418b.f5338R[0].m6025f());
                m6160c(this.f5425i, this.f5424h, 1, this.f5421e);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f5303f != null) {
            DependencyNode dependencyNodeM6165h8 = m6165h(constraintAnchor6);
            if (dependencyNodeM6165h8 != null) {
                m6159b(this.f5425i, dependencyNodeM6165h8, -this.f5418b.f5338R[1].m6025f());
                m6160c(this.f5424h, this.f5425i, -1, this.f5421e);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof InterfaceC17383a) || constraintWidget4.m6063L() == null) {
            return;
        }
        m6159b(this.f5424h, this.f5418b.m6063L().f5355e.f5424h, this.f5418b.m6083V());
        m6160c(this.f5425i, this.f5424h, 1, this.f5421e);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo6162e() {
        DependencyNode dependencyNode = this.f5424h;
        if (dependencyNode.f5414j) {
            this.f5418b.m6092Z0(dependencyNode.f5411g);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public void mo6163f() {
        this.f5419c = null;
        this.f5424h.m6157c();
        this.f5425i.m6157c();
        this.f5421e.m6157c();
        this.f5423g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: m */
    public boolean mo6170m() {
        return this.f5420d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f5418b.f5377p == 0;
    }

    /* renamed from: q */
    public final void m6213q(int[] iArr, int i11, int i12, int i13, int i14, float f11, int i15) {
        int i16 = i12 - i11;
        int i17 = i14 - i13;
        if (i15 != -1) {
            if (i15 == 0) {
                iArr[0] = (int) ((i17 * f11) + 0.5f);
                iArr[1] = i17;
                return;
            } else {
                if (i15 != 1) {
                    return;
                }
                iArr[0] = i16;
                iArr[1] = (int) ((i16 * f11) + 0.5f);
                return;
            }
        }
        int i18 = (int) ((i17 * f11) + 0.5f);
        int i19 = (int) ((i16 / f11) + 0.5f);
        if (i18 <= i16) {
            iArr[0] = i18;
            iArr[1] = i17;
        } else if (i19 <= i17) {
            iArr[0] = i16;
            iArr[1] = i19;
        }
    }

    /* renamed from: r */
    public void m6214r() {
        this.f5423g = false;
        this.f5424h.m6157c();
        this.f5424h.f5414j = false;
        this.f5425i.m6157c();
        this.f5425i.f5414j = false;
        this.f5421e.f5414j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f5418b.m6134u();
    }
}
