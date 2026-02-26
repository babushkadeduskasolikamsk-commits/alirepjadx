package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SuggestedAccount;
import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.C6454m;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class BindPhoneWithEmailFreshViewModel extends BaseLoginByEmailFreshViewModel {

    /* renamed from: l */
    public final BindPhoneUseCase f20561l;

    /* renamed from: m */
    public final C5786a f20562m;

    /* renamed from: n */
    public final InterfaceC6181c f20563n;

    /* renamed from: o */
    public String f20564o;

    /* renamed from: p */
    public String f20565p;

    /* renamed from: q */
    public String f20566q;

    /* renamed from: r */
    public final C6454m f20567r;

    /* renamed from: s */
    public RegistrationParams f20568s;

    /* renamed from: t */
    public final List f20569t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithEmailFreshViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, BindPhoneUseCase bindPhoneUseCase, C5786a saveLocalUserDataUseCase, InterfaceC6181c analytics) {
        super(processUseCase, loginByEmailUseCase, saveLocalUserDataUseCase, analytics, "Page_LinkAccounts", "LinkAccounts_With_Email_Exposure");
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(bindPhoneUseCase, "bindPhoneUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20561l = bindPhoneUseCase;
        this.f20562m = saveLocalUserDataUseCase;
        this.f20563n = analytics;
        this.f20564o = "";
        this.f20565p = "";
        this.f20567r = new C6454m(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindPhoneWithEmailFreshViewModel.m24425E0(this.f20700a);
            }
        });
        this.f20569t = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_byEmailBindPhone_title", "bx_moduleLogin_byEmailBindPhone_subTitle", "bx_moduleLogin_byEmailBindPhone_emailHint", "bx_moduleLogin_byEmail_passwordHint", "bx_moduleLogin_byEmailBindPhone_bindButton", "bx_moduleLogin_byEmail_forgotPassword", "bx_moduleLogin_byEmailBindPhone_skipButton", "bx_moduleLogin_byEmail_errorPasswordIsBlank", "bx_moduleLogin_byEmail_errorPasswordIsWrong", "bx_moduleLogin_errorNetwork"});
        m24434u0();
    }

    /* renamed from: E0 */
    public static final Unit m24425E0(BindPhoneWithEmailFreshViewModel bindPhoneWithEmailFreshViewModel) {
        bindPhoneWithEmailFreshViewModel.f20563n.mo23872h(bindPhoneWithEmailFreshViewModel.m23519X());
        return Unit.INSTANCE;
    }

    /* renamed from: u0 */
    private final void m24434u0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, LoginByEmailUiState.ScreenState.LOADING, false, false, null, null, null, null, null, null, 510, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindPhoneWithEmailFreshViewModel$loadTranslations$2(this, null), 3, null);
    }

    /* renamed from: v0 */
    private final void m24435v0(final RegistrationParams registrationParams) {
        if (registrationParams != null) {
            m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BindPhoneWithEmailFreshViewModel.m24436w0(registrationParams, (InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: w0 */
    public static final Unit m24436w0(RegistrationParams registrationParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53490h(registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: A0 */
    public final void m24437A0() {
        this.f20567r.m25206a(true);
    }

    /* renamed from: B0 */
    public final void m24438B0() {
        m24434u0();
    }

    /* renamed from: C0 */
    public final void m24439C0() {
        this.f20563n.mo24616r(m23519X());
        m24435v0(this.f20568s);
    }

    /* renamed from: F0 */
    public void m24440F0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20564o = str;
    }

    /* renamed from: G0 */
    public void m24441G0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20565p = str;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: Y */
    public String mo23520Y() {
        return this.f20564o;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: Z */
    public String mo23521Z() {
        return this.f20565p;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: c0 */
    public C5786a mo23524c0() {
        return this.f20562m;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: e0 */
    public Object mo23526e0(String str, LoginByEmailUseCase.AbstractC5713a.b bVar, Continuation continuation) {
        this.f20563n.mo24614n(m23519X());
        mo23524c0().m23332a(bVar.m23047b(), str);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindPhoneWithEmailFreshViewModel$handleSuccess$2(this, null), 3, null);
        return Unit.INSTANCE;
    }

    /* renamed from: t0 */
    public final void m24442t0(String str, SuggestedAccount suggestedAccount, RegistrationParams registrationParams) {
        String email;
        this.f20566q = str;
        this.f20568s = registrationParams;
        if (suggestedAccount == null || (email = suggestedAccount.getEmail()) == null) {
            return;
        }
        m24440F0(email);
    }

    /* renamed from: x0 */
    public final void m24443x0() {
        Object value;
        this.f20563n.mo24615q(m23519X());
        if (!StringsKt.isBlank(mo23521Z())) {
            m23517V();
            return;
        }
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, AbstractC3707a.a.f12635a, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null)));
    }

    /* renamed from: y0 */
    public final void m24444y0() {
        this.f20563n.mo23873u(m23519X());
        m23527k0(mo23520Y());
    }

    /* renamed from: z0 */
    public final void m24445z0(String password) {
        Object value;
        Intrinsics.checkNotNullParameter(password, "password");
        m24441G0(password);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null)));
        this.f20567r.m25206a(false);
    }
}
