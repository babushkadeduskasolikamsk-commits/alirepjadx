package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.f */
/* loaded from: classes3.dex */
public class C1470f extends DependencyNode {

    /* renamed from: m */
    public int f5455m;

    public C1470f(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof C1475k) {
            this.f5409e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f5409e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    /* renamed from: d */
    public void mo6158d(int i11) {
        if (this.f5414j) {
            return;
        }
        this.f5414j = true;
        this.f5411g = i11;
        for (InterfaceC1468d interfaceC1468d : this.f5415k) {
            interfaceC1468d.mo6155a(interfaceC1468d);
        }
    }
}
