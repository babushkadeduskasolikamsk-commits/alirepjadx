package p319j2;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import p286i2.C15291a;

/* renamed from: j2.c */
/* loaded from: classes.dex */
public abstract class AbstractC17385c extends ConstraintWidget {

    /* renamed from: N0 */
    public ArrayList f50352N0 = new ArrayList();

    /* renamed from: a */
    public void m56583a(ConstraintWidget constraintWidget) {
        this.f50352N0.add(constraintWidget);
        if (constraintWidget.m6063L() != null) {
            ((AbstractC17385c) constraintWidget.m6063L()).m56585g1(constraintWidget);
        }
        constraintWidget.m6074Q0(this);
    }

    /* renamed from: e1 */
    public ArrayList m56584e1() {
        return this.f50352N0;
    }

    /* renamed from: f1 */
    public abstract void mo6248f1();

    /* renamed from: g1 */
    public void m56585g1(ConstraintWidget constraintWidget) {
        this.f50352N0.remove(constraintWidget);
        constraintWidget.mo6115k0();
    }

    /* renamed from: h1 */
    public void m56586h1() {
        this.f50352N0.clear();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: k0 */
    public void mo6115k0() {
        this.f50352N0.clear();
        super.mo6115k0();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: n0 */
    public void mo6121n0(C15291a c15291a) {
        super.mo6121n0(c15291a);
        int size = this.f50352N0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((ConstraintWidget) this.f50352N0.get(i11)).mo6121n0(c15291a);
        }
    }
}
