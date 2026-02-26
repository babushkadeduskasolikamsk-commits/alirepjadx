package p644ud;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.binding.platform.phone.enterPhone.BindingEnterPhoneViewModelFactory;
import com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment;
import com.aliexpress.aer.binding.platform.unified.verifyBindedCredential.BindingVerifyBindedCredentialViewModelFactory;
import com.aliexpress.aer.binding.platform.unified.verifyPrimaryCredential.BindingVerifyPrimaryCredentialViewModelFactory;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneFragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.event.ProfileSettingsEvents;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p330jd.AbstractC17492c;
import p388ld.InterfaceC18913a;
import p649uj.AbstractC22250b;
import p818zj.C23423c;
import tk.AbstractC21890g;

/* renamed from: ud.b */
/* loaded from: classes4.dex */
public final class C22207b implements InterfaceC18913a {

    /* renamed from: a */
    public final InterfaceC18928b f65903a;

    /* renamed from: b */
    public final InterfaceC18927a f65904b;

    public C22207b(InterfaceC18928b fragmentNavigationHost, InterfaceC18927a activityNavigationHost) {
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        this.f65903a = fragmentNavigationHost;
        this.f65904b = activityNavigationHost;
    }

    @Override // p430nd.InterfaceC19428a
    /* renamed from: a */
    public void mo62324a(BaseConfirmCodeViewModel.ViewModelConfig confirmCodeViewModelConfig) {
        Intrinsics.checkNotNullParameter(confirmCodeViewModelConfig, "confirmCodeViewModelConfig");
        m70840e(new ConfirmCodeConfig(null, confirmCodeViewModelConfig, new BindingVerifyPrimaryCredentialViewModelFactory(), null, null, 25, null));
    }

    @Override // p040bl.InterfaceC3420i
    /* renamed from: b */
    public void mo15275b() {
        Nav.m30740h(this.f65904b.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // p430nd.InterfaceC19428a
    /* renamed from: c */
    public void mo62325c() {
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.BIND_PHONE.getEventId());
        C23423c.m74135j(C23423c.f69808a, this.f65904b.getActivity(), AbstractC17492c.f50570c, 0, false, 12, null);
        this.f65904b.getActivity().finish();
    }

    /* renamed from: d */
    public void m70839d(ConfirmCodeConfig confirmCodeConfig) {
        Intrinsics.checkNotNullParameter(confirmCodeConfig, "confirmCodeConfig");
        BindingConfirmCodeFragment bindingConfirmCodeFragmentM19404a = BindingConfirmCodeFragment.INSTANCE.m19404a(confirmCodeConfig);
        AbstractC2075o0 abstractC2075o0M9794r = this.f65903a.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f65903a.getFragmentContainerId(), bindingConfirmCodeFragmentM19404a).m10022g(bindingConfirmCodeFragmentM19404a.getClass().getCanonicalName()).mo9920i();
    }

    /* renamed from: e */
    public void m70840e(ConfirmCodeConfig confirmCodeConfig) {
        Intrinsics.checkNotNullParameter(confirmCodeConfig, "confirmCodeConfig");
        BindingConfirmCodeFragment bindingConfirmCodeFragmentM19404a = BindingConfirmCodeFragment.INSTANCE.m19404a(confirmCodeConfig);
        AbstractC2075o0 abstractC2075o0M9794r = this.f65903a.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f65903a.getFragmentContainerId(), bindingConfirmCodeFragmentM19404a).mo9920i();
    }

    @Override // p388ld.InterfaceC18913a
    /* renamed from: r */
    public void mo60813r() {
        EnterPhoneFragment enterPhoneFragmentM26629a = EnterPhoneFragment.INSTANCE.m26629a(new EnterPhoneFragment.Config(new BindingEnterPhoneViewModelFactory(), new EnterPhoneFragment.Config.UiConfig(AbstractC21890g.f65180e)));
        AbstractC2075o0 abstractC2075o0M9794r = this.f65903a.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f65903a.getFragmentContainerId(), enterPhoneFragmentM26629a).m10022g("EnterPhoneFragment").mo9920i();
    }

    @Override // p040bl.InterfaceC3420i
    /* renamed from: s */
    public void mo15276s(BaseConfirmCodeViewModel.ViewModelConfig verifyPhoneConfig, Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(verifyPhoneConfig, "verifyPhoneConfig");
        Intrinsics.checkNotNullParameter(phone, "phone");
        m70839d(new ConfirmCodeConfig(null, verifyPhoneConfig, new BindingVerifyBindedCredentialViewModelFactory(), null, null, 25, null));
    }
}
