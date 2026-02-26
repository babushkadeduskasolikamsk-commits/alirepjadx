package sd;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.binding.platform.email.enterEmail.BindingEnterEmailUiConfig;
import com.aliexpress.aer.binding.platform.email.enterEmail.BindingEnterEmailViewModelFactory;
import com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment;
import com.aliexpress.aer.binding.platform.unified.verifyBindedCredential.BindingVerifyBindedCredentialViewModelFactory;
import com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyPrimaryCredentialViewModelFactory;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.EnterEmailConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.EnterEmailFragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.event.ProfileSettingsEvents;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p040bl.InterfaceC3417f;
import p330jd.AbstractC17492c;
import p430nd.InterfaceC19428a;
import p649uj.AbstractC22250b;
import p818zj.C23423c;
import tk.AbstractC21890g;

/* renamed from: sd.a */
/* loaded from: classes4.dex */
public final class C21510a implements InterfaceC3417f, InterfaceC19428a {

    /* renamed from: a */
    public final InterfaceC18928b f63767a;

    /* renamed from: b */
    public final InterfaceC18927a f63768b;

    public C21510a(InterfaceC18928b fragmentNavigationHost, InterfaceC18927a activityNavigationHost) {
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        this.f63767a = fragmentNavigationHost;
        this.f63768b = activityNavigationHost;
    }

    @Override // p430nd.InterfaceC19428a
    /* renamed from: a */
    public void mo62324a(BaseConfirmCodeViewModel.ViewModelConfig confirmCodeViewModelConfig) {
        Intrinsics.checkNotNullParameter(confirmCodeViewModelConfig, "confirmCodeViewModelConfig");
        m69039f(new ConfirmCodeConfig(null, confirmCodeViewModelConfig, new BindingVerifyPrimaryCredentialViewModelFactory(), null, null, 25, null));
    }

    @Override // p040bl.InterfaceC3417f
    /* renamed from: b */
    public void mo15270b() {
        Nav.m30740h(this.f63768b.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // p430nd.InterfaceC19428a
    /* renamed from: c */
    public void mo62325c() {
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.BIND_EMAIL.getEventId());
        C23423c.m74135j(C23423c.f69808a, this.f63768b.getActivity(), AbstractC17492c.f50569b, 0, false, 12, null);
        this.f63768b.getActivity().finish();
    }

    /* renamed from: d */
    public void m69037d(String str) {
        EnterEmailFragment enterEmailFragmentM26496a = EnterEmailFragment.INSTANCE.m26496a(new EnterEmailConfig(new BindingEnterEmailUiConfig(str != null ? AbstractC17492c.f50568a : AbstractC21890g.f65198w), "", str, new BindingEnterEmailViewModelFactory()));
        AbstractC2075o0 abstractC2075o0M9794r = this.f63767a.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f63767a.getFragmentContainerId(), enterEmailFragmentM26496a).m10022g(enterEmailFragmentM26496a.getClass().getCanonicalName()).mo9920i();
    }

    /* renamed from: e */
    public void m69038e(ConfirmCodeConfig confirmCodeConfig) {
        Intrinsics.checkNotNullParameter(confirmCodeConfig, "confirmCodeConfig");
        BindingConfirmCodeFragment bindingConfirmCodeFragmentM19404a = BindingConfirmCodeFragment.INSTANCE.m19404a(confirmCodeConfig);
        AbstractC2075o0 abstractC2075o0M9794r = this.f63767a.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f63767a.getFragmentContainerId(), bindingConfirmCodeFragmentM19404a).m10022g(bindingConfirmCodeFragmentM19404a.getClass().getCanonicalName()).mo9920i();
    }

    /* renamed from: f */
    public void m69039f(ConfirmCodeConfig confirmCodeConfig) {
        Intrinsics.checkNotNullParameter(confirmCodeConfig, "confirmCodeConfig");
        BindingConfirmCodeFragment bindingConfirmCodeFragmentM19404a = BindingConfirmCodeFragment.INSTANCE.m19404a(confirmCodeConfig);
        AbstractC2075o0 abstractC2075o0M9794r = this.f63767a.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f63767a.getFragmentContainerId(), bindingConfirmCodeFragmentM19404a).mo9920i();
    }

    @Override // p040bl.InterfaceC3417f
    /* renamed from: s */
    public void mo15271s(BaseConfirmCodeViewModel.ViewModelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m69038e(new ConfirmCodeConfig(null, config, new BindingVerifyBindedCredentialViewModelFactory(), null, null, 25, null));
    }
}
