package p706wd;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6840k;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import kotlin.jvm.internal.Intrinsics;
import p040bl.InterfaceC3412a;
import p483p3.AbstractC20042a;
import uk.InterfaceC22256a;
import uk.InterfaceC22257b;

/* renamed from: wd.a */
/* loaded from: classes4.dex */
public final class C22730a implements InterfaceC6840k {

    /* renamed from: a */
    public final InterfaceC22256a f67526a;

    /* renamed from: b */
    public final InterfaceC22257b f67527b;

    /* renamed from: c */
    public final InterfaceC5769n f67528c;

    /* renamed from: d */
    public final InterfaceC3412a f67529d;

    /* renamed from: e */
    public final ConfirmCodeAnalytics f67530e;

    /* renamed from: f */
    public final ConfirmCodeFreshFragment.Config f67531f;

    public C22730a(InterfaceC22256a bindingVerifyAttemptRepository, InterfaceC22257b bindingVerifyConfirmRepository, InterfaceC5769n verificationResendCodeRepository, InterfaceC3412a navigator, ConfirmCodeAnalytics confirmCodeAnalytics, ConfirmCodeFreshFragment.Config config) {
        Intrinsics.checkNotNullParameter(bindingVerifyAttemptRepository, "bindingVerifyAttemptRepository");
        Intrinsics.checkNotNullParameter(bindingVerifyConfirmRepository, "bindingVerifyConfirmRepository");
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(confirmCodeAnalytics, "confirmCodeAnalytics");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f67526a = bindingVerifyAttemptRepository;
        this.f67527b = bindingVerifyConfirmRepository;
        this.f67528c = verificationResendCodeRepository;
        this.f67529d = navigator;
        this.f67530e = confirmCodeAnalytics;
        this.f67531f = config;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new BindConfirmCodeFreshViewModel(this.f67526a, this.f67527b, this.f67529d, this.f67528c, this.f67530e, this.f67531f);
    }
}
