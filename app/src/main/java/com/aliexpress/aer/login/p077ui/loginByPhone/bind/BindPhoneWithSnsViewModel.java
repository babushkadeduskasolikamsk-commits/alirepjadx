package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import androidx.view.AbstractC2167p0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import fk.C14505a;
import fk.C14506b;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public final class BindPhoneWithSnsViewModel extends AbstractC17521a implements InterfaceC6767n {

    /* renamed from: i */
    public final /* synthetic */ BindPhoneWithRegistrationDelegateImpl f20642i;

    /* renamed from: j */
    public final InterfaceC5688j0 f20643j;

    /* renamed from: k */
    public final C5723a f20644k;

    /* renamed from: l */
    public final BindPhoneUseCase f20645l;

    /* renamed from: m */
    public final InterfaceC6175a1 f20646m;

    /* renamed from: n */
    public final String f20647n;

    /* renamed from: o */
    public SnsProfile f20648o;

    /* renamed from: p */
    public LoginMethod.Social f20649p;

    /* renamed from: q */
    public String f20650q;

    /* renamed from: r */
    public RegistrationParams f20651r;

    /* renamed from: s */
    public final InterfaceC6184c2 f20652s;

    /* renamed from: t */
    public final List f20653t;

    public BindPhoneWithSnsViewModel(InterfaceC5688j0 socialLocalRepository, C5723a bindPhoneUseCaseLegacy, BindPhoneUseCase bindPhoneUseCase, InterfaceC6175a1 analytics) {
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(bindPhoneUseCaseLegacy, "bindPhoneUseCaseLegacy");
        Intrinsics.checkNotNullParameter(bindPhoneUseCase, "bindPhoneUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20642i = new BindPhoneWithRegistrationDelegateImpl(bindPhoneUseCaseLegacy, bindPhoneUseCase, analytics);
        this.f20643j = socialLocalRepository;
        this.f20644k = bindPhoneUseCaseLegacy;
        this.f20645l = bindPhoneUseCase;
        this.f20646m = analytics;
        this.f20647n = "Page_LinkAccounts";
        this.f20652s = new BindPhoneWithSnsViewModel$viewProxy$1(this);
        this.f20653t = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_byEmailBindPhone_title", "bx_moduleLogin_bySnsBindPhone_subTitle", "bx_moduleLogin_bySnsBindPhone_loginButton", "bx_moduleLogin_byEmailBindPhone_skipButton", "bx_moduleLogin_errorNetwork"});
        m24585j0();
    }

    /* renamed from: j0 */
    private final void m24585j0() {
        mo19562h().mo24522R0(InterfaceC6184c2.a.b.f20676a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindPhoneWithSnsViewModel$loadTranslations$1(this, null), 3, null);
    }

    /* renamed from: k0 */
    private final void m24586k0(final RegistrationParams registrationParams) {
        if (registrationParams != null) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.f2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BindPhoneWithSnsViewModel.m24587l0(registrationParams, (InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m24587l0(RegistrationParams registrationParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53490h(registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: m0 */
    public static final Unit m24588m0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: o0 */
    public static final Unit m24589o0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20646m.mo24629l("", method, null, "Account blocked");
        mo19562h().setLoading(false);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.d2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel.m24588m0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(C14505a c14505a, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // p334ji.AbstractC17521a, ck.AbstractC3706a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        m24590g0();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.e2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel.m24589o0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        mo19562h().setLoading(true);
    }

    /* renamed from: g0 */
    public void m24590g0() {
        this.f20642i.m24487e();
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6184c2 mo19562h() {
        return this.f20652s;
    }

    /* renamed from: i0 */
    public final void m24592i0(SnsProfile snsProfile, String str, RegistrationParams registrationParams) {
        String partnerName;
        this.f20648o = snsProfile;
        this.f20650q = str;
        this.f20651r = registrationParams;
        this.f20649p = (snsProfile == null || (partnerName = snsProfile.getPartnerName()) == null || partnerName.length() <= 0) ? null : AbstractC5773e.m23272c(snsProfile.getPartnerName());
        m24597s0();
        LoginMethod.Social social = this.f20649p;
        if (social != null) {
            mo19562h().mo24524e1().invoke(social);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20646m.mo24629l("", method, null, "User cancelled sns flow");
        mo19562h().setLoading(false);
    }

    /* renamed from: n0 */
    public final void m24593n0() {
        this.f20646m.mo24615q(this.f20647n);
        LoginMethod.Social social = this.f20649p;
        if (social != null) {
            mo19562h().setLoading(true);
            mo19562h().mo23992K0().invoke(social, null, Boolean.FALSE);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        LoginErrorInfo loginErrorInfoM51050a;
        LoginErrorInfo loginErrorInfoM51050a2;
        Intrinsics.checkNotNullParameter(method, "method");
        String str = null;
        this.f20646m.mo24612J(this.f20647n, (c14505a == null || (loginErrorInfoM51050a2 = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a2.err_msg);
        InterfaceC6175a1 interfaceC6175a1 = this.f20646m;
        Boolean boolM51051b = c14505a != null ? c14505a.m51051b() : null;
        if (c14505a != null && (loginErrorInfoM51050a = c14505a.m51050a()) != null) {
            str = loginErrorInfoM51050a.err_msg;
        }
        interfaceC6175a1.mo24629l("", method, boolM51051b, str);
        mo19562h().setLoading(false);
        mo19562h().mo23564j().invoke();
    }

    /* renamed from: p0 */
    public final void m24594p0() {
        m24585j0();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20646m.mo24614n(this.f20647n);
        this.f20643j.mo22944a(method);
        m24596r0(mo19562h(), this.f20650q);
    }

    /* renamed from: q0 */
    public final void m24595q0() {
        this.f20646m.mo24616r(this.f20647n);
        m24586k0(this.f20651r);
    }

    /* renamed from: r0 */
    public void m24596r0(InterfaceC6263z0 view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f20642i.m24488f(view, str);
    }

    /* renamed from: s0 */
    public final void m24597s0() {
        LoginMethod.Social social = this.f20649p;
        if (social != null) {
            this.f20646m.mo24618A(AbstractC5773e.m23273d(social));
        }
        this.f20646m.mo23383i(this.f20647n, "LinkAccounts_With_Sns_Exposure");
    }
}
