package com.aliexpress.aer.notifications.onboarding.presentation.viewmodel;

import am.AbstractC0250b;
import bm.InterfaceC3430d;
import fm.InterfaceC14511a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import p713wl.InterfaceC22781b;
import p785yl.InterfaceC23241a;
import p820zl.InterfaceC23425a;

/* loaded from: classes4.dex */
public final class AgreementViewModel extends AbstractC0250b {

    /* renamed from: h */
    public final InterfaceC14511a f22492h;

    /* renamed from: i */
    public final InterfaceC22781b f22493i;

    /* renamed from: j */
    public final InterfaceC3430d f22494j;

    /* renamed from: k */
    public boolean f22495k;

    /* renamed from: l */
    public final InterfaceC23425a f22496l;

    public AgreementViewModel(InterfaceC14511a repository, InterfaceC22781b cache, InterfaceC3430d analytics) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f22492h = repository;
        this.f22493i = cache;
        this.f22494j = analytics;
        this.f22496l = new AgreementViewModel$viewProxy$1(this);
    }

    /* renamed from: f0 */
    private final void m27244f0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.viewmodel.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgreementViewModel.m27245g0((InterfaceC23241a) obj);
            }
        });
    }

    /* renamed from: g0 */
    public static final Unit m27245g0(InterfaceC23241a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo52289a(true);
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public InterfaceC23425a mo19562h() {
        return this.f22496l;
    }

    /* renamed from: i0 */
    public final void m27247i0(boolean z11) {
        this.f22495k = z11;
    }

    /* renamed from: j0 */
    public final void m27248j0(boolean z11) {
        this.f22494j.mo15292a(!z11);
    }

    /* renamed from: k0 */
    public final void m27249k0() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AgreementViewModel$onComplete$1(this, null), 3, null);
        m27244f0();
    }

    /* renamed from: l0 */
    public final void m27250l0() {
        this.f22494j.mo15293b();
    }
}
