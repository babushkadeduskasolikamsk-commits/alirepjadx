package p319j2;

import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.AbstractC1472h;
import androidx.constraintlayout.solver.widgets.analyzer.C1478n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: j2.b */
/* loaded from: classes.dex */
public class C17384b extends ConstraintWidget implements InterfaceC17383a {

    /* renamed from: N0 */
    public ConstraintWidget[] f50350N0 = new ConstraintWidget[4];

    /* renamed from: O0 */
    public int f50351O0 = 0;

    @Override // p319j2.InterfaceC17383a
    /* renamed from: a */
    public void mo56579a(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i11 = this.f50351O0 + 1;
        ConstraintWidget[] constraintWidgetArr = this.f50350N0;
        if (i11 > constraintWidgetArr.length) {
            this.f50350N0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f50350N0;
        int i12 = this.f50351O0;
        constraintWidgetArr2[i12] = constraintWidget;
        this.f50351O0 = i12 + 1;
    }

    @Override // p319j2.InterfaceC17383a
    /* renamed from: b */
    public void mo56580b() {
        this.f50351O0 = 0;
        Arrays.fill(this.f50350N0, (Object) null);
    }

    /* renamed from: e1 */
    public void m56581e1(ArrayList arrayList, int i11, C1478n c1478n) {
        for (int i12 = 0; i12 < this.f50351O0; i12++) {
            c1478n.m6220a(this.f50350N0[i12]);
        }
        for (int i13 = 0; i13 < this.f50351O0; i13++) {
            AbstractC1472h.m6207a(this.f50350N0[i13], i11, arrayList, c1478n);
        }
    }

    /* renamed from: f1 */
    public int m56582f1(int i11) {
        int i12;
        int i13;
        for (int i14 = 0; i14 < this.f50351O0; i14++) {
            ConstraintWidget constraintWidget = this.f50350N0[i14];
            if (i11 == 0 && (i13 = constraintWidget.f5330K0) != -1) {
                return i13;
            }
            if (i11 == 1 && (i12 = constraintWidget.f5332L0) != -1) {
                return i12;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: m */
    public void mo6118m(ConstraintWidget constraintWidget, HashMap map) {
        super.mo6118m(constraintWidget, map);
        C17384b c17384b = (C17384b) constraintWidget;
        this.f50351O0 = 0;
        int i11 = c17384b.f50351O0;
        for (int i12 = 0; i12 < i11; i12++) {
            mo56579a((ConstraintWidget) map.get(c17384b.f50350N0[i12]));
        }
    }

    /* renamed from: c */
    public void mo6336c(C1481d c1481d) {
    }
}
