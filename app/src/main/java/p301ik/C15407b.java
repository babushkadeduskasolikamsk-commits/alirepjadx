package p301ik;

import android.os.Bundle;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.AbstractC2094x;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.InterfaceC2770e;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.p077ui.block.BlockedLoginBottomSheetFragment;
import com.aliexpress.aer.login.p077ui.block.BlockedLoginBottomSheetFreshFragment;
import com.aliexpress.aer.login.p077ui.login.ErrorFragment;
import com.aliexpress.aer.login.p077ui.login.NeedJvRegistrationBottomSheetFragment;
import com.aliexpress.aer.login.p077ui.login.NeedJvRegistrationBottomSheetFreshFragment;
import com.aliexpress.aer.login.p077ui.login.WarningBottomSheetFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.LoginByEmailAgainFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.LoginByEmailAgainFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.confirmcode.LoginConfirmCodeViewModelFactory;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.AccountUiModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialFragment;
import com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithEmailFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithEmailFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsFreshFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.C6324l1;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFragment;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmFreshFragment;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedFragment;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshFragment;
import com.aliexpress.aer.login.p077ui.passwordRecovery.PasswordRecoveryActivity;
import com.aliexpress.aer.login.p077ui.passwordRecovery.confirmCode.PasswordRecoveryConfirmCodeViewModelFactory;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFragment;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneFreshFragment;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFragment;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshFragment;
import com.aliexpress.aer.login.p077ui.social.AbstractC6768o;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainFragment;
import com.aliexpress.aer.login.p077ui.social.again.LoginBySocialAgainFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.PasswordRecoveryAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel;
import com.aliexpress.aer.login.tools.AbstractC5752c;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.service.nav.Nav;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p364kf.C17759a;
import p394ll.AbstractC18945c;
import p649uj.AbstractC22250b;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23182d;
import sk.InterfaceC21574b;

/* renamed from: ik.b */
/* loaded from: classes4.dex */
public final class C15407b implements InterfaceC15406a {

    /* renamed from: a */
    public final FragmentActivity f45489a;

    /* renamed from: b */
    public final int f45490b;

    /* renamed from: c */
    public final C15409d f45491c;

