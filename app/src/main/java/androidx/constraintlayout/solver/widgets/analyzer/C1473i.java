package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.i */
/* loaded from: classes3.dex */
public class C1473i extends WidgetRun {
    public C1473i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f5355e.mo6163f();
        constraintWidget.f5357f.mo6163f();
        this.f5422f = ((C1483f) constraintWidget).m6324f1();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    public void mo6155a(InterfaceC1468d interfaceC1468d) {
        DependencyNode dependencyNode = this.f5424h;
        if (dependencyNode.f5407c && !dependencyNode.f5414j) {
            this.f5424h.mo6158d((int) ((((DependencyNode) dependencyNode.f5416l.get(0)).f5411g * ((C1483f) this.f5418b).m6327i1()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: d */
    public void mo6161d() {
        C1483f c1483f = (C1483f) this.f5418b;
        int iM6325g1 = c1483f.m6325g1();
        int iM6326h1 = c1483f.m6326h1();
        c1483f.m6327i1();
        if (c1483f.m6324f1() == 1) {
            if (iM6325g1 != -1) {
                this.f5424h.f5416l.add(this.f5418b.f5342V.f5355e.f5424h);
                this.f5418b.f5342V.f5355e.f5424h.f5415k.add(this.f5424h);
                this.f5424h.f5410f = iM6325g1;
            } else if (iM6326h1 != -1) {
                this.f5424h.f5416l.add(this.f5418b.f5342V.f5355e.f5425i);
                this.f5418b.f5342V.f5355e.f5425i.f5415k.add(this.f5424h);
                this.f5424h.f5410f = -iM6326h1;
            } else {
                DependencyNode dependencyNode = this.f5424h;
                dependencyNode.f5406b = true;
                dependencyNode.f5416l.add(this.f5418b.f5342V.f5355e.f5425i);
                this.f5418b.f5342V.f5355e.f5425i.f5415k.add(this.f5424h);
            }
            m6211q(this.f5418b.f5355e.f5424h);
            m6211q(this.f5418b.f5355e.f5425i);
            return;
        }
        if (iM6325g1 != -1) {
            this.f5424h.f5416l.add(this.f5418b.f5342V.f5357f.f5424h);
            this.f5418b.f5342V.f5357f.f5424h.f5415k.add(this.f5424h);
            this.f5424h.f5410f = iM6325g1;
        } else if (iM6326h1 != -1) {
            this.f5424h.f5416l.add(this.f5418b.f5342V.f5357f.f5425i);
            this.f5418b.f5342V.f5357f.f5425i.f5415k.add(this.f5424h);
            this.f5424h.f5410f = -iM6326h1;
        } else {
            DependencyNode dependencyNode2 = this.f5424h;
            dependencyNode2.f5406b = true;
            dependencyNode2.f5416l.add(this.f5418b.f5342V.f5357f.f5425i);
            this.f5418b.f5342V.f5357f.f5425i.f5415k.add(this.f5424h);
        }
        m6211q(this.f5418b.f5357f.f5424h);
        m6211q(this.f5418b.f5357f.f5425i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo6162e() {
        if (((C1483f) this.f5418b).m6324f1() == 1) {
            this.f5418b.m6092Z0(this.f5424h.f5411g);
        } else {
            this.f5418b.m6094a1(this.f5424h.f5411g);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public void mo6163f() {
        this.f5424h.m6157c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: m */
    public boolean mo6170m() {
        return false;
    }

    /* renamed from: q */
    public final void m6211q(DependencyNode dependencyNode) {
        this.f5424h.f5415k.add(dependencyNode);
        dependencyNode.f5416l.add(this.f5424h);
    }
}
