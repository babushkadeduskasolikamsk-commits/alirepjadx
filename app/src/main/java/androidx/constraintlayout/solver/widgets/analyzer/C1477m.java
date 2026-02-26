package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import p319j2.InterfaceC17383a;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.m */
/* loaded from: classes.dex */
public class C1477m extends WidgetRun {

    /* renamed from: k */
    public DependencyNode f5467k;

    /* renamed from: l */
    public C1470f f5468l;

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.m$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5469a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f5469a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5469a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5469a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1477m(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f5467k = dependencyNode;
        this.f5468l = null;
        this.f5424h.f5409e = DependencyNode.Type.TOP;
        this.f5425i.f5409e = DependencyNode.Type.BOTTOM;
        dependencyNode.f5409e = DependencyNode.Type.BASELINE;
        this.f5422f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    public void mo6155a(InterfaceC1468d interfaceC1468d) {
        float f11;
        float fM6138w;
        float fM6138w2;
        int i11;
        int i12 = a.f5469a[this.f5426j.ordinal()];
        if (i12 == 1) {
            m6173p(interfaceC1468d);
        } else if (i12 == 2) {
            m6172o(interfaceC1468d);
        } else if (i12 == 3) {
            ConstraintWidget constraintWidget = this.f5418b;
            m6171n(interfaceC1468d, constraintWidget.f5329K, constraintWidget.f5333M, 1);
            return;
        }
        C1470f c1470f = this.f5421e;
        if (c1470f.f5407c && !c1470f.f5414j && this.f5420d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f5418b;
            int i13 = constraintWidget2.f5379q;
            if (i13 == 2) {
                ConstraintWidget constraintWidgetM6063L = constraintWidget2.m6063L();
                if (constraintWidgetM6063L != null) {
                    if (constraintWidgetM6063L.f5357f.f5421e.f5414j) {
                        this.f5421e.mo6158d((int) ((r7.f5411g * this.f5418b.f5393x) + 0.5f));
                    }
                }
            } else if (i13 == 3 && constraintWidget2.f5355e.f5421e.f5414j) {
                int iM6140x = constraintWidget2.m6140x();
                if (iM6140x == -1) {
                    ConstraintWidget constraintWidget3 = this.f5418b;
                    f11 = constraintWidget3.f5355e.f5421e.f5411g;
                    fM6138w = constraintWidget3.m6138w();
                } else if (iM6140x == 0) {
                    fM6138w2 = r7.f5355e.f5421e.f5411g * this.f5418b.m6138w();
                    i11 = (int) (fM6138w2 + 0.5f);
                    this.f5421e.mo6158d(i11);
                } else if (iM6140x != 1) {
                    i11 = 0;
                    this.f5421e.mo6158d(i11);
                } else {
                    ConstraintWidget constraintWidget4 = this.f5418b;
                    f11 = constraintWidget4.f5355e.f5421e.f5411g;
                    fM6138w = constraintWidget4.m6138w();
                }
                fM6138w2 = f11 / fM6138w;
                i11 = (int) (fM6138w2 + 0.5f);
                this.f5421e.mo6158d(i11);
            }
        }
        DependencyNode dependencyNode = this.f5424h;
        if (dependencyNode.f5407c) {
            DependencyNode dependencyNode2 = this.f5425i;
            if (dependencyNode2.f5407c) {
                if (dependencyNode.f5414j && dependencyNode2.f5414j && this.f5421e.f5414j) {
                    return;
                }
                if (!this.f5421e.f5414j && this.f5420d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget5 = this.f5418b;
                    if (constraintWidget5.f5377p == 0 && !constraintWidget5.m6103e0()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.f5424h.f5416l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.f5425i.f5416l.get(0);
                        int i14 = dependencyNode3.f5411g;
                        DependencyNode dependencyNode5 = this.f5424h;
                        int i15 = i14 + dependencyNode5.f5410f;
                        int i16 = dependencyNode4.f5411g + this.f5425i.f5410f;
                        dependencyNode5.mo6158d(i15);
                        this.f5425i.mo6158d(i16);
                        this.f5421e.mo6158d(i16 - i15);
                        return;
                    }
                }
                if (!this.f5421e.f5414j && this.f5420d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f5417a == 1 && this.f5424h.f5416l.size() > 0 && this.f5425i.f5416l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.f5424h.f5416l.get(0);
                    int i17 = (((DependencyNode) this.f5425i.f5416l.get(0)).f5411g + this.f5425i.f5410f) - (dependencyNode6.f5411g + this.f5424h.f5410f);
                    C1470f c1470f2 = this.f5421e;
                    int i18 = c1470f2.f5455m;
                    if (i17 < i18) {
                        c1470f2.mo6158d(i17);
                    } else {
                        c1470f2.mo6158d(i18);
                    }
                }
                if (this.f5421e.f5414j && this.f5424h.f5416l.size() > 0 && this.f5425i.f5416l.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.f5424h.f5416l.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.f5425i.f5416l.get(0);
                    int i19 = dependencyNode7.f5411g + this.f5424h.f5410f;
                    int i21 = dependencyNode8.f5411g + this.f5425i.f5410f;
                    float fM6071P = this.f5418b.m6071P();
                    if (dependencyNode7 == dependencyNode8) {
                        i19 = dependencyNode7.f5411g;
                        i21 = dependencyNode8.f5411g;
                        fM6071P = 0.5f;
                    }
                    this.f5424h.mo6158d((int) (i19 + 0.5f + (((i21 - i19) - this.f5421e.f5411g) * fM6071P)));
                    this.f5425i.mo6158d(this.f5424h.f5411g + this.f5421e.f5411g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: d */
    public void mo6161d() {
        ConstraintWidget constraintWidgetM6063L;
        ConstraintWidget constraintWidgetM6063L2;
        ConstraintWidget constraintWidget = this.f5418b;
        if (constraintWidget.f5347a) {
            this.f5421e.mo6158d(constraintWidget.m6142y());
        }
        if (!this.f5421e.f5414j) {
            this.f5420d = this.f5418b.m6075R();
            if (this.f5418b.m6087X()) {
                this.f5468l = new C1465a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f5420d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM6063L2 = this.f5418b.m6063L()) != null && constraintWidgetM6063L2.m6075R() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iM6142y = (constraintWidgetM6063L2.m6142y() - this.f5418b.f5329K.m6025f()) - this.f5418b.f5333M.m6025f();
                    m6159b(this.f5424h, constraintWidgetM6063L2.f5357f.f5424h, this.f5418b.f5329K.m6025f());
                    m6159b(this.f5425i, constraintWidgetM6063L2.f5357f.f5425i, -this.f5418b.f5333M.m6025f());
                    this.f5421e.mo6158d(iM6142y);
                    return;
                }
                if (this.f5420d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f5421e.mo6158d(this.f5418b.m6142y());
                }
            }
        } else if (this.f5420d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM6063L = this.f5418b.m6063L()) != null && constraintWidgetM6063L.m6075R() == ConstraintWidget.DimensionBehaviour.FIXED) {
            m6159b(this.f5424h, constraintWidgetM6063L.f5357f.f5424h, this.f5418b.f5329K.m6025f());
            m6159b(this.f5425i, constraintWidgetM6063L.f5357f.f5425i, -this.f5418b.f5333M.m6025f());
            return;
        }
        C1470f c1470f = this.f5421e;
        boolean z11 = c1470f.f5414j;
        if (z11) {
            ConstraintWidget constraintWidget2 = this.f5418b;
            if (constraintWidget2.f5347a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f5338R;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f5303f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f5303f != null) {
                    if (constraintWidget2.m6103e0()) {
                        this.f5424h.f5410f = this.f5418b.f5338R[2].m6025f();
                        this.f5425i.f5410f = -this.f5418b.f5338R[3].m6025f();
                    } else {
                        DependencyNode dependencyNodeM6165h = m6165h(this.f5418b.f5338R[2]);
                        if (dependencyNodeM6165h != null) {
                            m6159b(this.f5424h, dependencyNodeM6165h, this.f5418b.f5338R[2].m6025f());
                        }
                        DependencyNode dependencyNodeM6165h2 = m6165h(this.f5418b.f5338R[3]);
                        if (dependencyNodeM6165h2 != null) {
                            m6159b(this.f5425i, dependencyNodeM6165h2, -this.f5418b.f5338R[3].m6025f());
                        }
                        this.f5424h.f5406b = true;
                        this.f5425i.f5406b = true;
                    }
                    if (this.f5418b.m6087X()) {
                        m6159b(this.f5467k, this.f5424h, this.f5418b.m6126q());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeM6165h3 = m6165h(constraintAnchor);
                    if (dependencyNodeM6165h3 != null) {
                        m6159b(this.f5424h, dependencyNodeM6165h3, this.f5418b.f5338R[2].m6025f());
                        m6159b(this.f5425i, this.f5424h, this.f5421e.f5411g);
                        if (this.f5418b.m6087X()) {
                            m6159b(this.f5467k, this.f5424h, this.f5418b.m6126q());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f5303f != null) {
                    DependencyNode dependencyNodeM6165h4 = m6165h(constraintAnchor3);
                    if (dependencyNodeM6165h4 != null) {
                        m6159b(this.f5425i, dependencyNodeM6165h4, -this.f5418b.f5338R[3].m6025f());
                        m6159b(this.f5424h, this.f5425i, -this.f5421e.f5411g);
                    }
                    if (this.f5418b.m6087X()) {
                        m6159b(this.f5467k, this.f5424h, this.f5418b.m6126q());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f5303f != null) {
                    DependencyNode dependencyNodeM6165h5 = m6165h(constraintAnchor4);
                    if (dependencyNodeM6165h5 != null) {
                        m6159b(this.f5467k, dependencyNodeM6165h5, 0);
                        m6159b(this.f5424h, this.f5467k, -this.f5418b.m6126q());
                        m6159b(this.f5425i, this.f5424h, this.f5421e.f5411g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof InterfaceC17383a) || constraintWidget2.m6063L() == null || this.f5418b.mo6124p(ConstraintAnchor.Type.CENTER).f5303f != null) {
                    return;
                }
                m6159b(this.f5424h, this.f5418b.m6063L().f5357f.f5424h, this.f5418b.m6085W());
                m6159b(this.f5425i, this.f5424h, this.f5421e.f5411g);
                if (this.f5418b.m6087X()) {
                    m6159b(this.f5467k, this.f5424h, this.f5418b.m6126q());
                    return;
                }
                return;
            }
        }
        if (z11 || this.f5420d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            c1470f.m6156b(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f5418b;
            int i11 = constraintWidget3.f5379q;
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
            } else if (i11 == 3 && !constraintWidget3.m6103e0()) {
                ConstraintWidget constraintWidget4 = this.f5418b;
                if (constraintWidget4.f5377p != 3) {
                    C1470f c1470f4 = constraintWidget4.f5355e.f5421e;
                    this.f5421e.f5416l.add(c1470f4);
                    c1470f4.f5415k.add(this.f5421e);
                    C1470f c1470f5 = this.f5421e;
                    c1470f5.f5406b = true;
                    c1470f5.f5415k.add(this.f5424h);
                    this.f5421e.f5415k.add(this.f5425i);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f5418b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.f5338R;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f5303f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f5303f != null) {
            if (constraintWidget5.m6103e0()) {
                this.f5424h.f5410f = this.f5418b.f5338R[2].m6025f();
                this.f5425i.f5410f = -this.f5418b.f5338R[3].m6025f();
            } else {
                DependencyNode dependencyNodeM6165h6 = m6165h(this.f5418b.f5338R[2]);
                DependencyNode dependencyNodeM6165h7 = m6165h(this.f5418b.f5338R[3]);
                dependencyNodeM6165h6.m6156b(this);
                dependencyNodeM6165h7.m6156b(this);
                this.f5426j = WidgetRun.RunType.CENTER;
            }
            if (this.f5418b.m6087X()) {
                m6160c(this.f5467k, this.f5424h, 1, this.f5468l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeM6165h8 = m6165h(constraintAnchor5);
            if (dependencyNodeM6165h8 != null) {
                m6159b(this.f5424h, dependencyNodeM6165h8, this.f5418b.f5338R[2].m6025f());
                m6160c(this.f5425i, this.f5424h, 1, this.f5421e);
                if (this.f5418b.m6087X()) {
                    m6160c(this.f5467k, this.f5424h, 1, this.f5468l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f5420d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f5418b.m6138w() > 0.0f) {
                    C1475k c1475k = this.f5418b.f5355e;
                    if (c1475k.f5420d == dimensionBehaviour3) {
                        c1475k.f5421e.f5415k.add(this.f5421e);
                        this.f5421e.f5416l.add(this.f5418b.f5355e.f5421e);
                        this.f5421e.f5405a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f5303f != null) {
                DependencyNode dependencyNodeM6165h9 = m6165h(constraintAnchor7);
                if (dependencyNodeM6165h9 != null) {
                    m6159b(this.f5425i, dependencyNodeM6165h9, -this.f5418b.f5338R[3].m6025f());
                    m6160c(this.f5424h, this.f5425i, -1, this.f5421e);
                    if (this.f5418b.m6087X()) {
                        m6160c(this.f5467k, this.f5424h, 1, this.f5468l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f5303f != null) {
                    DependencyNode dependencyNodeM6165h10 = m6165h(constraintAnchor8);
                    if (dependencyNodeM6165h10 != null) {
                        m6159b(this.f5467k, dependencyNodeM6165h10, 0);
                        m6160c(this.f5424h, this.f5467k, -1, this.f5468l);
                        m6160c(this.f5425i, this.f5424h, 1, this.f5421e);
                    }
                } else if (!(constraintWidget5 instanceof InterfaceC17383a) && constraintWidget5.m6063L() != null) {
                    m6159b(this.f5424h, this.f5418b.m6063L().f5357f.f5424h, this.f5418b.m6085W());
                    m6160c(this.f5425i, this.f5424h, 1, this.f5421e);
                    if (this.f5418b.m6087X()) {
                        m6160c(this.f5467k, this.f5424h, 1, this.f5468l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f5420d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f5418b.m6138w() > 0.0f) {
                        C1475k c1475k2 = this.f5418b.f5355e;
                        if (c1475k2.f5420d == dimensionBehaviour5) {
                            c1475k2.f5421e.f5415k.add(this.f5421e);
                            this.f5421e.f5416l.add(this.f5418b.f5355e.f5421e);
                            this.f5421e.f5405a = this;
                        }
                    }
                }
            }
        }
        if (this.f5421e.f5416l.size() == 0) {
            this.f5421e.f5407c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo6162e() {
        DependencyNode dependencyNode = this.f5424h;
        if (dependencyNode.f5414j) {
            this.f5418b.m6094a1(dependencyNode.f5411g);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public void mo6163f() {
        this.f5419c = null;
        this.f5424h.m6157c();
        this.f5425i.m6157c();
        this.f5467k.m6157c();
        this.f5421e.m6157c();
        this.f5423g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: m */
    public boolean mo6170m() {
        return this.f5420d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f5418b.f5379q == 0;
    }

    /* renamed from: q */
    public void m6219q() {
        this.f5423g = false;
        this.f5424h.m6157c();
        this.f5424h.f5414j = false;
        this.f5425i.m6157c();
        this.f5425i.f5414j = false;
        this.f5467k.m6157c();
        this.f5467k.f5414j = false;
        this.f5421e.f5414j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f5418b.m6134u();
    }
}
