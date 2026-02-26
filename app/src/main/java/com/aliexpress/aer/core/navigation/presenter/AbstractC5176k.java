package com.aliexpress.aer.core.navigation.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18308h1;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.k */
/* loaded from: classes4.dex */
public abstract class AbstractC5176k implements InterfaceC5141d {

    /* renamed from: b */
    public final InterfaceC5141d f17992b;

    public AbstractC5176k(InterfaceC5141d presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f17992b = presenter;
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: a */
    public void mo20992a(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, C5138a activityFactory) {
        Intrinsics.checkNotNullParameter(activityFactory, "activityFactory");
        this.f17992b.mo20992a(fragment, str, interfaceC5178m, activityFactory);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: b */
    public void mo20993b(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.f17992b.mo20993b(screen, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: c */
    public void mo20994c(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f17992b.mo20994c(tag);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: d */
    public void mo20995d() {
        this.f17992b.mo20995d();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: e */
    public void mo20996e(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle fragmentData, Function1 bottomSheetFragmentBuilder) {
        Intrinsics.checkNotNullParameter(fragmentData, "fragmentData");
        Intrinsics.checkNotNullParameter(bottomSheetFragmentBuilder, "bottomSheetFragmentBuilder");
        this.f17992b.mo20996e(fragment, str, interfaceC5178m, fragmentData, bottomSheetFragmentBuilder);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: f */
    public void mo20997f() {
        this.f17992b.mo20997f();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: g */
    public InterfaceC18308h1 mo20998g() {
        return this.f17992b.mo20998g();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: h */
    public C5139b mo20999h() {
        return this.f17992b.mo20999h();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: i */
    public void mo21000i(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle fragmentData, Function1 dialogFragmentBuilder) {
        Intrinsics.checkNotNullParameter(fragmentData, "fragmentData");
        Intrinsics.checkNotNullParameter(dialogFragmentBuilder, "dialogFragmentBuilder");
        this.f17992b.mo21000i(fragment, str, interfaceC5178m, fragmentData, dialogFragmentBuilder);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    public boolean isActive() {
        return this.f17992b.isActive();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: j */
    public Fragment mo21001j() {
        return this.f17992b.mo21001j();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: k */
    public void mo21002k(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.f17992b.mo21002k(screen, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: l */
    public void mo21003l(String backstackTag, Function1 emptyBackStackCallback) {
        Intrinsics.checkNotNullParameter(backstackTag, "backstackTag");
        Intrinsics.checkNotNullParameter(emptyBackStackCallback, "emptyBackStackCallback");
        this.f17992b.mo21003l(backstackTag, emptyBackStackCallback);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: m */
    public boolean mo21004m() {
        return this.f17992b.mo21004m();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: n */
    public boolean mo21005n() {
        return this.f17992b.mo21005n();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: o */
    public void mo21006o(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.f17992b.mo21006o(screen, str, interfaceC5178m);
    }

    /* renamed from: p */
    public final InterfaceC5141d m21104p() {
        return this.f17992b;
    }
}
