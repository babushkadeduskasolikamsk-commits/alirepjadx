package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.C6454m;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginByEmailAgainViewModel extends BaseLoginByEmailViewModel {

    /* renamed from: p */
    public final InterfaceC5703r f20114p;

    /* renamed from: q */
    public final InterfaceC5897a f20115q;

    /* renamed from: r */
    public final InterfaceC5920l0 f20116r;

    /* renamed from: s */
    public final C6454m f20117s;

    /* renamed from: t */
    public String f20118t;

    /* renamed from: u */
    public String f20119u;

    /* renamed from: v */
    public final ProcessStateRequestBody.ProcessType f20120v;

    /* renamed from: w */
    public String f20121w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailAgainViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, InterfaceC5703r layoutRepository, InterfaceC5897a analytics) {
        super(processUseCase, loginByEmailUseCase, saveLocalUserDataUseCase, analytics, "Relogin", null, 32, null);
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20114p = layoutRepository;
        this.f20115q = analytics;
        this.f20116r = new LoginByEmailAgainViewModel$viewProxy$1(this);
        this.f20117s = new C6454m(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginByEmailAgainViewModel.m23846R0(this.f20155a);
            }
        });
        this.f20118t = "";
        this.f20119u = "";
        this.f20120v = ProcessStateRequestBody.ProcessType.RELOGIN_BY_EMAIL;
        this.f20121w = "";
    }

    /* renamed from: H0 */
    private final void m23843H0() {
        mo19562h().mo23785c0(InterfaceC5920l0.a.b.f20151a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginByEmailAgainViewModel$loadLayout$1(this, null), 3, null);
    }

    /* renamed from: J0 */
    public static final Unit m23844J0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53479A();
        return Unit.INSTANCE;
    }

    /* renamed from: M0 */
    public static final Unit m23845M0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53482D();
        return Unit.INSTANCE;
    }

    /* renamed from: R0 */
    public static final Unit m23846R0(LoginByEmailAgainViewModel loginByEmailAgainViewModel) {
        loginByEmailAgainViewModel.f20115q.mo23872h(loginByEmailAgainViewModel.m23541h0());
        return Unit.INSTANCE;
    }

    /* renamed from: E0 */
    public final String m23848E0() {
        return this.f20121w;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public InterfaceC5920l0 mo19562h() {
        return this.f20116r;
    }

    /* renamed from: G0 */
    public final void m23850G0(String email, String str, String str2) {
        Intrinsics.checkNotNullParameter(email, "email");
        m23858S0(email);
        if (str == null) {
            str = "";
        }
        this.f20121w = str;
        mo19562h().mo23786f(str2);
        m23843H0();
    }

    /* renamed from: I0 */
    public final void m23851I0() {
        this.f20115q.mo23869a();
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainViewModel.m23844J0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: K0 */
    public final void m23852K0() {
        this.f20115q.mo23873u(m23541h0());
        m23552x0(mo23542i0());
    }

    /* renamed from: L0 */
    public final void m23853L0(LoginFlow flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.f20115q.mo23425C(m23541h0(), flow);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainViewModel.m23845M0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: N0 */
    public final void m23854N0() {
        this.f20115q.mo23871N(m23541h0());
        if (m23553y0()) {
            m23540g0();
        }
    }

    /* renamed from: O0 */
    public final void m23855O0(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.f20117s.m25206a(false);
        m23551w0();
        m23860U0(password);
    }

    /* renamed from: P0 */
    public final void m23856P0() {
        this.f20117s.m25206a(true);
    }

    /* renamed from: Q0 */
    public final void m23857Q0() {
        m23843H0();
    }

    /* renamed from: S0 */
    public void m23858S0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20118t = str;
    }

    /* renamed from: T0 */
    public void m23859T0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f20119u = str;
    }

    /* renamed from: U0 */
    public final void m23860U0(String str) {
        m23859T0(str);
        if (mo19562h().mo23562J() != null) {
            m23553y0();
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: i0 */
    public String mo23542i0() {
        return this.f20118t;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: j0 */
    public String mo23543j0() {
        return this.f20119u;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel
    /* renamed from: k0 */
    public ProcessStateRequestBody.ProcessType mo23544k0() {
        return this.f20120v;
    }
}