    public C15407b(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f45489a = activity;
        this.f45490b = AbstractC23180b.f68885O;
        this.f45491c = new C15409d(activity);
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: A */
    public void mo53479A() {
        FragmentManager fragmentManagerM9661l1 = this.f45489a.m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        String str = C17759a.m57807F() ? "RegistrationByPhoneFreshFragment" : "RegistrationByPhoneFragment";
        if (fragmentManagerM9661l1.m9792q0(str) != null) {
            fragmentManagerM9661l1.m9776k1(str, 0);
            return;
        }
        Fragment fragmentM25469a = C17759a.m57807F() ? RegistrationByPhoneFreshFragment.INSTANCE.m25469a() : RegistrationByPhoneFragment.INSTANCE.m25437a();
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10025q(this.f45490b, fragmentM25469a, str).m10022g(str).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: B */
    public void mo53480B(LoginMethod.Social socialLoginMethod, String str, String str2, String analyticsPage) {
        Intrinsics.checkNotNullParameter(socialLoginMethod, "socialLoginMethod");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Fragment fragmentM25882a = C17759a.m57807F() ? LoginBySocialAgainFreshFragment.INSTANCE.m25882a(socialLoginMethod, str, str2, analyticsPage) : LoginBySocialAgainFragment.INSTANCE.m25862a(socialLoginMethod, str, str2, analyticsPage);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10025q(this.f45490b, fragmentM25882a, "loginBySocialAgain").m10022g("loginBySocialAgain").mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: C */
    public void mo53481C(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        List listM9705F0 = this.f45489a.m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        InterfaceC2770e interfaceC2770e = (Fragment) CollectionsKt.last(listM9705F0);
        if (interfaceC2770e instanceof InterfaceC21574b) {
            ((InterfaceC21574b) interfaceC2770e).getLauncher().m1256a(email);
        } else {
            this.f45489a.startActivity(PasswordRecoveryActivity.INSTANCE.m25211a(this.f45489a, email));
        }
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: D */
    public void mo53482D() {
        FragmentManager fragmentManagerM9661l1 = this.f45489a.m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        String str = C17759a.m57807F() ? "LoginUnifiedFreshFragment" : "LoginUnifiedFragment";
        if (fragmentManagerM9661l1.m9792q0(str) != null) {
            fragmentManagerM9661l1.m9776k1(str, 0);
            return;
        }
        Fragment fragmentM25127a = C17759a.m57807F() ? LoginUnifiedFreshFragment.INSTANCE.m25127a() : LoginUnifiedFragment.INSTANCE.m24992a();
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10025q(this.f45490b, fragmentM25127a, str).m10022g(str).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: E */
    public void mo53483E() {
        ErrorFragment errorFragmentM23431a = ErrorFragment.INSTANCE.m23431a();
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10025q(this.f45490b, errorFragmentM23431a, errorFragmentM23431a.getClass().getCanonicalName()).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: F */
    public void mo53484F(LoginMethod.Social method, InterfaceC6767n listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbstractC6768o.m25968b(null, method, null, false, listener, this.f45489a, 9, null);
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: H */
    public void mo53485H() {
        Nav.m30740h(this.f45489a).m30750D(AbstractC5752c.m23198a("/chat/forgotten-account"));
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: a */
    public void mo15265a() {
        mo53497v();
    }

    /* renamed from: b */
    public final Fragment m53503b() {
        List listM9705F0 = this.f45489a.m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        return (Fragment) CollectionsKt.lastOrNull(listM9705F0);
    }

    /* renamed from: c */
    public final boolean m53504c() {
        String language = C4886a.m20336i(C4886a.m20334a()).getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return StringsKt.contains((CharSequence) language, (CharSequence) "ru", true);
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: d */
    public void mo53486d() {
        String string = m53504c() ? this.f45489a.getString(AbstractC23182d.f69032D) : "https://business.aliexpress.ru/legal-docs";
        Intrinsics.checkNotNull(string);
        m53505q(string);
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: e */
    public void mo53487e(String str, SuggestedAccount account, RegistrationParams registrationSuggestionParams) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(registrationSuggestionParams, "registrationSuggestionParams");
        Fragment fragmentM24423a = C17759a.m57807F() ? BindPhoneWithEmailFreshFragment.INSTANCE.m24423a(str, account, registrationSuggestionParams) : BindPhoneWithEmailFragment.INSTANCE.m24396a(str, account, registrationSuggestionParams);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45490b, fragmentM24423a).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: f */
    public void mo53488f(SnsProfile snsProfile, String str, RegistrationParams registrationSuggestionParams) {
        Intrinsics.checkNotNullParameter(registrationSuggestionParams, "registrationSuggestionParams");
        Fragment fragmentM24544a = C17759a.m57807F() ? BindPhoneWithSnsFreshFragment.INSTANCE.m24544a(snsProfile, str, registrationSuggestionParams) : BindPhoneWithSnsFragment.INSTANCE.m24525a(snsProfile, str, registrationSuggestionParams);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45490b, fragmentM24544a).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    public void finish() {
        if (this.f45489a.isTaskRoot()) {
            m53505q("aliexpress://home");
        }
        this.f45489a.finish();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: g */
    public void mo53489g(String str, String str2, String str3, String str4, String analyticsPage) {
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Fragment fragmentM24292a = C17759a.m57807F() ? LoginByPhoneAgainFreshFragment.INSTANCE.m24292a(str, str2, str3, str4, analyticsPage) : LoginByPhoneAgainFragment.INSTANCE.m24269a(str, str2, str3, str4, analyticsPage);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10025q(this.f45490b, fragmentM24292a, "loginByPhoneAgain").m10022g("loginByPhoneAgain").mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: h */
    public void mo53490h(RegistrationParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Fragment fragmentM25678a = C17759a.m57807F() ? RegistrationSuggestionFreshFragment.INSTANCE.m25678a(params) : RegistrationSuggestionFragment.INSTANCE.m25657a(params);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC2075o0 abstractC2075o0M10024p = AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45490b, fragmentM25678a);
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M10024p, "replace(...)");
        if (!(m53503b() instanceof LoginByPhoneConfirmFragment)) {
            abstractC2075o0M10024p.m10022g(fragmentM25678a.getClass().getCanonicalName());
        }
        abstractC2075o0M10024p.mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: i */
    public void mo53491i(Credential.Phone phone, String str, LoginMethod.Social social, String str2, String str3, List list) {
        Fragment fragmentM24000a;
        this.f45489a.m9661l1().m9785n1("phone_confirm_code", 1);
        if (C17759a.m57807F()) {
            fragmentM24000a = MergeSocialFreshFragment.INSTANCE.m24112a(phone, str, social, str2, str3, list != null ? (AccountUiModel[]) list.toArray(new AccountUiModel[0]) : null);
        } else {
            fragmentM24000a = MergeSocialFragment.INSTANCE.m24000a(phone, str, social, str2, str3, list != null ? (AccountUiModel[]) list.toArray(new AccountUiModel[0]) : null);
        }
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45490b, fragmentM24000a).m10022g("merge").mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: j */
    public void mo53492j(Credential.Email email, boolean z11) {
        Intrinsics.checkNotNullParameter(email, "email");
        Fragment fragmentM23657a = C17759a.m57807F() ? LoginEnterPasswordFreshFragment.INSTANCE.m23657a(email, z11) : LoginEnterPasswordFragment.INSTANCE.m23628a(email, z11);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45490b, fragmentM23657a).m10022g(fragmentM23657a.getClass().getCanonicalName()).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: k */
    public void mo53493k(String restoreUrl) {
        Intrinsics.checkNotNullParameter(restoreUrl, "restoreUrl");
        m53505q(restoreUrl);
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: l */
    public void mo53494l() {
        AbstractC18945c.m60851b();
        this.f45491c.m53511c();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: m */
    public void mo53495m(String str, String str2, String str3, String analyticsPage) {
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Fragment fragmentM23818a = C17759a.m57807F() ? LoginByEmailAgainFreshFragment.INSTANCE.m23818a(str, str2, str3, analyticsPage) : LoginByEmailAgainFragment.INSTANCE.m23789a(str, str2, str3, analyticsPage);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10025q(this.f45490b, fragmentM23818a, "loginByEmailAgain").m10022g("loginByEmailAgain").mo9920i();
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: o */
    public void mo15266o(String requestKey, String flowSessionId, String credential) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(credential, "credential");
        this.f45489a.finish();
    }

    /* renamed from: q */
    public final void m53505q(String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowMenu", false);
        Nav.m30740h(this.f45489a).m30755I(bundle).m30750D(str);
    }

    /* renamed from: r */
    public void m53506r() {
        WarningBottomSheetFragment.INSTANCE.m23499a().mo75d5(this.f45489a.m9661l1(), "warningDialog");
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: t */
    public void mo53496t(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        List listM9705F0 = this.f45489a.m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        Fragment fragment = (Fragment) CollectionsKt.last(listM9705F0);
        Intrinsics.checkNotNull(fragment);
        AbstractC2094x.m10117b(fragment, "PASSWORD_RECOVERY_REQUEST", AbstractC1586d.m7068b(TuplesKt.m57998to("EMAIL_FROM_PASSWORD_RECOVERY", email)));
        this.f45489a.m9661l1().m9772i1();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: v */
    public void mo53497v() {
        DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066kM23494a = C17759a.m57807F() ? NeedJvRegistrationBottomSheetFreshFragment.INSTANCE.m23494a() : NeedJvRegistrationBottomSheetFragment.INSTANCE.m23487a();
        dialogInterfaceOnCancelListenerC2066kM23494a.mo75d5(this.f45489a.m9661l1(), dialogInterfaceOnCancelListenerC2066kM23494a.getClass().getCanonicalName());
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: w */
    public void mo53498w(ConfirmCodeParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Fragment fragmentM24738a = C17759a.m57807F() ? LoginByPhoneConfirmFreshFragment.INSTANCE.m24738a(params) : LoginByPhoneConfirmFragment.INSTANCE.m24708a(params);
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10024p(this.f45490b, fragmentM24738a).m10022g("phone_confirm_code").mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: x */
    public void mo53499x() {
        C6324l1.INSTANCE.m24912a().mo75d5(this.f45489a.m9661l1(), "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneDetailBottomSheet");
    }

    @Override // p040bl.InterfaceC3414c
    /* renamed from: y */
    public void mo15267y(String phone, VerificationResendCodeData data) {
        List<VerificationChannel> listListOf;
        Fragment fragmentM26107a;
        List<VerificationChannel> listListOf2;
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f45489a.m9661l1().m9785n1("confirm_code", 1);
        if (C17759a.m57807F()) {
            ConfirmCodeFreshFragment.Companion c6872a = ConfirmCodeFreshFragment.INSTANCE;
            VerificationChannel channel = data.getChannel();
            if (channel == null) {
                channel = VerificationChannel.CALL;
            }
            VerificationChannel verificationChannel = channel;
            ResendCodeData resendCodeData = data.getResendCodeData();
            if (resendCodeData == null || (listListOf2 = resendCodeData.getResendChannels()) == null) {
                listListOf2 = CollectionsKt.listOf(VerificationChannel.SMS);
            }
            List<VerificationChannel> list = listListOf2;
            Integer codeLength = data.getCodeLength();
            fragmentM26107a = c6872a.m26382a(new ConfirmCodeFreshConfig(new ConfirmCodeFreshViewModel.ViewModelConfig(phone, verificationChannel, list, "", 0, codeLength != null ? codeLength.intValue() : 6, 16, null), new LoginConfirmCodeViewModelFactory()), this);
        } else {
            ConfirmCodeFragment.Companion c6782a = ConfirmCodeFragment.INSTANCE;
            VerificationChannel channel2 = data.getChannel();
            if (channel2 == null) {
                channel2 = VerificationChannel.CALL;
            }
            ResendCodeData resendCodeData2 = data.getResendCodeData();
            if (resendCodeData2 == null || (listListOf = resendCodeData2.getResendChannels()) == null) {
                listListOf = CollectionsKt.listOf(VerificationChannel.SMS);
            }
            Integer codeLength2 = data.getCodeLength();
            fragmentM26107a = c6782a.m26107a(new ConfirmCodeConfig(null, new BaseConfirmCodeViewModel.ViewModelConfig(phone, channel2, listListOf, "", 0, codeLength2 != null ? codeLength2.intValue() : 6, 16, null), new PasswordRecoveryConfirmCodeViewModelFactory(), null, PasswordRecoveryAnalyticsImpl.f21580a, 9, null), this);
        }
        AbstractC2075o0 abstractC2075o0M9794r = this.f45489a.m9661l1().m9794r();
        Intrinsics.checkNotNullExpressionValue(abstractC2075o0M9794r, "beginTransaction(...)");
        AbstractC22250b.m70891a(abstractC2075o0M9794r).m10022g("confirm_code").m10024p(this.f45490b, fragmentM26107a).mo9920i();
    }

    @Override // p301ik.InterfaceC15406a
    /* renamed from: z */
    public void mo53500z(String restoreUrl) {
        Intrinsics.checkNotNullParameter(restoreUrl, "restoreUrl");
        (C17759a.m57807F() ? BlockedLoginBottomSheetFreshFragment.INSTANCE.m23404a(restoreUrl) : BlockedLoginBottomSheetFragment.INSTANCE.m23394a(restoreUrl)).mo75d5(this.f45489a.m9661l1(), "confirmRestoreAccess");
    }
}
