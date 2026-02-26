package de;

import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.change.p068ui.changePhone.ChangePhoneViewModelFactory;
import com.aliexpress.aer.change.p068ui.changePhone.chooseVerificationMethod.ChangePhoneChooseVerificationMethodStrings;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodFragment;
import com.aliexpress.aer.change.p068ui.notAerAccount.NotAerAccountFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneFragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.event.ProfileSettingsEvents;
import com.aliexpress.aer.login.tools.usecase.C5787b;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p649uj.AbstractC22250b;
import p741xd.AbstractC22973c;
import p818zj.C23423c;
import tk.AbstractC21890g;

/* renamed from: de.e */
/* loaded from: classes4.dex */
public final class C14017e implements InterfaceC14016d {

    /* renamed from: a */
    public final InterfaceC18927a f41543a;

    /* renamed from: b */
    public final InterfaceC18928b f41544b;

    /* renamed from: c */
    public String f41545c;

    /* renamed from: d */
    public String f41546d;

    public C14017e(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f41543a = activityNavigationHost;
        this.f41544b = fragmentNavigationHost;
    }

    @Override // de.InterfaceC14016d
    /* renamed from: G */
    public void mo49607G() {
        AbstractC2075o0 abstractC2075o0M9794r = this.f41544b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41544b.getFragmentContainerId(), ChooseVerificationMethodFragment.INSTANCE.m19551a(new ChangePhoneChooseVerificationMethodStrings(), new ChangePhoneViewModelFactory())).m10022g("choose_verification").mo9920i();
    }

    /* renamed from: I */
    public final void m49608I() {
        String str = this.f41546d;
        if (str != null) {
            C5787b.m23340b(C5753d.f19763a.m23206g(), null, str, this.f41545c, null, null, null, 57, null);
        }
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.CHANGE_PHONE.getEventId());
        C23423c.m74135j(C23423c.f69808a, this.f41543a.getActivity(), AbstractC22973c.f68198b, 0, false, 12, null);
        this.f41543a.getActivity().finish();
    }

    /* renamed from: J */
    public void m49609J(BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig, String str, String phoneWithoutCode) {
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        Intrinsics.checkNotNullParameter(phoneWithoutCode, "phoneWithoutCode");
        this.f41545c = str;
        this.f41546d = phoneWithoutCode;
        ConfirmCodeFragment confirmCodeFragmentM26107a = ConfirmCodeFragment.INSTANCE.m26107a(new ConfirmCodeConfig("confirmNew", viewModelConfig, new ChangePhoneViewModelFactory.ConfirmCodeNewViewModelFactory(), null, new UserCredentialsChangeAnalyticsImpl(), 8, null), this);
        AbstractC2075o0 abstractC2075o0M9794r = this.f41544b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41544b.getFragmentContainerId(), confirmCodeFragmentM26107a).m10022g(confirmCodeFragmentM26107a.getClass().getCanonicalName()).mo9920i();
    }

    /* renamed from: K */
    public void m49610K(BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig) {
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        ConfirmCodeFragment confirmCodeFragmentM26107a = ConfirmCodeFragment.INSTANCE.m26107a(new ConfirmCodeConfig("confirmOld", viewModelConfig, new ChangePhoneViewModelFactory.ConfirmCodeOldViewModelFactory(), null, new UserCredentialsChangeAnalyticsImpl(), 8, null), this);
        AbstractC2075o0 abstractC2075o0M9794r = this.f41544b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41544b.getFragmentContainerId(), confirmCodeFragmentM26107a).m10022g(confirmCodeFragmentM26107a.getClass().getCanonicalName()).mo9920i();
    }

    /* renamed from: L */
    public void m49611L(String flowSessionId) {
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        EnterPhoneFragment enterPhoneFragmentM26629a = EnterPhoneFragment.INSTANCE.m26629a(new EnterPhoneFragment.Config(new ChangePhoneViewModelFactory.EnterPhoneViewModelFactory(flowSessionId), new EnterPhoneFragment.Config.UiConfig(AbstractC21890g.f65155F)));
        AbstractC2075o0 abstractC2075o0M9794r = this.f41544b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41544b.getFragmentContainerId(), enterPhoneFragmentM26629a).mo9920i();
    }

    @Override // de.InterfaceC14018f, p040bl.InterfaceC3414c
    /* renamed from: a */
    public void mo15265a() {
        NotAerAccountFragment notAerAccountFragment = new NotAerAccountFragment();
        AbstractC2075o0 abstractC2075o0M9794r = this.f41544b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41544b.getFragmentContainerId(), notAerAccountFragment).mo9920i();
    }

    @Override // p040bl.InterfaceC3420i
    /* renamed from: b */
    public void mo15275b() {
        Nav.m30740h(this.f41543a.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // de.InterfaceC14018f
    /* renamed from: c */
    public void mo49601c(String str) {
        Nav.m30740h(this.f41543a.getActivity()).m30750D(str);
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: o */
    public void mo15266o(String requestKey, String flowSessionId, String credential) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(credential, "credential");
        if (Intrinsics.areEqual(requestKey, "confirmOld")) {
            m49611L(flowSessionId);
        } else if (Intrinsics.areEqual(requestKey, "confirmNew")) {
            m49608I();
        }
    }

    @Override // de.InterfaceC14018f
    /* renamed from: q */
    public void mo49602q(BaseConfirmCodeViewModel.ViewModelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m49610K(config);
    }

    @Override // p040bl.InterfaceC3420i
    /* renamed from: s */
    public void mo15276s(BaseConfirmCodeViewModel.ViewModelConfig verifyPhoneConfig, Credential.Phone phone) {
        Intrinsics.checkNotNullParameter(verifyPhoneConfig, "verifyPhoneConfig");
        Intrinsics.checkNotNullParameter(phone, "phone");
        m49609J(verifyPhoneConfig, phone.getPhoneInfo().getCountryCode(), phone.getPhoneInfo().getPhoneNumber());
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: y */
    public void mo15267y(String phone, VerificationResendCodeData data) {
        List<VerificationChannel> listListOf;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(data, "data");
        ConfirmCodeFragment.Companion companion = ConfirmCodeFragment.INSTANCE;
        VerificationChannel channel = data.getChannel();
        if (channel == null) {
            channel = VerificationChannel.CALL;
        }
        VerificationChannel verificationChannel = channel;
        ResendCodeData resendCodeData = data.getResendCodeData();
        if (resendCodeData == null || (listListOf = resendCodeData.getResendChannels()) == null) {
            listListOf = CollectionsKt.listOf(VerificationChannel.SMS);
        }
        List<VerificationChannel> list = listListOf;
        Integer codeLength = data.getCodeLength();
        ConfirmCodeFragment confirmCodeFragmentM26107a = companion.m26107a(new ConfirmCodeConfig(null, new BaseConfirmCodeViewModel.ViewModelConfig(phone, verificationChannel, list, null, 0, codeLength != null ? codeLength.intValue() : 6, 24, null), new ChangePhoneViewModelFactory.ConfirmCodeNewViewModelFactory(), null, PasswordRecoveryAnalyticsImpl.f21580a, 9, null), this);
        AbstractC2075o0 abstractC2075o0M9794r = this.f41544b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41544b.getFragmentContainerId(), confirmCodeFragmentM26107a).mo9920i();
    }
}
