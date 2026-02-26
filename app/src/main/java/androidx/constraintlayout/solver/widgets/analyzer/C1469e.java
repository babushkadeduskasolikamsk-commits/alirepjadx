package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.C1466b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p319j2.C17384b;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.e */
/* loaded from: classes.dex */
public class C1469e {

    /* renamed from: a */
    public C1481d f5446a;

    /* renamed from: d */
    public C1481d f5449d;

    /* renamed from: b */
    public boolean f5447b = true;

    /* renamed from: c */
    public boolean f5448c = true;

    /* renamed from: e */
    public ArrayList f5450e = new ArrayList();

    /* renamed from: f */
    public ArrayList f5451f = new ArrayList();

    /* renamed from: g */
    public C1466b.b f5452g = null;

    /* renamed from: h */
    public C1466b.a f5453h = new C1466b.a();

    /* renamed from: i */
    public ArrayList f5454i = new ArrayList();

    public C1469e(C1481d c1481d) {
        this.f5446a = c1481d;
        this.f5449d = c1481d;
    }

    /* renamed from: a */
    public final void m6184a(DependencyNode dependencyNode, int i11, int i12, DependencyNode dependencyNode2, ArrayList arrayList, C1476l c1476l) {
        int i13;
        DependencyNode dependencyNode3;
        ArrayList arrayList2;
        WidgetRun widgetRun = dependencyNode.f5408d;
        if (widgetRun.f5419c == null) {
            C1481d c1481d = this.f5446a;
            if (widgetRun == c1481d.f5355e || widgetRun == c1481d.f5357f) {
                return;
            }
            if (c1476l == null) {
                c1476l = new C1476l(widgetRun, i12);
                arrayList.add(c1476l);
            }
            C1476l c1476l2 = c1476l;
            widgetRun.f5419c = c1476l2;
            c1476l2.m6215a(widgetRun);
            for (InterfaceC1468d interfaceC1468d : widgetRun.f5424h.f5415k) {
                if (interfaceC1468d instanceof DependencyNode) {
                    i13 = i11;
                    dependencyNode3 = dependencyNode2;
                    arrayList2 = arrayList;
                    m6184a((DependencyNode) interfaceC1468d, i13, 0, dependencyNode3, arrayList2, c1476l2);
                } else {
                    i13 = i11;
                    dependencyNode3 = dependencyNode2;
                    arrayList2 = arrayList;
                }
                i11 = i13;
                dependencyNode2 = dependencyNode3;
                arrayList = arrayList2;
            }
            int i14 = i11;
            DependencyNode dependencyNode4 = dependencyNode2;
            ArrayList arrayList3 = arrayList;
            for (InterfaceC1468d interfaceC1468d2 : widgetRun.f5425i.f5415k) {
                if (interfaceC1468d2 instanceof DependencyNode) {
                    m6184a((DependencyNode) interfaceC1468d2, i14, 1, dependencyNode4, arrayList3, c1476l2);
                }
            }
            if (i14 == 1 && (widgetRun instanceof C1477m)) {
                for (InterfaceC1468d interfaceC1468d3 : ((C1477m) widgetRun).f5467k.f5415k) {
                    if (interfaceC1468d3 instanceof DependencyNode) {
                        m6184a((DependencyNode) interfaceC1468d3, i14, 2, dependencyNode4, arrayList3, c1476l2);
                    }
                }
            }
            for (DependencyNode dependencyNode5 : widgetRun.f5424h.f5416l) {
                if (dependencyNode5 == dependencyNode4) {
                    c1476l2.f5461b = true;
                }
                m6184a(dependencyNode5, i14, 0, dependencyNode4, arrayList3, c1476l2);
            }
            for (DependencyNode dependencyNode6 : widgetRun.f5425i.f5416l) {
                if (dependencyNode6 == dependencyNode4) {
                    c1476l2.f5461b = true;
                }
                m6184a(dependencyNode6, i14, 1, dependencyNode4, arrayList3, c1476l2);
            }
            if (i14 == 1 && (widgetRun instanceof C1477m)) {
                Iterator it = ((C1477m) widgetRun).f5467k.f5416l.iterator();
                while (it.hasNext()) {
                    m6184a((DependencyNode) it.next(), i14, 2, dependencyNode4, arrayList3, c1476l2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m6185b(androidx.constraintlayout.solver.widgets.C1481d r19) {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.C1469e.m6185b(androidx.constraintlayout.solver.widgets.d):boolean");
    }

    /* renamed from: c */
    public void m6186c() {
        m6187d(this.f5450e);
        this.f5454i.clear();
        C1476l.f5459h = 0;
        m6192i(this.f5446a.f5355e, 0, this.f5454i);
        m6192i(this.f5446a.f5357f, 1, this.f5454i);
        this.f5447b = false;
    }

    /* renamed from: d */
    public void m6187d(ArrayList arrayList) {
        arrayList.clear();
        this.f5449d.f5355e.mo6163f();
        this.f5449d.f5357f.mo6163f();
        arrayList.add(this.f5449d.f5355e);
        arrayList.add(this.f5449d.f5357f);
        Iterator it = this.f5449d.f50352N0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (constraintWidget instanceof C1483f) {
                arrayList.add(new C1473i(constraintWidget));
            } else {
                if (constraintWidget.m6097c0()) {
                    if (constraintWidget.f5351c == null) {
                        constraintWidget.f5351c = new C1467c(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f5351c);
                } else {
                    arrayList.add(constraintWidget.f5355e);
                }
                if (constraintWidget.m6103e0()) {
                    if (constraintWidget.f5353d == null) {
                        constraintWidget.f5353d = new C1467c(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f5353d);
                } else {
                    arrayList.add(constraintWidget.f5357f);
                }
                if (constraintWidget instanceof C17384b) {
                    arrayList.add(new C1474j(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((WidgetRun) it2.next()).mo6163f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it3.next();
            if (widgetRun.f5418b != this.f5449d) {
                widgetRun.mo6161d();
            }
        }
    }

    /* renamed from: e */
    public final int m6188e(C1481d c1481d, int i11) {
        int size = this.f5454i.size();
        long jMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            jMax = Math.max(jMax, ((C1476l) this.f5454i.get(i12)).m6216b(c1481d, i11));
        }
        return (int) jMax;
    }

    /* renamed from: f */
    public boolean m6189f(boolean z11) {
        boolean z12;
        boolean z13 = false;
        if (this.f5447b || this.f5448c) {
            Iterator it = this.f5446a.f50352N0.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                constraintWidget.m6122o();
                constraintWidget.f5347a = false;
                constraintWidget.f5355e.m6214r();
                constraintWidget.f5357f.m6219q();
            }
            this.f5446a.m6122o();
            C1481d c1481d = this.f5446a;
            c1481d.f5347a = false;
            c1481d.f5355e.m6214r();
            this.f5446a.f5357f.m6219q();
            this.f5448c = false;
        }
        if (m6185b(this.f5449d)) {
            return false;
        }
        this.f5446a.m6092Z0(0);
        this.f5446a.m6094a1(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v = this.f5446a.m6136v(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v2 = this.f5446a.m6136v(1);
        if (this.f5447b) {
            m6186c();
        }
        int iM6083V = this.f5446a.m6083V();
        int iM6085W = this.f5446a.m6085W();
        this.f5446a.f5355e.f5424h.mo6158d(iM6083V);
        this.f5446a.f5357f.f5424h.mo6158d(iM6085W);
        m6196m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviourM6136v == dimensionBehaviour || dimensionBehaviourM6136v2 == dimensionBehaviour) {
            if (z11) {
                Iterator it2 = this.f5450e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!((WidgetRun) it2.next()).mo6170m()) {
                        z11 = false;
                        break;
                    }
                }
            }
            if (z11 && dimensionBehaviourM6136v == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f5446a.m6048D0(ConstraintWidget.DimensionBehaviour.FIXED);
                C1481d c1481d2 = this.f5446a;
                c1481d2.m6090Y0(m6188e(c1481d2, 0));
                C1481d c1481d3 = this.f5446a;
                c1481d3.f5355e.f5421e.mo6158d(c1481d3.m6081U());
            }
            if (z11 && dimensionBehaviourM6136v2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f5446a.m6082U0(ConstraintWidget.DimensionBehaviour.FIXED);
                C1481d c1481d4 = this.f5446a;
                c1481d4.m6145z0(m6188e(c1481d4, 1));
                C1481d c1481d5 = this.f5446a;
                c1481d5.f5357f.f5421e.mo6158d(c1481d5.m6142y());
            }
        }
        C1481d c1481d6 = this.f5446a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = c1481d6.f5341U[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int iM6081U = c1481d6.m6081U() + iM6083V;
            this.f5446a.f5355e.f5425i.mo6158d(iM6081U);
            this.f5446a.f5355e.f5421e.mo6158d(iM6081U - iM6083V);
            m6196m();
            C1481d c1481d7 = this.f5446a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = c1481d7.f5341U[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM6142y = c1481d7.m6142y() + iM6085W;
                this.f5446a.f5357f.f5425i.mo6158d(iM6142y);
                this.f5446a.f5357f.f5421e.mo6158d(iM6142y - iM6085W);
            }
            m6196m();
            z12 = true;
        } else {
            z12 = false;
        }
        Iterator it3 = this.f5450e.iterator();
        while (it3.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it3.next();
            if (widgetRun.f5418b != this.f5446a || widgetRun.f5423g) {
                widgetRun.mo6162e();
            }
        }
        Iterator it4 = this.f5450e.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z13 = true;
                break;
            }
            WidgetRun widgetRun2 = (WidgetRun) it4.next();
            if (z12 || widgetRun2.f5418b != this.f5446a) {
                if (!widgetRun2.f5424h.f5414j || ((!widgetRun2.f5425i.f5414j && !(widgetRun2 instanceof C1473i)) || (!widgetRun2.f5421e.f5414j && !(widgetRun2 instanceof C1467c) && !(widgetRun2 instanceof C1473i)))) {
                    break;
                }
            }
        }
        this.f5446a.m6048D0(dimensionBehaviourM6136v);
        this.f5446a.m6082U0(dimensionBehaviourM6136v2);
        return z13;
    }

    /* renamed from: g */
    public boolean m6190g(boolean z11) {
        if (this.f5447b) {
            Iterator it = this.f5446a.f50352N0.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                constraintWidget.m6122o();
                constraintWidget.f5347a = false;
                C1475k c1475k = constraintWidget.f5355e;
                c1475k.f5421e.f5414j = false;
                c1475k.f5423g = false;
                c1475k.m6214r();
                C1477m c1477m = constraintWidget.f5357f;
                c1477m.f5421e.f5414j = false;
                c1477m.f5423g = false;
                c1477m.m6219q();
            }
            this.f5446a.m6122o();
            C1481d c1481d = this.f5446a;
            c1481d.f5347a = false;
            C1475k c1475k2 = c1481d.f5355e;
            c1475k2.f5421e.f5414j = false;
            c1475k2.f5423g = false;
            c1475k2.m6214r();
            C1477m c1477m2 = this.f5446a.f5357f;
            c1477m2.f5421e.f5414j = false;
            c1477m2.f5423g = false;
            c1477m2.m6219q();
            m6186c();
        }
        if (m6185b(this.f5449d)) {
            return false;
        }
        this.f5446a.m6092Z0(0);
        this.f5446a.m6094a1(0);
        this.f5446a.f5355e.f5424h.mo6158d(0);
        this.f5446a.f5357f.f5424h.mo6158d(0);
        return true;
    }

    /* renamed from: h */
    public boolean m6191h(boolean z11, int i11) {
        boolean z12;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z13 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v = this.f5446a.m6136v(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM6136v2 = this.f5446a.m6136v(1);
        int iM6083V = this.f5446a.m6083V();
        int iM6085W = this.f5446a.m6085W();
        if (z11 && (dimensionBehaviourM6136v == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourM6136v2 == dimensionBehaviour)) {
            Iterator it = this.f5450e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WidgetRun widgetRun = (WidgetRun) it.next();
                if (widgetRun.f5422f == i11 && !widgetRun.mo6170m()) {
                    z11 = false;
                    break;
                }
            }
            if (i11 == 0) {
                if (z11 && dimensionBehaviourM6136v == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f5446a.m6048D0(ConstraintWidget.DimensionBehaviour.FIXED);
                    C1481d c1481d = this.f5446a;
                    c1481d.m6090Y0(m6188e(c1481d, 0));
                    C1481d c1481d2 = this.f5446a;
                    c1481d2.f5355e.f5421e.mo6158d(c1481d2.m6081U());
                }
            } else if (z11 && dimensionBehaviourM6136v2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f5446a.m6082U0(ConstraintWidget.DimensionBehaviour.FIXED);
                C1481d c1481d3 = this.f5446a;
                c1481d3.m6145z0(m6188e(c1481d3, 1));
                C1481d c1481d4 = this.f5446a;
                c1481d4.f5357f.f5421e.mo6158d(c1481d4.m6142y());
            }
        }
        if (i11 == 0) {
            C1481d c1481d5 = this.f5446a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = c1481d5.f5341U[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM6081U = c1481d5.m6081U() + iM6083V;
                this.f5446a.f5355e.f5425i.mo6158d(iM6081U);
                this.f5446a.f5355e.f5421e.mo6158d(iM6081U - iM6083V);
                z12 = true;
            }
            z12 = false;
        } else {
            C1481d c1481d6 = this.f5446a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = c1481d6.f5341U[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM6142y = c1481d6.m6142y() + iM6085W;
                this.f5446a.f5357f.f5425i.mo6158d(iM6142y);
                this.f5446a.f5357f.f5421e.mo6158d(iM6142y - iM6085W);
                z12 = true;
            }
            z12 = false;
        }
        m6196m();
        Iterator it2 = this.f5450e.iterator();
        while (it2.hasNext()) {
            WidgetRun widgetRun2 = (WidgetRun) it2.next();
            if (widgetRun2.f5422f == i11 && (widgetRun2.f5418b != this.f5446a || widgetRun2.f5423g)) {
                widgetRun2.mo6162e();
            }
        }
        Iterator it3 = this.f5450e.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z13 = true;
                break;
            }
            WidgetRun widgetRun3 = (WidgetRun) it3.next();
            if (widgetRun3.f5422f == i11 && (z12 || widgetRun3.f5418b != this.f5446a)) {
                if (!widgetRun3.f5424h.f5414j || !widgetRun3.f5425i.f5414j || (!(widgetRun3 instanceof C1467c) && !widgetRun3.f5421e.f5414j)) {
                    break;
                }
            }
        }
        this.f5446a.m6048D0(dimensionBehaviourM6136v);
        this.f5446a.m6082U0(dimensionBehaviourM6136v2);
        return z13;
    }

    /* renamed from: i */
    public final void m6192i(WidgetRun widgetRun, int i11, ArrayList arrayList) {
        for (InterfaceC1468d interfaceC1468d : widgetRun.f5424h.f5415k) {
            if (interfaceC1468d instanceof DependencyNode) {
                m6184a((DependencyNode) interfaceC1468d, i11, 0, widgetRun.f5425i, arrayList, null);
            } else if (interfaceC1468d instanceof WidgetRun) {
                m6184a(((WidgetRun) interfaceC1468d).f5424h, i11, 0, widgetRun.f5425i, arrayList, null);
            }
        }
        for (InterfaceC1468d interfaceC1468d2 : widgetRun.f5425i.f5415k) {
            if (interfaceC1468d2 instanceof DependencyNode) {
                m6184a((DependencyNode) interfaceC1468d2, i11, 1, widgetRun.f5424h, arrayList, null);
            } else if (interfaceC1468d2 instanceof WidgetRun) {
                m6184a(((WidgetRun) interfaceC1468d2).f5425i, i11, 1, widgetRun.f5424h, arrayList, null);
            }
        }
        int i12 = i11;
        if (i12 == 1) {
            for (InterfaceC1468d interfaceC1468d3 : ((C1477m) widgetRun).f5467k.f5415k) {
                if (interfaceC1468d3 instanceof DependencyNode) {
                    m6184a((DependencyNode) interfaceC1468d3, i12, 2, null, arrayList, null);
                }
                i12 = i11;
            }
        }
    }

    /* renamed from: j */
    public void m6193j() {
        this.f5447b = true;
    }

    /* renamed from: k */
    public void m6194k() {
        this.f5448c = true;
    }

    /* renamed from: l */
    public final void m6195l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i11, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i12) {
        C1466b.a aVar = this.f5453h;
        aVar.f5434a = dimensionBehaviour;
        aVar.f5435b = dimensionBehaviour2;
        aVar.f5436c = i11;
        aVar.f5437d = i12;
        this.f5452g.mo6180b(constraintWidget, aVar);
        constraintWidget.m6090Y0(this.f5453h.f5438e);
        constraintWidget.m6145z0(this.f5453h.f5439f);
        constraintWidget.m6143y0(this.f5453h.f5441h);
        constraintWidget.m6123o0(this.f5453h.f5440g);
    }

    /* renamed from: m */
    public void m6196m() {
        C1470f c1470f;
        Iterator it = this.f5446a.f50352N0.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            if (!constraintWidget.f5347a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f5341U;
                boolean z11 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i11 = constraintWidget.f5377p;
                int i12 = constraintWidget.f5379q;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z12 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i12 == 1)) {
                    z11 = true;
                }
                C1470f c1470f2 = constraintWidget.f5355e.f5421e;
                boolean z13 = c1470f2.f5414j;
                C1470f c1470f3 = constraintWidget.f5357f.f5421e;
                boolean z14 = c1470f3.f5414j;
                if (z13 && z14) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    m6195l(constraintWidget, dimensionBehaviour4, c1470f2.f5411g, dimensionBehaviour4, c1470f3.f5411g);
                    constraintWidget.f5347a = true;
                } else if (z13 && z11) {
                    m6195l(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, c1470f2.f5411g, dimensionBehaviour3, c1470f3.f5411g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f5357f.f5421e.f5455m = constraintWidget.m6142y();
                    } else {
                        constraintWidget.f5357f.f5421e.mo6158d(constraintWidget.m6142y());
                        constraintWidget.f5347a = true;
                    }
                } else if (z14 && z12) {
                    m6195l(constraintWidget, dimensionBehaviour3, c1470f2.f5411g, ConstraintWidget.DimensionBehaviour.FIXED, c1470f3.f5411g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f5355e.f5421e.f5455m = constraintWidget.m6081U();
                    } else {
                        constraintWidget.f5355e.f5421e.mo6158d(constraintWidget.m6081U());
                        constraintWidget.f5347a = true;
                    }
                }
                if (constraintWidget.f5347a && (c1470f = constraintWidget.f5357f.f5468l) != null) {
                    c1470f.mo6158d(constraintWidget.m6126q());
                }
            }
        }
    }

    /* renamed from: n */
    public void m6197n(C1466b.b bVar) {
        this.f5452g = bVar;
    }
}
