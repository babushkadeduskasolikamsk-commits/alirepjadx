package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.c */
/* loaded from: classes3.dex */
public class C1467c extends WidgetRun {

    /* renamed from: k */
    public ArrayList f5444k;

    /* renamed from: l */
    public int f5445l;

    public C1467c(ConstraintWidget constraintWidget, int i11) {
        super(constraintWidget);
        this.f5444k = new ArrayList();
        this.f5422f = i11;
        m6181q();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01e1 A[PHI: r2 r23 r24 r25
  0x01e1: PHI (r2v29 int) = (r2v25 int), (r2v34 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]
  0x01e1: PHI (r23v1 int) = (r23v0 int), (r23v4 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]
  0x01e1: PHI (r24v1 int) = (r24v0 int), (r24v4 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]
  0x01e1: PHI (r25v2 int) = (r25v1 int), (r25v4 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e5 A[PHI: r23 r24 r25
  0x01e5: PHI (r23v3 int) = (r23v0 int), (r23v4 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r24v3 int) = (r24v0 int), (r24v4 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]
  0x01e5: PHI (r25v3 int) = (r25v1 int), (r25v4 int) binds: [B:120:0x01df, B:111:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0162  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6155a(androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d r27) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.C1467c.mo6155a(androidx.constraintlayout.solver.widgets.analyzer.d):void");
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: d */
    public void mo6161d() {
        Iterator it = this.f5444k.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).mo6161d();
        }
        int size = this.f5444k.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.f5444k.get(0)).f5418b;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.f5444k.get(size - 1)).f5418b;
        if (this.f5422f == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.f5327J;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.f5331L;
            DependencyNode dependencyNodeM6166i = m6166i(constraintAnchor, 0);
            int iM6025f = constraintAnchor.m6025f();
            ConstraintWidget constraintWidgetM6182r = m6182r();
            if (constraintWidgetM6182r != null) {
                iM6025f = constraintWidgetM6182r.f5327J.m6025f();
            }
            if (dependencyNodeM6166i != null) {
                m6159b(this.f5424h, dependencyNodeM6166i, iM6025f);
            }
            DependencyNode dependencyNodeM6166i2 = m6166i(constraintAnchor2, 0);
            int iM6025f2 = constraintAnchor2.m6025f();
            ConstraintWidget constraintWidgetM6183s = m6183s();
            if (constraintWidgetM6183s != null) {
                iM6025f2 = constraintWidgetM6183s.f5331L.m6025f();
            }
            if (dependencyNodeM6166i2 != null) {
                m6159b(this.f5425i, dependencyNodeM6166i2, -iM6025f2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.f5329K;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.f5333M;
            DependencyNode dependencyNodeM6166i3 = m6166i(constraintAnchor3, 1);
            int iM6025f3 = constraintAnchor3.m6025f();
            ConstraintWidget constraintWidgetM6182r2 = m6182r();
            if (constraintWidgetM6182r2 != null) {
                iM6025f3 = constraintWidgetM6182r2.f5329K.m6025f();
            }
            if (dependencyNodeM6166i3 != null) {
                m6159b(this.f5424h, dependencyNodeM6166i3, iM6025f3);
            }
            DependencyNode dependencyNodeM6166i4 = m6166i(constraintAnchor4, 1);
            int iM6025f4 = constraintAnchor4.m6025f();
            ConstraintWidget constraintWidgetM6183s2 = m6183s();
            if (constraintWidgetM6183s2 != null) {
                iM6025f4 = constraintWidgetM6183s2.f5333M.m6025f();
            }
            if (dependencyNodeM6166i4 != null) {
                m6159b(this.f5425i, dependencyNodeM6166i4, -iM6025f4);
            }
        }
        this.f5424h.f5405a = this;
        this.f5425i.f5405a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: e */
    public void mo6162e() {
        for (int i11 = 0; i11 < this.f5444k.size(); i11++) {
            ((WidgetRun) this.f5444k.get(i11)).mo6162e();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: f */
    public void mo6163f() {
        this.f5419c = null;
        Iterator it = this.f5444k.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).mo6163f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: j */
    public long mo6167j() {
        int size = this.f5444k.size();
        long jMo6167j = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMo6167j = jMo6167j + r4.f5424h.f5410f + ((WidgetRun) this.f5444k.get(i11)).mo6167j() + r4.f5425i.f5410f;
        }
        return jMo6167j;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    /* renamed from: m */
    public boolean mo6170m() {
        int size = this.f5444k.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!((WidgetRun) this.f5444k.get(i11)).mo6170m()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public final void m6181q() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f5418b;
        ConstraintWidget constraintWidgetM6065M = constraintWidget2.m6065M(this.f5422f);
        while (true) {
            ConstraintWidget constraintWidget3 = constraintWidgetM6065M;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                constraintWidgetM6065M = constraintWidget2.m6065M(this.f5422f);
            }
        }
        this.f5418b = constraintWidget;
        this.f5444k.add(constraintWidget.m6069O(this.f5422f));
        ConstraintWidget constraintWidgetM6061K = constraintWidget.m6061K(this.f5422f);
        while (constraintWidgetM6061K != null) {
            this.f5444k.add(constraintWidgetM6061K.m6069O(this.f5422f));
            constraintWidgetM6061K = constraintWidgetM6061K.m6061K(this.f5422f);
        }
        Iterator it = this.f5444k.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            int i11 = this.f5422f;
            if (i11 == 0) {
                widgetRun.f5418b.f5351c = this;
            } else if (i11 == 1) {
                widgetRun.f5418b.f5353d = this;
            }
        }
        if (this.f5422f == 0 && ((C1481d) this.f5418b.m6063L()).m6238C1() && this.f5444k.size() > 1) {
            ArrayList arrayList = this.f5444k;
            this.f5418b = ((WidgetRun) arrayList.get(arrayList.size() - 1)).f5418b;
        }
        this.f5445l = this.f5422f == 0 ? this.f5418b.m6041A() : this.f5418b.m6073Q();
    }

    /* renamed from: r */
    public final ConstraintWidget m6182r() {
        for (int i11 = 0; i11 < this.f5444k.size(); i11++) {
            WidgetRun widgetRun = (WidgetRun) this.f5444k.get(i11);
            if (widgetRun.f5418b.m6079T() != 8) {
                return widgetRun.f5418b;
            }
        }
        return null;
    }

    /* renamed from: s */
    public final ConstraintWidget m6183s() {
        for (int size = this.f5444k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.f5444k.get(size);
            if (widgetRun.f5418b.m6079T() != 8) {
                return widgetRun.f5418b;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ChainRun ");
        sb2.append(this.f5422f == 0 ? "horizontal : " : "vertical : ");
        String string = sb2.toString();
        Iterator it = this.f5444k.iterator();
        while (it.hasNext()) {
            String str = string + "<";
            string = (str + ((WidgetRun) it.next())) + "> ";
        }
        return string;
    }
}
