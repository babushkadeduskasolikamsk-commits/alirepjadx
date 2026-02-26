package com.aliexpress.aer.login.p077ui.snsList;

import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.LoginMethod;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public final class SnsListHorizontalViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC6678c f21420i;

    /* renamed from: j */
    public final InterfaceC6686k f21421j;

    /* renamed from: k */
    public InterfaceC6767n f21422k;

    public SnsListHorizontalViewModel(InterfaceC6678c analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f21420i = analytics;
        this.f21421j = new SnsListHorizontalViewModel$viewProxy$1(this);
    }

    /* renamed from: f0 */
    public static final Unit m25765f0(LoginMethod.Social social, InterfaceC6767n interfaceC6767n, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53484F(social, interfaceC6767n);
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6686k mo19562h() {
        return this.f21421j;
    }

    /* renamed from: d0 */
    public final void m25767d0(List snsConfig, InterfaceC6767n listener) {
        Intrinsics.checkNotNullParameter(snsConfig, "snsConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f21422k = listener;
        mo19562h().setSnsList(snsConfig);
    }

    /* renamed from: e0 */
    public final void m25768e0(final LoginMethod.Social social) {
        Intrinsics.checkNotNullParameter(social, "social");
        final InterfaceC6767n interfaceC6767n = this.f21422k;
        if (interfaceC6767n == null) {
            return;
        }
        this.f21420i.mo25780a(social);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.snsList.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnsListHorizontalViewModel.m25765f0(social, interfaceC6767n, (InterfaceC15406a) obj);
            }
        });
    }
}
