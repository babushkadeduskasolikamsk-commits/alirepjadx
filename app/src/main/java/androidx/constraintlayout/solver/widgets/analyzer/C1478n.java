package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.widgets.AbstractC1479b;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.n */
/* loaded from: classes3.dex */
public class C1478n {

    /* renamed from: g */
    public static int f5470g;

    /* renamed from: b */
    public int f5472b;

    /* renamed from: d */
    public int f5474d;

    /* renamed from: a */
    public ArrayList f5471a = new ArrayList();

    /* renamed from: c */
    public boolean f5473c = false;

    /* renamed from: e */
    public ArrayList f5475e = null;

    /* renamed from: f */
    public int f5476f = -1;

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.n$a */
    public class a {

        /* renamed from: a */
        public WeakReference f5477a;

        /* renamed from: b */
        public int f5478b;

        /* renamed from: c */
        public int f5479c;

        /* renamed from: d */
        public int f5480d;

        /* renamed from: e */
        public int f5481e;

        /* renamed from: f */
        public int f5482f;

        /* renamed from: g */
        public int f5483g;

        public a(ConstraintWidget constraintWidget, C1458c c1458c, int i11) {
            this.f5477a = new WeakReference(constraintWidget);
            this.f5478b = c1458c.m6001x(constraintWidget.f5327J);
            this.f5479c = c1458c.m6001x(constraintWidget.f5329K);
            this.f5480d = c1458c.m6001x(constraintWidget.f5331L);
            this.f5481e = c1458c.m6001x(constraintWidget.f5333M);
            this.f5482f = c1458c.m6001x(constraintWidget.f5334N);
            this.f5483g = i11;
        }
    }

    public C1478n(int i11) {
        int i12 = f5470g;
        f5470g = i12 + 1;
        this.f5472b = i12;
        this.f5474d = i11;
    }

    /* renamed from: a */
    public boolean m6220a(ConstraintWidget constraintWidget) {
        if (this.f5471a.contains(constraintWidget)) {
            return false;
        }
        this.f5471a.add(constraintWidget);
        return true;
    }

    /* renamed from: b */
    public void m6221b(ArrayList arrayList) {
        int size = this.f5471a.size();
        if (this.f5476f != -1 && size > 0) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                C1478n c1478n = (C1478n) arrayList.get(i11);
                if (this.f5476f == c1478n.f5472b) {
                    m6226g(this.f5474d, c1478n);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* renamed from: c */
    public int m6222c() {
        return this.f5472b;
    }

    /* renamed from: d */
    public int m6223d() {
        return this.f5474d;
    }

    /* renamed from: e */
    public final String m6224e() {
        int i11 = this.f5474d;
        return i11 == 0 ? "Horizontal" : i11 == 1 ? "Vertical" : i11 == 2 ? "Both" : "Unknown";
    }

    /* renamed from: f */
    public int m6225f(C1458c c1458c, int i11) {
        if (this.f5471a.size() == 0) {
            return 0;
        }
        return m6229j(c1458c, this.f5471a, i11);
    }

    /* renamed from: g */
    public void m6226g(int i11, C1478n c1478n) {
        Iterator it = this.f5471a.iterator();
        while (it.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
            c1478n.m6220a(constraintWidget);
            if (i11 == 0) {
                constraintWidget.f5330K0 = c1478n.m6222c();
            } else {
                constraintWidget.f5332L0 = c1478n.m6222c();
            }
        }
        this.f5476f = c1478n.f5472b;
    }

    /* renamed from: h */
    public void m6227h(boolean z11) {
        this.f5473c = z11;
    }

    /* renamed from: i */
    public void m6228i(int i11) {
        this.f5474d = i11;
    }

    /* renamed from: j */
    public final int m6229j(C1458c c1458c, ArrayList arrayList, int i11) {
        int iM6001x;
        int iM6001x2;
        C1481d c1481d = (C1481d) ((ConstraintWidget) arrayList.get(0)).m6063L();
        c1458c.m5979D();
        c1481d.mo6106g(c1458c, false);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ((ConstraintWidget) arrayList.get(i12)).mo6106g(c1458c, false);
        }
        if (i11 == 0 && c1481d.f5516X0 > 0) {
            AbstractC1479b.m6231b(c1481d, c1458c, arrayList, 0);
        }
        if (i11 == 1 && c1481d.f5517Y0 > 0) {
            AbstractC1479b.m6231b(c1481d, c1458c, arrayList, 1);
        }
        try {
            c1458c.m6003z();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f5475e = new ArrayList();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            this.f5475e.add(new a((ConstraintWidget) arrayList.get(i13), c1458c, i11));
        }
        if (i11 == 0) {
            iM6001x = c1458c.m6001x(c1481d.f5327J);
            iM6001x2 = c1458c.m6001x(c1481d.f5331L);
            c1458c.m5979D();
        } else {
            iM6001x = c1458c.m6001x(c1481d.f5329K);
            iM6001x2 = c1458c.m6001x(c1481d.f5333M);
            c1458c.m5979D();
        }
        return iM6001x2 - iM6001x;
    }

    public String toString() {
        String str = m6224e() + " [" + this.f5472b + "] <";
        Iterator it = this.f5471a.iterator();
        while (it.hasNext()) {
            str = str + " " + ((ConstraintWidget) it.next()).m6134u();
        }
        return str + " >";
    }
}
