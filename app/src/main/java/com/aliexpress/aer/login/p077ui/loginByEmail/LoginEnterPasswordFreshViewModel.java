package com.aliexpress.aer.login.p077ui.loginByEmail;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public final class LoginEnterPasswordFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final ProcessUseCase f20037d;

    /* renamed from: e */
    public final InterfaceC5703r f20038e;

    /* renamed from: f */
    public final LoginByEmailUseCase f20039f;

    /* renamed from: g */
    public final C5786a f20040g;

    /* renamed from: h */
    public final InterfaceC5877a f20041h;

    /* renamed from: i */
    public final InterfaceC18369w0 f20042i;

    /* renamed from: j */
    public final InterfaceC18308h1 f20043j;

    /* renamed from: k */
    public String f20044k;

    /* renamed from: l */
    public String f20045l;

    /* renamed from: m */
    public boolean f20046m;

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshViewModel$a */
    public interface InterfaceC5877a {
        /* renamed from: a */
        void mo23687a();

        /* renamed from: b */
        void mo23688b(Boolean bool, String str);

        /* renamed from: c */
        void mo23689c(Boolean bool);

        /* renamed from: d */
        void mo23690d(Boolean bool);
    }

    public LoginEnterPasswordFreshViewModel(ProcessUseCase processUseCase, InterfaceC5703r layoutRepository, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, InterfaceC5877a analytics) {
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20037d = processUseCase;
        this.f20038e = layoutRepository;
        this.f20039f = loginByEmailUseCase;
        this.f20040g = saveLocalUserDataUseCase;
        this.f20041h = analytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new LoginEnterPasswordUiState(null, false, false, null, null, null, null, 127, null));
        this.f20042i = interfaceC18369w0M58842a;
        this.f20043j = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f20044k = "";
        this.f20045l = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r13 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23670c0(java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel.m23670c0(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d0 */
    public static final Unit m23671d0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: e0 */
    public static final Unit m23672e0(LoginByEmailUseCase.AbstractC5713a abstractC5713a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LoginByEmailUseCase.AbstractC5713a.c cVar = (LoginByEmailUseCase.AbstractC5713a.c) abstractC5713a;
        it.mo15267y(cVar.m23049b(), cVar.m23048a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f0 */
    public final void m23673f0(Function1 function1) {
        InterfaceC18369w0 interfaceC18369w0 = this.f20042i;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function12 = function1;
            if (interfaceC18369w0.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, null, false, false, null, null, null, function12, 63, null))) {
                return;
            } else {
                function1 = function12;
            }
        }
    }

    /* renamed from: g0 */
    private final void m23674g0(String str, LoginByEmailUseCase.AbstractC5713a.b bVar) {
        this.f20040g.m23332a(bVar.m23047b(), str);
        m23673f0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.d1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFreshViewModel.m23675h0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: h0 */
    public static final Unit m23675h0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: j0 */
    private final void m23676j0() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20042i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, LoginEnterPasswordUiState.ScreenState.LOADING, false, false, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, null)));
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordFreshViewModel$loadLayout$2(this, null), 3, null);
    }

    /* renamed from: m0 */
    public static final Unit m23677m0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53496t(str);
        return Unit.INSTANCE;
    }

    /* renamed from: q0 */
    private final void m23678q0(LoginByEmailUseCase.AbstractC5713a abstractC5713a) {
        if (abstractC5713a instanceof LoginByEmailUseCase.AbstractC5713a.b) {
            InterfaceC5877a interfaceC5877a = this.f20041h;
            Boolean bool = Boolean.TRUE;
            interfaceC5877a.mo23690d(bool);
            this.f20041h.mo23689c(bool);
            return;
        }
        if (!(abstractC5713a instanceof LoginByEmailUseCase.AbstractC5713a.a)) {
            if (!(abstractC5713a instanceof LoginByEmailUseCase.AbstractC5713a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f20041h.mo23690d(Boolean.TRUE);
            return;
        }
        LoginByEmailUseCase.AbstractC5713a.a aVar = (LoginByEmailUseCase.AbstractC5713a.a) abstractC5713a;
        if ((aVar instanceof LoginByEmailUseCase.AbstractC5713a.a.c) || (aVar instanceof LoginByEmailUseCase.AbstractC5713a.a.e)) {
            this.f20041h.mo23690d(null);
            this.f20041h.mo23688b(null, aVar.mo23043a());
        } else {
            InterfaceC5877a interfaceC5877a2 = this.f20041h;
            Boolean bool2 = Boolean.TRUE;
            interfaceC5877a2.mo23690d(bool2);
            this.f20041h.mo23688b(bool2, aVar.mo23043a());
        }
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f20042i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, null, false, false, null, null, null, null, 47, null)));
    }

    /* renamed from: i0 */
    public final void m23679i0(String email, boolean z11) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.f20044k = email;
        this.f20046m = z11;
        m23676j0();
    }

    /* renamed from: k0 */
    public final void m23680k0() {
        Object value;
        if (!StringsKt.isBlank(this.f20045l)) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordFreshViewModel$onContinueButtonClick$2(this, null), 3, null);
            return;
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f20042i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, null, false, false, AbstractC3707a.a.f12635a, null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null)));
    }

    /* renamed from: l0 */
    public final void m23681l0(final String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        m23673f0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordFreshViewModel.m23677m0(email, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: n0 */
    public final void m23682n0() {
        this.f20041h.mo23687a();
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1(this, null), 3, null);
    }

    /* renamed from: o */
    public final void m23683o() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordFreshViewModel$onBackClick$1(this, null), 3, null);
    }

    /* renamed from: o0 */
    public final void m23684o0(String password) {
        Object value;
        Intrinsics.checkNotNullParameter(password, "password");
        this.f20045l = password;
        InterfaceC18369w0 interfaceC18369w0 = this.f20042i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, null, false, false, null, null, null, null, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null)));
    }

    /* renamed from: p0 */
    public final void m23685p0() {
        m23676j0();
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m23686s() {
        return this.f20043j;
    }
}
