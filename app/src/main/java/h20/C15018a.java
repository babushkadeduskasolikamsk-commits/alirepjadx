package h20;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: h20.a */
/* loaded from: classes5.dex */
public final class C15018a extends AbstractC15020c {

    /* renamed from: a */
    public final SideSheetBehavior f44427a;

    public C15018a(SideSheetBehavior sideSheetBehavior) {
        this.f44427a = sideSheetBehavior;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: a */
    public int mo52492a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: b */
    public float mo52493b(int i11) {
        float fMo52496e = mo52496e();
        return (i11 - fMo52496e) / (mo52495d() - fMo52496e);
    }

    @Override // h20.AbstractC15020c
    /* renamed from: c */
    public int mo52494c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: d */
    public int mo52495d() {
        return Math.max(0, this.f44427a.m39665m0() + this.f44427a.m39663k0());
    }

    @Override // h20.AbstractC15020c
    /* renamed from: e */
    public int mo52496e() {
        return (-this.f44427a.m39656d0()) - this.f44427a.m39663k0();
    }

    @Override // h20.AbstractC15020c
    /* renamed from: f */
    public int mo52497f() {
        return this.f44427a.m39663k0();
    }

    @Override // h20.AbstractC15020c
    /* renamed from: g */
    public int mo52498g() {
        return -this.f44427a.m39656d0();
    }

    @Override // h20.AbstractC15020c
    /* renamed from: h */
    public int mo52499h(View view) {
        return view.getRight() + this.f44427a.m39663k0();
    }

    @Override // h20.AbstractC15020c
    /* renamed from: i */
    public int mo52500i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // h20.AbstractC15020c
    /* renamed from: j */
    public int mo52501j() {
        return 1;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: k */
    public boolean mo52502k(float f11) {
        return f11 > 0.0f;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: l */
    public boolean mo52503l(View view) {
        return view.getRight() < (mo52495d() - mo52496e()) / 2;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: m */
    public boolean mo52504m(float f11, float f12) {
        return AbstractC15021d.m52508a(f11, f12) && Math.abs(f11) > ((float) this.f44427a.m39667o0());
    }

    @Override // h20.AbstractC15020c
    /* renamed from: n */
    public boolean mo52505n(View view, float f11) {
        return Math.abs(((float) view.getLeft()) + (f11 * this.f44427a.m39661i0())) > this.f44427a.m39662j0();
    }

    @Override // h20.AbstractC15020c
    /* renamed from: o */
    public void mo52506o(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
        marginLayoutParams.leftMargin = i11;
    }

    @Override // h20.AbstractC15020c
    /* renamed from: p */
    public void mo52507p(ViewGroup.MarginLayoutParams marginLayoutParams, int i11, int i12) {
        if (i11 <= this.f44427a.m39666n0()) {
            marginLayoutParams.leftMargin = i12;
        }
    }
}
