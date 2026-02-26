package ie;

import al.InterfaceC0248a;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ChangeConfirmCodeFreshViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6840k;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3413b;
import p483p3.AbstractC20042a;

/* renamed from: ie.a */
/* loaded from: classes4.dex */
public final class C15379a implements InterfaceC6840k {

    /* renamed from: a */
    public final InterfaceC0248a f45435a;

    /* renamed from: b */
    public final InterfaceC5769n f45436b;

    /* renamed from: c */
    public final InterfaceC3413b f45437c;

    /* renamed from: d */
    public final ConfirmCodeAnalytics f45438d;

    /* renamed from: e */
    public final ConfirmCodeFreshFragment.Config f45439e;

    public C15379a(InterfaceC0248a confirmCodeFreshVerifyCodeUseCase, InterfaceC5769n verificationResendCodeRepository, InterfaceC3413b navigator, ConfirmCodeAnalytics confirmCodeAnalytics, ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(confirmCodeFreshVerifyCodeUseCase, "confirmCodeFreshVerifyCodeUseCase");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(confirmCodeAnalytics, "confirmCodeAnalytics");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f45435a = confirmCodeFreshVerifyCodeUseCase;
        this.f45436b = verificationResendCodeRepository;
        this.f45437c = navigator;
        this.f45438d = confirmCodeAnalytics;
        this.f45439e = config;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new ChangeConfirmCodeFreshViewModel(this.f45435a, this.f45437c, this.f45436b, this.f45438d, this.f45439e);
    }
}
