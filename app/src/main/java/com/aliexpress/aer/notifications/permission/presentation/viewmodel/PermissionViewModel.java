package com.aliexpress.aer.notifications.permission.presentation.viewmodel;

import am.AbstractC0250b;
import hm.InterfaceC15180a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p713wl.InterfaceC22781b;
import p785yl.InterfaceC23241a;
import p820zl.InterfaceC23425a;

/* loaded from: classes4.dex */
public final class PermissionViewModel extends AbstractC0250b {

    /* renamed from: h */
    public final InterfaceC22781b f22528h;

    /* renamed from: i */
    public final InterfaceC15180a f22529i;

    /* renamed from: j */
    public final InterfaceC23425a f22530j;

    public PermissionViewModel(InterfaceC22781b cache, InterfaceC15180a analytics) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f22528h = cache;
        this.f22529i = analytics;
        this.f22530j = new PermissionViewModel$viewProxy$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e0 */
    public static final Unit m27309e0(InterfaceC23241a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo52289a(true);
        return Unit.INSTANCE;
    }

    /* renamed from: d0 */
    public final void m27310d0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.notifications.permission.presentation.viewmodel.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PermissionViewModel.m27309e0((InterfaceC23241a) obj);
            }
        });
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public InterfaceC23425a mo19562h() {
        return this.f22530j;
    }

    /* renamed from: g0 */
    public final void m27312g0(String title, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f22529i.mo52969a(title, z11);
        if (z11) {
            return;
        }
        m27310d0();
    }
}
