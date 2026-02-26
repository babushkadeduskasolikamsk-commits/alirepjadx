package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import p319j2.C17384b;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.h */
/* loaded from: classes3.dex */
public abstract class AbstractC1472h {
    /* renamed from: a */
    public static C1478n m6207a(ConstraintWidget constraintWidget, int i11, ArrayList arrayList, C1478n c1478n) {
        int iM56582f1;
        int i12 = i11 == 0 ? constraintWidget.f5330K0 : constraintWidget.f5332L0;
        if (i12 != -1 && (c1478n == null || i12 != c1478n.f5472b)) {
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    break;
                }
                C1478n c1478n2 = (C1478n) arrayList.get(i13);
                if (c1478n2.m6222c() == i12) {
                    if (c1478n != null) {
                        c1478n.m6226g(i11, c1478n2);
                        arrayList.remove(c1478n);
                    }
                    c1478n = c1478n2;
                } else {
                    i13++;
                }
            }
        } else if (i12 != -1) {
            return c1478n;
        }
        if (c1478n == null) {
            if ((constraintWidget instanceof C17384b) && (iM56582f1 = ((C17384b) constraintWidget).m56582f1(i11)) != -1) {
                int i14 = 0;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        break;
                    }
                    C1478n c1478n3 = (C1478n) arrayList.get(i14);
                    if (c1478n3.m6222c() == iM56582f1) {
                        c1478n = c1478n3;
                        break;
                    }
                    i14++;
                }
            }
            if (c1478n == null) {
                c1478n = new C1478n(i11);
            }
            arrayList.add(c1478n);
        }
        if (c1478n.m6220a(constraintWidget)) {
            if (constraintWidget instanceof C1483f) {
                C1483f c1483f = (C1483f) constraintWidget;
                c1483f.m6323e1().m6022c(c1483f.m6324f1() == 0 ? 1 : 0, arrayList, c1478n);
            }
            if (i11 == 0) {
                constraintWidget.f5330K0 = c1478n.m6222c();
                constraintWidget.f5327J.m6022c(i11, arrayList, c1478n);
                constraintWidget.f5331L.m6022c(i11, arrayList, c1478n);
            } else {
                constraintWidget.f5332L0 = c1478n.m6222c();
                constraintWidget.f5329K.m6022c(i11, arrayList, c1478n);
                constraintWidget.f5334N.m6022c(i11, arrayList, c1478n);
                constraintWidget.f5333M.m6022c(i11, arrayList, c1478n);
            }
            constraintWidget.f5337Q.m6022c(i11, arrayList, c1478n);
        }
        return c1478n;
    }

    /* renamed from: b */
    public static C1478n m6208b(ArrayList arrayList, int i11) {
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C1478n c1478n = (C1478n) arrayList.get(i12);
            if (i11 == c1478n.f5472b) {
                return c1478n;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x037f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m6209c(androidx.constraintlayout.solver.widgets.C1481d r17, androidx.constraintlayout.solver.widgets.analyzer.C1466b.b r18) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.AbstractC1472h.m6209c(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.widgets.analyzer.b$b):boolean");
    }

    /* renamed from: d */
    public static boolean m6210d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }
}
