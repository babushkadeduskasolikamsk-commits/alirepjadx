package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.models.SnsProfile;
import com.aliexpress.aer.login.data.repositories.InterfaceC5688j0;
import com.aliexpress.aer.login.domain.C5723a;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.BindPhoneWithSnsUiState;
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
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class BindPhoneWithSnsFreshViewModel extends AbstractC2165o0 implements InterfaceC6767n {

    /* renamed from: d */
    public final InterfaceC5688j0 f20619d;

    /* renamed from: e */
    public final C5723a f20620e;

    /* renamed from: f */
    public final InterfaceC6175a1 f20621f;

    /* renamed from: g */
    public final InterfaceC18369w0 f20622g;

    /* renamed from: h */
    public final InterfaceC18308h1 f20623h;

    /* renamed from: i */
    public final String f20624i;

    /* renamed from: j */
    public SnsProfile f20625j;

    /* renamed from: k */
    public LoginMethod.Social f20626k;

    /* renamed from: l */
    public String f20627l;

    /* renamed from: m */
    public RegistrationParams f20628m;

    /* renamed from: n */
    public final List f20629n;

    public BindPhoneWithSnsFreshViewModel(InterfaceC5688j0 socialLocalRepository, C5723a bindPhoneUseCaseLegacy, InterfaceC6175a1 analytics) {
        Intrinsics.checkNotNullParameter(socialLocalRepository, "socialLocalRepository");
        Intrinsics.checkNotNullParameter(bindPhoneUseCaseLegacy, "bindPhoneUseCaseLegacy");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20619d = socialLocalRepository;
        this.f20620e = bindPhoneUseCaseLegacy;
        this.f20621f = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new BindPhoneWithSnsUiState(null, false, null, null, null, null, null, 127, null));
        this.f20622g = interfaceC18369w0M58842a;
        this.f20623h = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f20624i = "Page_LinkAccounts";
        this.f20629n = CollectionsKt.listOf((Object[]) new String[]{"bx_moduleLogin_byEmailBindPhone_title", "bx_moduleLogin_bySnsBindPhone_subTitle", "bx_moduleLogin_bySnsBindPhone_loginButton", "bx_moduleLogin_byEmailBindPhone_skipButton", "bx_moduleLogin_errorNetwork"});
        m24556c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public final void m24555a0(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, false, null, null, null, null, function12, 63, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: c0 */
    private final void m24556c0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, BindPhoneWithSnsUiState.ScreenState.LOADING, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindPhoneWithSnsFreshViewModel$loadTranslations$2(this, null), 3, null);
    }

    /* renamed from: d0 */
    private final void m24557d0(final RegistrationParams registrationParams) {
        if (registrationParams != null) {
            m24555a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.x1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BindPhoneWithSnsFreshViewModel.m24558e0(registrationParams, (InterfaceC15406a) obj);
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m24558e0(RegistrationParams registrationParams, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53490h(registrationParams);
        return Unit.INSTANCE;
    }

    /* renamed from: f0 */
    public static final Unit m24559f0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53500z(str);
        return Unit.INSTANCE;
    }

    /* renamed from: h0 */
    public static final Unit m24560h0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: k0 */
    private final void m24561k0() {
        LoginMethod.Social social = this.f20626k;
        if (social != null) {
            this.f20621f.mo24618A(AbstractC5773e.m23273d(social));
        }
        this.f20621f.mo23383i(this.f20624i, "LinkAccounts_With_Sns_Exposure");
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: D */
    public void mo24029D(final String restoreLink, LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(restoreLink, "restoreLink");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20621f.mo24629l("", method, null, "Account blocked");
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
        m24555a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsFreshViewModel.m24559f0(restoreLink, (InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: F */
    public void mo24030F(C14505a c14505a, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: a */
    public void mo24037a() {
        m24555a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.w1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsFreshViewModel.m24560h0((InterfaceC15406a) obj);
            }
        });
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: b */
    public void mo24038b() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, true, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
    }

    /* renamed from: b0 */
    public final void m24562b0(SnsProfile snsProfile, String str, RegistrationParams registrationParams) {
        Object value;
        String partnerName;
        this.f20625j = snsProfile;
        this.f20627l = str;
        this.f20628m = registrationParams;
        this.f20626k = (snsProfile == null || (partnerName = snsProfile.getPartnerName()) == null || partnerName.length() <= 0) ? null : AbstractC5773e.m23272c(snsProfile.getPartnerName());
        m24561k0();
        LoginMethod.Social social = this.f20626k;
        if (social != null) {
            InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, false, social, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, null)));
        }
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, false, null, null, null, null, null, 39, null)));
    }

    /* renamed from: g0 */
    public final void m24563g0() {
        Object value;
        Object value2;
        this.f20621f.mo24615q(this.f20624i);
        LoginMethod.Social social = this.f20626k;
        if (social != null) {
            InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, true, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            InterfaceC18369w0 interfaceC18369w02 = this.f20622g;
            do {
                value2 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value2, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value2, null, false, null, new BindPhoneWithSnsUiState.C6171a(social, null, null, null), null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null)));
        }
    }

    /* renamed from: i0 */
    public final void m24564i0() {
        m24556c0();
    }

    /* renamed from: j0 */
    public final void m24565j0() {
        this.f20621f.mo24616r(this.f20624i);
        m24557d0(this.f20628m);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: n */
    public void mo24046n(LoginMethod.Social method) {
        Object value;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20621f.mo24629l("", method, null, "User cancelled sns flow");
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: p */
    public void mo24050p(C14505a c14505a, LoginMethod.Social method) {
        Object value;
        Object value2;
        LoginErrorInfo loginErrorInfoM51050a;
        LoginErrorInfo loginErrorInfoM51050a2;
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20621f.mo24612J(this.f20624i, (c14505a == null || (loginErrorInfoM51050a2 = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a2.err_msg);
        this.f20621f.mo24629l("", method, c14505a != null ? c14505a.m51051b() : null, (c14505a == null || (loginErrorInfoM51050a = c14505a.m51050a()) == null) ? null : loginErrorInfoM51050a.err_msg);
        InterfaceC18369w0 interfaceC18369w0 = this.f20622g;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value, null, false, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
        InterfaceC18369w0 interfaceC18369w02 = this.f20622g;
        do {
            value2 = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value2, BindPhoneWithSnsUiState.m24568b((BindPhoneWithSnsUiState) value2, null, false, null, null, new BindPhoneWithSnsUiState.AbstractC6172b.a(null), null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, null)));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6767n
    /* renamed from: q */
    public void mo24051q(C14506b c14506b, LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f20621f.mo24614n(this.f20624i);
        this.f20619d.mo22944a(method);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BindPhoneWithSnsFreshViewModel$onLoginBySocialSuccess$1(this, null), 3, null);
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m24566s() {
        return this.f20623h;
    }
}
