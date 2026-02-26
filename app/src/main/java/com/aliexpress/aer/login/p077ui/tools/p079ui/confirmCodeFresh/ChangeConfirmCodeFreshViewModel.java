package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import al.InterfaceC0248a;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p040bl.InterfaceC3413b;
import uk.InterfaceC22261f;

/* loaded from: classes4.dex */
public final class ChangeConfirmCodeFreshViewModel extends BaseConfirmCodeFreshViewModel {

    /* renamed from: o */
    public final InterfaceC0248a f21691o;

    /* renamed from: p */
    public final InterfaceC3413b f21692p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeConfirmCodeFreshViewModel(InterfaceC0248a confirmCodeFreshVerifyCodeUseCase, InterfaceC3413b navigator, InterfaceC5769n verificationResendCodeRepository, ConfirmCodeAnalytics confirmCodeAnalytics, ConfirmCodeFreshFragment.Config config) {
        super(confirmCodeAnalytics, verificationResendCodeRepository, config);
        Intrinsics.checkNotNullParameter(confirmCodeFreshVerifyCodeUseCase, "confirmCodeFreshVerifyCodeUseCase");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(confirmCodeAnalytics, "confirmCodeAnalytics");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f21691o = confirmCodeFreshVerifyCodeUseCase;
        this.f21692p = navigator;
        m26147Y().setValue(new InterfaceC6842m.e(m26144V(), m26143U(), m26145W(), m26148Z(), m26149a0()));
    }

    /* renamed from: p0 */
    private final void m26173p0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChangeConfirmCodeFreshViewModel$verifyCode$1(this, null), 3, null);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BaseConfirmCodeFreshViewModel
    /* renamed from: I */
    public void mo26140I(String code, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        m26160k0(code);
        if (z11) {
            m26173p0();
        }
    }

    /* renamed from: o0 */
    public final void m26174o0(InterfaceC22261f.b.a.AbstractC23843a abstractC23843a) {
        Object value;
        Object value2;
        Object value3;
        if ((abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.C23844a) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.c) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.e) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.h)) {
            InterfaceC18369w0 interfaceC18369w0M26147Y = m26147Y();
            do {
                value = interfaceC18369w0M26147Y.getValue();
            } while (!interfaceC18369w0M26147Y.mo58754e(value, new InterfaceC6842m.b.C23655b(abstractC23843a.mo70917a())));
            return;
        }
        if ((abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.C23845b) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.d) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.f) || (abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.i)) {
            InterfaceC18369w0 interfaceC18369w0M26147Y2 = m26147Y();
            do {
                value2 = interfaceC18369w0M26147Y2.getValue();
            } while (!interfaceC18369w0M26147Y2.mo58754e(value2, new InterfaceC6842m.b.a(abstractC23843a.mo70917a())));
            return;
        }
        if (!(abstractC23843a instanceof InterfaceC22261f.b.a.AbstractC23843a.g)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC18369w0 interfaceC18369w0M26147Y3 = m26147Y();
        do {
            value3 = interfaceC18369w0M26147Y3.getValue();
        } while (!interfaceC18369w0M26147Y3.mo58754e(value3, new InterfaceC6842m.b.C23655b(((InterfaceC22261f.b.a.AbstractC23843a.g) abstractC23843a).mo70917a())));
        this.f21692p.mo15263a();
    }
}
