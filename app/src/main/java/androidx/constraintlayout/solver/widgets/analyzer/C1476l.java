package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1481d;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.l */
/* loaded from: classes3.dex */
public class C1476l {

    /* renamed from: h */
    public static int f5459h;

    /* renamed from: c */
    public WidgetRun f5462c;

    /* renamed from: d */
    public WidgetRun f5463d;

    /* renamed from: f */
    public int f5465f;

    /* renamed from: g */
    public int f5466g;

    /* renamed from: a */
    public int f5460a = 0;

    /* renamed from: b */
    public boolean f5461b = false;

    /* renamed from: e */
    public ArrayList f5464e = new ArrayList();

    public C1476l(WidgetRun widgetRun, int i11) {
        this.f5462c = null;
        this.f5463d = null;
        int i12 = f5459h;
        this.f5465f = i12;
        f5459h = i12 + 1;
        this.f5462c = widgetRun;
        this.f5463d = widgetRun;
        this.f5466g = i11;
    }

    /* renamed from: a */
    public void m6215a(WidgetRun widgetRun) {
        this.f5464e.add(widgetRun);
        this.f5463d = widgetRun;
    }

    /* renamed from: b */
    public long m6216b(C1481d c1481d, int i11) {
        long jMo6167j;
        int i12;
        WidgetRun widgetRun = this.f5462c;
        if (widgetRun instanceof C1467c) {
            if (((C1467c) widgetRun).f5422f != i11) {
                return 0L;
            }
        } else if (i11 == 0) {
            if (!(widgetRun instanceof C1475k)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof C1477m)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i11 == 0 ? c1481d.f5355e : c1481d.f5357f).f5424h;
        DependencyNode dependencyNode2 = (i11 == 0 ? c1481d.f5355e : c1481d.f5357f).f5425i;
        boolean zContains = widgetRun.f5424h.f5416l.contains(dependencyNode);
        boolean zContains2 = this.f5462c.f5425i.f5416l.contains(dependencyNode2);
        long jMo6167j2 = this.f5462c.mo6167j();
        if (zContains && zContains2) {
            long jM6218d = m6218d(this.f5462c.f5424h, 0L);
            long jM6217c = m6217c(this.f5462c.f5425i, 0L);
            long j11 = jM6218d - jMo6167j2;
            WidgetRun widgetRun2 = this.f5462c;
            int i13 = widgetRun2.f5425i.f5410f;
            if (j11 >= (-i13)) {
                j11 += i13;
            }
            int i14 = widgetRun2.f5424h.f5410f;
            long j12 = ((-jM6217c) - jMo6167j2) - i14;
            if (j12 >= i14) {
                j12 -= i14;
            }
            float fM6128r = widgetRun2.f5418b.m6128r(i11);
            float f11 = fM6128r > 0.0f ? (long) ((j12 / fM6128r) + (j11 / (1.0f - fM6128r))) : 0L;
            long j13 = ((long) ((f11 * fM6128r) + 0.5f)) + jMo6167j2 + ((long) ((f11 * (1.0f - fM6128r)) + 0.5f));
            jMo6167j = r13.f5424h.f5410f + j13;
            i12 = this.f5462c.f5425i.f5410f;
        } else {
            if (zContains) {
                return Math.max(m6218d(this.f5462c.f5424h, r13.f5410f), this.f5462c.f5424h.f5410f + jMo6167j2);
            }
            if (zContains2) {
                return Math.max(-m6217c(this.f5462c.f5425i, r13.f5410f), (-this.f5462c.f5425i.f5410f) + jMo6167j2);
            }
            jMo6167j = r13.f5424h.f5410f + this.f5462c.mo6167j();
            i12 = this.f5462c.f5425i.f5410f;
        }
        return jMo6167j - i12;
    }

    /* renamed from: c */
    public final long m6217c(DependencyNode dependencyNode, long j11) {
        WidgetRun widgetRun = dependencyNode.f5408d;
        if (widgetRun instanceof C1474j) {
            return j11;
        }
        int size = dependencyNode.f5415k.size();
        long jMin = j11;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC1468d interfaceC1468d = (InterfaceC1468d) dependencyNode.f5415k.get(i11);
            if (interfaceC1468d instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) interfaceC1468d;
                if (dependencyNode2.f5408d != widgetRun) {
                    jMin = Math.min(jMin, m6217c(dependencyNode2, dependencyNode2.f5410f + j11));
                }
            }
        }
        if (dependencyNode != widgetRun.f5425i) {
            return jMin;
        }
        long jMo6167j = j11 - widgetRun.mo6167j();
        return Math.min(Math.min(jMin, m6217c(widgetRun.f5424h, jMo6167j)), jMo6167j - widgetRun.f5424h.f5410f);
    }

    /* renamed from: d */
    public final long m6218d(DependencyNode dependencyNode, long j11) {
        WidgetRun widgetRun = dependencyNode.f5408d;
        if (widgetRun instanceof C1474j) {
            return j11;
        }
        int size = dependencyNode.f5415k.size();
        long jMax = j11;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC1468d interfaceC1468d = (InterfaceC1468d) dependencyNode.f5415k.get(i11);
            if (interfaceC1468d instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) interfaceC1468d;
                if (dependencyNode2.f5408d != widgetRun) {
                    jMax = Math.max(jMax, m6218d(dependencyNode2, dependencyNode2.f5410f + j11));
                }
            }
        }
        if (dependencyNode != widgetRun.f5424h) {
            return jMax;
        }
        long jMo6167j = j11 + widgetRun.mo6167j();
        return Math.max(Math.max(jMax, m6218d(widgetRun.f5425i, jMo6167j)), jMo6167j - widgetRun.f5425i.f5410f);
    }
}
