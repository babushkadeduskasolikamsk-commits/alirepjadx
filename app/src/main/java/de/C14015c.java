package de;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.change.p068ui.changePassword.ChangePasswordViewModelFactory;
import com.aliexpress.aer.change.p068ui.changePassword.chooseVerificationMethod.ChangePasswordVerificationMethodStrings;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodFragment;
import com.aliexpress.aer.change.p068ui.notAerAccount.NotAerAccountFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2Fragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.CreateNewPasswordV2ViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.Type;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p040bl.InterfaceC3414c;
import p040bl.InterfaceC3415d;
import p364kf.C17759a;
import p649uj.AbstractC22250b;
import p741xd.AbstractC22973c;
import p818zj.C23423c;

/* renamed from: de.c */
/* loaded from: classes4.dex */
public final class C14015c implements InterfaceC14018f, InterfaceC3414c, InterfaceC3415d {

    /* renamed from: a */
    public final InterfaceC18927a f41541a;

    /* renamed from: b */
    public final InterfaceC18928b f41542b;

    public C14015c(InterfaceC18927a activityNavigationHost, InterfaceC18928b fragmentNavigationHost) {
        Intrinsics.checkNotNullParameter(activityNavigationHost, "activityNavigationHost");
        Intrinsics.checkNotNullParameter(fragmentNavigationHost, "fragmentNavigationHost");
        this.f41541a = activityNavigationHost;
        this.f41542b = fragmentNavigationHost;
    }

    /* renamed from: r */
    private final void m49604r(Fragment fragment, String str) {
        AbstractC2075o0 abstractC2075o0M9794r = this.f41542b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC2075o0 abstractC2075o0M10024p = AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41542b.getFragmentContainerId(), fragment);
        if (str != null) {
            abstractC2075o0M10024p.m10022g(str);
        }
        abstractC2075o0M10024p.mo9920i();
    }

    /* renamed from: s */
    public static /* synthetic */ void m49605s(C14015c c14015c, Fragment fragment, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        c14015c.m49604r(fragment, str);
    }

    /* renamed from: G */
    public void m49606G() {
        m49604r(ChooseVerificationMethodFragment.INSTANCE.m19551a(new ChangePasswordVerificationMethodStrings(), new ChangePasswordViewModelFactory()), "ChooseVerificationMethodFragment");
    }

    @Override // de.InterfaceC14018f, p040bl.InterfaceC3414c
    /* renamed from: a */
    public void mo15265a() {
        m49605s(this, new NotAerAccountFragment(), null, 2, null);
    }

    @Override // p040bl.InterfaceC3415d
    /* renamed from: b */
    public void mo15268b() {
        C23423c.m74135j(C23423c.f69808a, this.f41541a.getActivity(), AbstractC22973c.f68214r, 0, false, 12, null);
        this.f41541a.getActivity().finish();
    }

    @Override // de.InterfaceC14018f
    /* renamed from: c */
    public void mo49601c(String str) {
        Nav.m30740h(this.f41541a.getActivity()).m30750D(str);
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: o */
    public void mo15266o(String requestKey, String flowSessionId, String credential) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(credential, "credential");
        m49605s(this, C17759a.m57807F() ? CreateNewPasswordFreshFragment.INSTANCE.m26253a(new CreateNewPasswordConfig(new CreateNewPasswordV2ViewModel.ViewModelConfig(flowSessionId, Type.CHANGE_PASSWORD), new ChangePasswordViewModelFactory()), this) : CreateNewPasswordV2Fragment.INSTANCE.m26319a(new CreateNewPasswordConfig(new CreateNewPasswordV2ViewModel.ViewModelConfig(flowSessionId, Type.CHANGE_PASSWORD), new ChangePasswordViewModelFactory()), this), null, 2, null);
    }

    @Override // de.InterfaceC14018f
    /* renamed from: q */
    public void mo49602q(BaseConfirmCodeViewModel.ViewModelConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        m49604r(ConfirmCodeFragment.INSTANCE.m26107a(new ConfirmCodeConfig(null, config, new ChangePasswordViewModelFactory(), null, new UserCredentialsChangeAnalyticsImpl(), 9, null), this), "BaseConfirmCodeFragment");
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
        ConfirmCodeFragment confirmCodeFragmentM26107a = companion.m26107a(new ConfirmCodeConfig(null, new BaseConfirmCodeViewModel.ViewModelConfig(phone, verificationChannel, list, null, 0, codeLength != null ? codeLength.intValue() : 6, 24, null), new ChangePasswordViewModelFactory(), null, PasswordRecoveryAnalyticsImpl.f21580a, 9, null), this);
        AbstractC2075o0 abstractC2075o0M9794r = this.f41542b.mo28744l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f41542b.getFragmentContainerId(), confirmCodeFragmentM26107a).mo9920i();
    }
}
