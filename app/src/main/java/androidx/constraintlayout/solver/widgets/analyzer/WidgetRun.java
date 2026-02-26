package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public abstract class WidgetRun implements InterfaceC1468d {

    /* renamed from: a */
    public int f5417a;

    /* renamed from: b */
    public ConstraintWidget f5418b;

    /* renamed from: c */
    public C1476l f5419c;

    /* renamed from: d */
    public ConstraintWidget.DimensionBehaviour f5420d;

    /* renamed from: e */
    public C1470f f5421e = new C1470f(this);

    /* renamed from: f */
    public int f5422f = 0;

    /* renamed from: g */
    public boolean f5423g = false;

    /* renamed from: h */
    public DependencyNode f5424h = new DependencyNode(this);

    /* renamed from: i */
    public DependencyNode f5425i = new DependencyNode(this);

    /* renamed from: j */
    public RunType f5426j = RunType.NONE;

    /* loaded from: classes3.dex */
    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.WidgetRun$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C1464a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5427a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f5427a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5427a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5427a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5427a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5427a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f5418b = constraintWidget;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    public abstract void mo6155a(InterfaceC1468d interfaceC1468d);

    /* renamed from: b */
    public final void m6159b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i11) {
        dependencyNode.f5416l.add(dependencyNode2);
        dependencyNode.f5410f = i11;
        dependencyNode2.f5415k.add(dependencyNode);
    }

    /* renamed from: c */
    public final void m6160c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i11, C1470f c1470f) {
        dependencyNode.f5416l.add(dependencyNode2);
        dependencyNode.f5416l.add(this.f5421e);
        dependencyNode.f5412h = i11;
        dependencyNode.f5413i = c1470f;
        dependencyNode2.f5415k.add(dependencyNode);
        c1470f.f5415k.add(dependencyNode);
    }

    /* renamed from: d */
    public abstract void mo6161d();

    /* renamed from: e */
    public abstract void mo6162e();

    /* renamed from: f */
    public abstract void mo6163f();

    /* renamed from: g */
    public final int m6164g(int i11, int i12) {
        if (i12 == 0) {
            ConstraintWidget constraintWidget = this.f5418b;
            int i13 = constraintWidget.f5385t;
            int iMax = Math.max(constraintWidget.f5383s, i11);
            if (i13 > 0) {
                iMax = Math.min(i13, i11);
            }
            if (iMax != i11) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f5418b;
            int i14 = constraintWidget2.f5391w;
            int iMax2 = Math.max(constraintWidget2.f5389v, i11);
            if (i14 > 0) {
                iMax2 = Math.min(i14, i11);
            }
            if (iMax2 != i11) {
                return iMax2;
            }
        }
        return i11;
    }

    /* renamed from: h */
    public final DependencyNode m6165h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f5303f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f5301d;
        int i11 = C1464a.f5427a[constraintAnchor2.f5302e.ordinal()];
        if (i11 == 1) {
            return constraintWidget.f5355e.f5424h;
        }
        if (i11 == 2) {
            return constraintWidget.f5355e.f5425i;
        }
        if (i11 == 3) {
            return constraintWidget.f5357f.f5424h;
        }
        if (i11 == 4) {
            return constraintWidget.f5357f.f5467k;
        }
        if (i11 != 5) {
            return null;
        }
        return constraintWidget.f5357f.f5425i;
    }

    /* renamed from: i */
    public final DependencyNode m6166i(ConstraintAnchor constraintAnchor, int i11) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f5303f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f5301d;
        WidgetRun widgetRun = i11 == 0 ? constraintWidget.f5355e : constraintWidget.f5357f;
        int i12 = C1464a.f5427a[constraintAnchor2.f5302e.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f5425i;
        }
        return widgetRun.f5424h;
    }

    /* renamed from: j */
    public long mo6167j() {
        if (this.f5421e.f5414j) {
            return r0.f5411g;
        }
        return 0L;
    }

    /* renamed from: k */
    public boolean m6168k() {
        return this.f5423g;
    }

    /* renamed from: l */
    public final void m6169l(int i11, int i12) {
        int i13 = this.f5417a;
        if (i13 == 0) {
            this.f5421e.mo6158d(m6164g(i12, i11));
            return;
        }
        if (i13 == 1) {
            this.f5421e.mo6158d(Math.min(m6164g(this.f5421e.f5455m, i11), i12));
            return;
        }
        if (i13 == 2) {
            ConstraintWidget constraintWidgetM6063L = this.f5418b.m6063L();
            if (constraintWidgetM6063L != null) {
                if ((i11 == 0 ? constraintWidgetM6063L.f5355e : constraintWidgetM6063L.f5357f).f5421e.f5414j) {
                    ConstraintWidget constraintWidget = this.f5418b;
                    this.f5421e.mo6158d(m6164g((int) ((r9.f5411g * (i11 == 0 ? constraintWidget.f5387u : constraintWidget.f5393x)) + 0.5f), i11));
                    return;
                }
                return;
            }
            return;
        }
        if (i13 != 3) {
            return;
        }
        ConstraintWidget constraintWidget2 = this.f5418b;
        WidgetRun widgetRun = constraintWidget2.f5355e;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f5420d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f5417a == 3) {
            C1477m c1477m = constraintWidget2.f5357f;
            if (c1477m.f5420d == dimensionBehaviour2 && c1477m.f5417a == 3) {
                return;
            }
        }
        if (i11 == 0) {
            widgetRun = constraintWidget2.f5357f;
        }
        if (widgetRun.f5421e.f5414j) {
            float fM6138w = constraintWidget2.m6138w();
            this.f5421e.mo6158d(i11 == 1 ? (int) ((widgetRun.f5421e.f5411g / fM6138w) + 0.5f) : (int) ((fM6138w * widgetRun.f5421e.f5411g) + 0.5f));
        }
    }

    /* renamed from: m */
    public abstract boolean mo6170m();

    /* renamed from: n */
    public void m6171n(InterfaceC1468d interfaceC1468d, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i11) {
        DependencyNode dependencyNodeM6165h = m6165h(constraintAnchor);
        DependencyNode dependencyNodeM6165h2 = m6165h(constraintAnchor2);
        if (dependencyNodeM6165h.f5414j && dependencyNodeM6165h2.f5414j) {
            int iM6025f = dependencyNodeM6165h.f5411g + constraintAnchor.m6025f();
            int iM6025f2 = dependencyNodeM6165h2.f5411g - constraintAnchor2.m6025f();
            int i12 = iM6025f2 - iM6025f;
            if (!this.f5421e.f5414j && this.f5420d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m6169l(i11, i12);
            }
            C1470f c1470f = this.f5421e;
            if (c1470f.f5414j) {
                if (c1470f.f5411g == i12) {
                    this.f5424h.mo6158d(iM6025f);
                    this.f5425i.mo6158d(iM6025f2);
                    return;
                }
                ConstraintWidget constraintWidget = this.f5418b;
                float fM6144z = i11 == 0 ? constraintWidget.m6144z() : constraintWidget.m6071P();
                if (dependencyNodeM6165h == dependencyNodeM6165h2) {
                    iM6025f = dependencyNodeM6165h.f5411g;
                    iM6025f2 = dependencyNodeM6165h2.f5411g;
                    fM6144z = 0.5f;
                }
                this.f5424h.mo6158d((int) (iM6025f + 0.5f + (((iM6025f2 - iM6025f) - this.f5421e.f5411g) * fM6144z)));
                this.f5425i.mo6158d(this.f5424h.f5411g + this.f5421e.f5411g);
            }
        }
    }

    /* renamed from: o */
    public void m6172o(InterfaceC1468d interfaceC1468d) {
    }

    /* renamed from: p */
    public void m6173p(InterfaceC1468d interfaceC1468d) {
    }
}
