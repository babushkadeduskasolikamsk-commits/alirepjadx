package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1463a;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.j */
/* loaded from: classes3.dex */
public class C1474j extends WidgetRun {
    public C1474j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    /* renamed from: q */
    private void m6212q(DependencyNode dependencyNode) {
        this.f5424h.f5415k.add(dependencyNode);
        dependencyNode.f5416l.add(this.f5424h);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    public void mo6155a(InterfaceC1468d interfaceC1468d) {
        C1463a c1463a = (C1463a) this.f5418b;
        int iM6148i1 = c1463a.m6148i1();
        Iterator it = this.f5424h.f5416l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((DependencyNode) it.next()).f5411g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (iM6148i1 == 0 || iM6148i1 == 2) {
            this.f5424h.mo6158d(i12 + c1463a.m6149j1());
        } else {
            this.f5424h.mo6158d(i11 + c1463a.m6149j1());
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: d */
    public void mo6161d() {
        ConstraintWidget constraintWidget = this.f5418b;
        if (constraintWidget instanceof C1463a) {
            this.f5424h.f5406b = true;
            C1463a c1463a = (C1463a) constraintWidget;
            int iM6148i1 = c1463a.m6148i1();
            boolean zM6147h1 = c1463a.m6147h1();
            int i11 = 0;
            if (iM6148i1 == 0) {
                this.f5424h.f5409e = DependencyNode.Type.LEFT;
                while (i11 < c1463a.f50351O0) {
                    ConstraintWidget constraintWidget2 = c1463a.f50350N0[i11];
                    if (zM6147h1 || constraintWidget2.m6079T() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f5355e.f5424h;
                        dependencyNode.f5415k.add(this.f5424h);
                        this.f5424h.f5416l.add(dependencyNode);
                    }
                    i11++;
                }
                m6212q(this.f5418b.f5355e.f5424h);
                m6212q(this.f5418b.f5355e.f5425i);
                return;
            }
            if (iM6148i1 == 1) {
                this.f5424h.f5409e = DependencyNode.Type.RIGHT;
                while (i11 < c1463a.f50351O0) {
                    ConstraintWidget constraintWidget3 = c1463a.f50350N0[i11];
                    if (zM6147h1 || constraintWidget3.m6079T() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget3.f5355e.f5425i;
                        dependencyNode2.f5415k.add(this.f5424h);
                        this.f5424h.f5416l.add(dependencyNode2);
                    }
                    i11++;
                }
                m6212q(this.f5418b.f5355e.f5424h);
                m6212q(this.f5418b.f5355e.f5425i);
                return;
            }
            if (iM6148i1 == 2) {
                this.f5424h.f5409e = DependencyNode.Type.TOP;
                while (i11 < c1463a.f50351O0) {
                    ConstraintWidget constraintWidget4 = c1463a.f50350N0[i11];
                    if (zM6147h1 || constraintWidget4.m6079T() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f5357f.f5424h;
                        dependencyNode3.f5415k.add(this.f5424h);
                        this.f5424h.f5416l.add(dependencyNode3);
                    }
                    i11++;
                }
                m6212q(this.f5418b.f5357f.f5424h);
                m6212q(this.f5418b.f5357f.f5425i);
                return;
            }
            if (iM6148i1 != 3) {
                return;
            }
            this.f5424h.f5409e = DependencyNode.Type.BOTTOM;
            while (i11 < c1463a.f50351O0) {
                ConstraintWidget constraintWidget5 = c1463a.f50350N0[i11];
                if (zM6147h1 || constraintWidget5.m6079T() != 8) {
                    DependencyNode dependencyNode4 = constraintWidget5.f5357f.f5425i;
                    dependencyNode4.f5415k.add(this.f5424h);
                    this.f5424h.f5416l.add(dependencyNode4);
                }
                i11++;
            }
            m6212q(this.f5418b.f5357f.f5424h);
            m6212q(this.f5418b.f5357f.f5425i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo6162e() {
        ConstraintWidget constraintWidget = this.f5418b;
        if (constraintWidget instanceof C1463a) {
            int iM6148i1 = ((C1463a) constraintWidget).m6148i1();
            if (iM6148i1 == 0 || iM6148i1 == 1) {
                this.f5418b.m6092Z0(this.f5424h.f5411g);
            } else {
                this.f5418b.m6094a1(this.f5424h.f5411g);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public void mo6163f() {
        this.f5419c = null;
        this.f5424h.m6157c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: m */
    public boolean mo6170m() {
        return false;
    }
}
