package de;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.change.p068ui.changeEmail.ChangeEmailViewModelFactory;
import com.aliexpress.aer.change.p068ui.changeEmail.chooseVerificationMethod.ChooseVerificationMethodStrings;
import com.aliexpress.aer.change.p068ui.changeEmail.enterNewEmail.ChangeEnterEmailUiConfig;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodFragment;
import com.aliexpress.aer.change.p068ui.notAerAccount.NotAerAccountFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.EnterEmailConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.EnterEmailFragment;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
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

/* renamed from: de.b */
/* loaded from: classes4.dex */
public final class C14014b implements InterfaceC14013a {

    /* renamed from: a */
    public final InterfaceC18927a f41537a;

    /* renamed from: b */
    public final InterfaceC18928b f41538b;

    /* renamed from: c */
    public final String f41539c;

    /* renamed from: d */
    public final String f41540d;

    public C14014b(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f41537a = activityNavigationHost;
        this.f41538b = fragmentNavigationHost;
        this.f41539c = "confirmOld";
        this.f41540d = "confirmNew";
    }

    /* renamed from: J */
    public static /* synthetic */ void m49598J(C14014b c14014b, Fragment fragment, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        c14014b.m49599I(fragment, str);
    }

    /* renamed from: I */
    public final void m49599I(Fragment fragment, String str) {
        AbstractC2075o0 abstractC2075o0M9794r = this.f41538b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC2075o0 abstractC2075o0M10024p = AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41538b.getFragmentContainerId(), fragment);
        if (str != null) {
            abstractC2075o0M10024p.m10022g(str);
        }
        abstractC2075o0M10024p.mo9920i();
    }

    /* renamed from: K */
    public void m49600K(BaseConfirmCodeViewModel.ViewModelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m49599I(ConfirmCodeFragment.INSTANCE.m26107a(new ConfirmCodeConfig(this.f41540d, config, new ChangeEmailViewModelFactory.ConfirmCodeNewViewModelFactory(), null, new UserCredentialsChangeAnalyticsImpl(), 8, null), this), "confirm_code_new");
    }

    @Override // de.InterfaceC14018f, p040bl.InterfaceC3414c
    /* renamed from: a */
    public void mo15265a() {
        m49598J(this, new NotAerAccountFragment(), null, 2, null);
    }

    @Override // p040bl.InterfaceC3417f
    /* renamed from: b */
    public void mo15270b() {
        Nav.m30740h(this.f41537a.getActivity()).m30750D(AbstractC5752c.m23198a("/chat?&_title=Поддержка AliExpress&entry_point=profile&statusBarHeight=105&_currency=RUB&_lang=ru_RU&fromApp=true"));
    }

    @Override // de.InterfaceC14018f
    /* renamed from: c */
    public void mo49601c(String str) {
        if (str == null) {
            return;
        }
        Nav.m30740h(this.f41537a.getActivity()).m30750D(str);
    }

    @Override // de.InterfaceC14013a
    /* renamed from: n */
    public void mo49597n() {
        m49599I(ChooseVerificationMethodFragment.INSTANCE.m19551a(new ChooseVerificationMethodStrings(), new ChangeEmailViewModelFactory()), "choose_verification");
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: o */
    public void mo15266o(String requestKey, String flowSessionId, String credential) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(credential, "credential");
        if (Intrinsics.areEqual(requestKey, this.f41539c)) {
            m49598J(this, EnterEmailFragment.INSTANCE.m26496a(new EnterEmailConfig(new ChangeEnterEmailUiConfig(0, 1, null), flowSessionId, null, new ChangeEmailViewModelFactory.EnterEmailViewModelFactoryImpl())), null, 2, null);
        } else if (Intrinsics.areEqual(requestKey, this.f41540d)) {
            m49603r(credential);
        }
    }

    @Override // de.InterfaceC14018f
    /* renamed from: q */
    public void mo49602q(BaseConfirmCodeViewModel.ViewModelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m49599I(ConfirmCodeFragment.INSTANCE.m26107a(new ConfirmCodeConfig(this.f41539c, config, new ChangeEmailViewModelFactory.ConfirmCodeOldViewModelFactory(), null, new UserCredentialsChangeAnalyticsImpl(), 8, null), this), "confirm_code");
    }

    /* renamed from: r */
    public final void m49603r(String str) {
        C5787b.m23340b(C5753d.f19763a.m23206g(), str, null, null, null, null, null, 62, null);
        C23423c.m74135j(C23423c.f69808a, this.f41537a.getActivity(), AbstractC22973c.f68197a, 0, false, 12, null);
        EventCenter.m30730c(ProfileSettingsEvents.NAME, ProfileSettingsEvents.CHANGE_EMAIL.getEventId());
        this.f41537a.getActivity().finish();
    }

    @Override // p040bl.InterfaceC3417f
    /* renamed from: s */
    public void mo15271s(BaseConfirmCodeViewModel.ViewModelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m49600K(config);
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
        ConfirmCodeFragment confirmCodeFragmentM26107a = companion.m26107a(new ConfirmCodeConfig(null, new BaseConfirmCodeViewModel.ViewModelConfig(phone, verificationChannel, list, null, 0, codeLength != null ? codeLength.intValue() : 6, 24, null), new ChangeEmailViewModelFactory.ConfirmCodeNewViewModelFactory(), null, PasswordRecoveryAnalyticsImpl.f21580a, 9, null), this);
        AbstractC2075o0 abstractC2075o0M9794r = this.f41538b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41538b.getFragmentContainerId(), confirmCodeFragmentM26107a).mo9920i();
    }
}
