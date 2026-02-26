package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* renamed from: androidx.cardview.widget.a */
/* loaded from: classes3.dex */
public class C1370a implements InterfaceC1372c {
    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: a */
    public void mo5438a(InterfaceC1371b interfaceC1371b, float f11) {
        m5453p(interfaceC1371b).m5461h(f11);
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: b */
    public float mo5439b(InterfaceC1371b interfaceC1371b) {
        return m5453p(interfaceC1371b).m5457d();
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: c */
    public void mo5440c(InterfaceC1371b interfaceC1371b, float f11) {
        interfaceC1371b.mo5437g().setElevation(f11);
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: d */
    public float mo5441d(InterfaceC1371b interfaceC1371b) {
        return m5453p(interfaceC1371b).m5456c();
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: e */
    public ColorStateList mo5442e(InterfaceC1371b interfaceC1371b) {
        return m5453p(interfaceC1371b).m5455b();
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: f */
    public float mo5443f(InterfaceC1371b interfaceC1371b) {
        return mo5439b(interfaceC1371b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: g */
    public void mo5444g(InterfaceC1371b interfaceC1371b) {
        mo5452o(interfaceC1371b, mo5441d(interfaceC1371b));
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: h */
    public void mo5445h(InterfaceC1371b interfaceC1371b, Context context, ColorStateList colorStateList, float f11, float f12, float f13) {
        interfaceC1371b.mo5433c(new C1373d(colorStateList, f11));
        View viewMo5437g = interfaceC1371b.mo5437g();
        viewMo5437g.setClipToOutline(true);
        viewMo5437g.setElevation(f12);
        mo5452o(interfaceC1371b, f13);
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: i */
    public float mo5446i(InterfaceC1371b interfaceC1371b) {
        return interfaceC1371b.mo5437g().getElevation();
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: j */
    public void mo5447j(InterfaceC1371b interfaceC1371b) {
        mo5452o(interfaceC1371b, mo5441d(interfaceC1371b));
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: k */
    public void mo5448k(InterfaceC1371b interfaceC1371b) {
        if (!interfaceC1371b.mo5434d()) {
            interfaceC1371b.mo5432b(0, 0, 0, 0);
            return;
        }
        float fMo5441d = mo5441d(interfaceC1371b);
        float fMo5439b = mo5439b(interfaceC1371b);
        int iCeil = (int) Math.ceil(AbstractC1374e.m5463a(fMo5441d, fMo5439b, interfaceC1371b.mo5436f()));
        int iCeil2 = (int) Math.ceil(AbstractC1374e.m5464b(fMo5441d, fMo5439b, interfaceC1371b.mo5436f()));
        interfaceC1371b.mo5432b(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: l */
    public void mo5449l() {
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: m */
    public float mo5450m(InterfaceC1371b interfaceC1371b) {
        return mo5439b(interfaceC1371b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: n */
    public void mo5451n(InterfaceC1371b interfaceC1371b, ColorStateList colorStateList) {
        m5453p(interfaceC1371b).m5459f(colorStateList);
    }

    @Override // androidx.cardview.widget.InterfaceC1372c
    /* renamed from: o */
    public void mo5452o(InterfaceC1371b interfaceC1371b, float f11) {
        m5453p(interfaceC1371b).m5460g(f11, interfaceC1371b.mo5434d(), interfaceC1371b.mo5436f());
        mo5448k(interfaceC1371b);
    }

    /* renamed from: p */
    public final C1373d m5453p(InterfaceC1371b interfaceC1371b) {
        return (C1373d) interfaceC1371b.mo5435e();
    }
}
