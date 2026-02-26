package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.C6454m;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginByEmailAgainFreshViewModel extends BaseLoginByEmailFreshViewModel {

    /* renamed from: l */
    public final InterfaceC5703r f20107l;

    /* renamed from: m */
    public final InterfaceC5897a f20108m;

    /* renamed from: n */
    public String f20109n;

    /* renamed from: o */
    public String f20110o;

    /* renamed from: p */
    public final ProcessStateRequestBody.ProcessType f20111p;

    /* renamed from: q */
    public String f20112q;

    /* renamed from: r */
    public final C6454m f20113r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailAgainFreshViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, InterfaceC5703r layoutRepository, InterfaceC5897a analytics) {
        super(processUseCase, loginByEmailUseCase, saveLocalUserDataUseCase, analytics, "Relogin", null, 32, null);
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20107l = layoutRepository;
        this.f20108m = analytics;
        this.f20109n = "";
        this.f20110o = "";
        this.f20111p = ProcessStateRequestBody.ProcessType.RELOGIN_BY_EMAIL;
        this.f20112q = "";
        this.f20113r = new C6454m(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainFreshViewModel.m23820C0(this.f20141a);
            }
        });
    }

    /* renamed from: C0 */
    public static final Unit m23820C0(LoginByEmailAgainFreshViewModel loginByEmailAgainFreshViewModel) {
        loginByEmailAgainFreshViewModel.f20108m.mo23872h(loginByEmailAgainFreshViewModel.m23519X());
        return Unit.INSTANCE;
    }

    /* renamed from: s0 */
    private final void m23827s0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, LoginByEmailUiState.ScreenState.LOADING, false, false, null, null, null, null, null, null, 510, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByEmailAgainFreshViewModel$loadLayout$2(this, null), 3, null);
    }

    /* renamed from: u0 */
    public static final Unit m23828u0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53479A();
        return Unit.INSTANCE;
    }

    /* renamed from: x0 */
    public static final Unit m23829x0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: A0 */
    public final void m23830A0() {
        this.f20113r.m25206a(true);
    }

    /* renamed from: B0 */
    public final void m23831B0() {
        m23827s0();
    }

    /* renamed from: E0 */
    public void m23832E0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20109n = str;
    }

    /* renamed from: F0 */
    public void m23833F0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20110o = str;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: Y */
    public String mo23520Y() {
        return this.f20109n;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: Z */
    public String mo23521Z() {
        return this.f20110o;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel
    /* renamed from: a0 */
    public ProcessStateRequestBody.ProcessType mo23522a0() {
        return this.f20111p;
    }

    /* renamed from: r0 */
    public final void m23834r0(String email, String str) {
        Intrinsics.checkNotNullParameter(email, "email");
        m23832E0(email);
        if (str == null) {
            str = "";
        }
        this.f20112q = str;
        m23827s0();
    }

    /* renamed from: t0 */
    public final void m23835t0() {
        this.f20108m.mo23869a();
        m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFreshViewModel.m23828u0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: v0 */
    public final void m23836v0() {
        this.f20108m.mo23873u(m23519X());
        m23527k0(mo23520Y());
    }

    /* renamed from: w0 */
    public final void m23837w0() {
        this.f20108m.mo23425C(m23519X(), LoginFlow.Email.f19316b);
        m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainFreshViewModel.m23829x0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: y0 */
    public final void m23838y0() {
        Object value;
        this.f20108m.mo23871N(m23519X());
        if (!StringsKt.isBlank(mo23521Z())) {
            m23517V();
            return;
        }
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, AbstractC3707a.a.f12635a, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null)));
    }

    /* renamed from: z0 */
    public final void m23839z0(String password) {
        Object value;
        Intrinsics.checkNotNullParameter(password, "password");
        m23833F0(password);
        InterfaceC18369w0 interfaceC18369w0M23525d0 = m23525d0();
        do {
            value = interfaceC18369w0M23525d0.getValue();
        } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED, null)));
        this.f20113r.m25206a(false);
    }
}
