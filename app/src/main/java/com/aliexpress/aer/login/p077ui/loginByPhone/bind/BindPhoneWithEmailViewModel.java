package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.C6454m;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p394ll.AbstractC18950h;

/* loaded from: classes4.dex */
public final class BindPhoneWithEmailViewModel extends BaseLoginByEmailViewModel {

    /* renamed from: z */
    public static final C6157a f20570z = new C6157a(null);

    /* renamed from: p */
    public final /* synthetic */ BindPhoneWithRegistrationDelegateImpl f20571p;

    /* renamed from: q */
    public final C5786a f20572q;

    /* renamed from: r */
    public final InterfaceC6181c f20573r;

    /* renamed from: s */
    public String f20574s;

    /* renamed from: t */
    public final C6454m f20575t;

    /* renamed from: u */
    public RegistrationParams f20576u;

    /* renamed from: v */
    public final InterfaceC6222m0 f20577v;

    /* renamed from: w */
    public String f20578w;

    /* renamed from: x */
    public String f20579x;

    /* renamed from: y */
    public final List f20580y;

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailViewModel$a */
    public static final class C6157a {
        public /* synthetic */ C6157a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C6157a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithEmailViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5723a bindPhoneUseCaseLegacy, BindPhoneUseCase bindPhoneUseCase, C5786a saveLocalUserDataUseCase, InterfaceC6181c analytics) {
        super(processUseCase, loginByEmailUseCase, saveLocalUserDataUseCase, analytics, "Page_LinkAccounts", "LinkAccounts_With_Email_Exposure");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(bindPhoneUseCaseLegacy, "bindPhoneUseCaseLegacy");
        Intrinsics.checkNotNullParameter(bindPhoneUseCase, "bindPhoneUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20571p = new BindPhoneWithRegistrationDelegateImpl(bindPhoneUseCaseLegacy, bindPhoneUseCase, analytics);
        this.f20572q = saveLocalUserDataUseCase;
        this.f20573r = analytics;
        this.f20575t = new C6454m(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailViewModel.m24451P0(this.f20717a);
            }
        });
        this.f20577v = new BindPhoneWithEmailViewModel$viewProxy$1(this);
        this.f20578w = "";
        this.f20579x = "";
        this.f20580y = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_byEmailBindPhone_title", "bx_moduleLogin_byEmailBindPhone_subTitle", "bx_moduleLogin_byEmailBindPhone_emailHint", "bx_moduleLogin_byEmail_passwordHint", "bx_moduleLogin_byEmailBindPhone_bindButton", "bx_moduleLogin_byEmail_forgotPassword", "bx_moduleLogin_byEmailBindPhone_skipButton", "bx_moduleLogin_byEmail_errorPasswordIsBlank", "bx_moduleLogin_byEmail_errorPasswordIsWrong", "bx_moduleLogin_errorNetwork"});
        m24449G0();
    }

    /* renamed from: G0 */
    private final void m24449G0() {
        mo19562h().mo24392X0(InterfaceC6222m0.a.b.f20713a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindPhoneWithEmailViewModel$loadTranslations$1(this, null), 3, null);
    }

    /* renamed from: I0 */
    public static final Unit m24450I0(RegistrationParams registrationParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53490h(registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: P0 */
    public static final Unit m24451P0(BindPhoneWithEmailViewModel bindPhoneWithEmailViewModel) {
        bindPhoneWithEmailViewModel.f20573r.mo23872h(bindPhoneWithEmailViewModel.m23541h0());
        return Unit.INSTANCE;
    }

    /* renamed from: T0 */
    private final void m24452T0(String str) {
        m24466S0(str);
        if (mo19562h().mo23562J() != null) {
            m23553y0();
        }
    }

    /* renamed from: C0 */
    public void m24454C0() {
        this.f20571p.m24487e();
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public InterfaceC6222m0 mo19562h() {
        return this.f20577v;
    }

    /* renamed from: F0 */
    public final void m24456F0(String str, SuggestedAccount suggestedAccount, RegistrationParams registrationParams) {
        String email;
        this.f20574s = str;
        this.f20576u = registrationParams;
        if (suggestedAccount == null || (email = suggestedAccount.getEmail()) == null) {
            return;
        }
        m24465R0(email);
        mo19562h().getDisplayEmail().invoke(AbstractC18950h.m60859a(email, 2));
    }

    /* renamed from: H0 */
    public final void m24457H0(final RegistrationParams registrationParams) {
        if (registrationParams != null) {
            mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BindPhoneWithEmailViewModel.m24450I0(registrationParams, (InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: J0 */
    public final void m24458J0() {
        this.f20573r.mo24615q(m23541h0());
        if (m23553y0()) {
            m23540g0();
        }
    }

    /* renamed from: K0 */
    public final void m24459K0() {
        this.f20573r.mo23873u(m23541h0());
        m23552x0(mo23542i0());
    }

    /* renamed from: L0 */
    public final void m24460L0(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.f20575t.m25206a(false);
        m23551w0();
        m24452T0(password);
    }

    /* renamed from: M0 */
    public final void m24461M0() {
        this.f20575t.m25206a(true);
    }

    /* renamed from: N0 */
    public final void m24462N0() {
        m24449G0();
    }

    /* renamed from: O0 */
    public final void m24463O0() {
        this.f20573r.mo24616r(m23541h0());
        m24457H0(this.f20576u);
    }

    @Override // p334ji.AbstractC17521a, ck.AbstractC3706a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        m24454C0();
    }

    /* renamed from: Q0 */
    public void m24464Q0(InterfaceC6263z0 view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f20571p.m24489g(view, str);
    }

    /* renamed from: R0 */
    public void m24465R0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20578w = str;
    }

    /* renamed from: S0 */
    public void m24466S0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20579x = str;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: i0 */
    public String mo23542i0() {
        return this.f20578w;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: j0 */
    public String mo23543j0() {
        return this.f20579x;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: m0 */
    public C5786a mo23546m0() {
        return this.f20572q;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: n0 */
    public Object mo23547n0(String str, LoginByEmailUseCase.AbstractC5713a.b bVar, Continuation continuation) {
        this.f20573r.mo24614n(m23541h0());
        mo19562h().mo23565k0().invoke(bVar.m23046a(), mo23546m0().m23332a(bVar.m23047b(), str));
        m24464Q0(mo19562h(), this.f20574s);
        return Unit.INSTANCE;
    }
}
