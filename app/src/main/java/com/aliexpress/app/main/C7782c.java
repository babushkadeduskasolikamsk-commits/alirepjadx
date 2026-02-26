package com.aliexpress.app.main;

import androidx.view.AbstractC0472t;
import com.alibaba.aliexpresshd.C4145R;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.app.main.c */
/* loaded from: classes4.dex */
public final class C7782c extends AbstractC0472t {

    /* renamed from: d */
    public final InterfaceC5141d f23894d;

    /* renamed from: e */
    public final BottomNavigationView f23895e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7782c(InterfaceC5141d presenter, BottomNavigationView navigation) {
        super(true);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        this.f23894d = presenter;
        this.f23895e = navigation;
    }

    @Override // androidx.view.AbstractC0472t
    /* renamed from: d */
    public void mo1265d() {
        if (!m29327m() || m29326l()) {
            this.f23894d.mo20995d();
        } else {
            this.f23895e.setSelectedItemId(C4145R.c.f14136o);
        }
    }

    /* renamed from: l */
    public final boolean m29326l() {
        return this.f23895e.getSelectedItemId() == C4145R.c.f14136o;
    }

    /* renamed from: m */
    public final boolean m29327m() {
        return this.f23894d.mo20999h().m20989a().size() == 1;
    }
}
