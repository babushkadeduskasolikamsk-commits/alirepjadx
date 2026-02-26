package com.aliexpress.aer.login.p077ui.loginByEmail;

import androidx.view.AbstractC2167p0;
import cl.AbstractC3707a;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* loaded from: classes4.dex */
public final class LoginEnterPasswordViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final ProcessUseCase f20056i;

    /* renamed from: j */
    public final InterfaceC5703r f20057j;

    /* renamed from: k */
    public final LoginByEmailUseCase f20058k;

    /* renamed from: l */
    public final C5786a f20059l;

    /* renamed from: m */
    public final LoginEnterPasswordFreshViewModel.InterfaceC5877a f20060m;

    /* renamed from: n */
    public final InterfaceC5964g1 f20061n;

    /* renamed from: o */
    public String f20062o;

    /* renamed from: p */
    public String f20063p;

    /* renamed from: q */
    public boolean f20064q;

    public LoginEnterPasswordViewModel(ProcessUseCase processUseCase, InterfaceC5703r layoutRepository, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, LoginEnterPasswordFreshViewModel.InterfaceC5877a analytics) {
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(layoutRepository, "layoutRepository");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f20056i = processUseCase;
        this.f20057j = layoutRepository;
        this.f20058k = loginByEmailUseCase;
        this.f20059l = saveLocalUserDataUseCase;
        this.f20060m = analytics;
        this.f20061n = new LoginEnterPasswordViewModel$viewProxy$1(this);
        this.f20062o = "";
        this.f20063p = "";
    }

    /* renamed from: m0 */
    public static final Unit m23712m0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: n0 */
    public static final Unit m23713n0(LoginByEmailUseCase.AbstractC5713a abstractC5713a, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        LoginByEmailUseCase.AbstractC5713a.c cVar = (LoginByEmailUseCase.AbstractC5713a.c) abstractC5713a;
        navigator.mo15267y(cVar.m23049b(), cVar.m23048a());
        return Unit.INSTANCE;
    }

    /* renamed from: o0 */
    public static final Unit m23714o0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: r0 */
    public static final Unit m23715r0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: t0 */
    private final void m23716t0() {
        mo19562h().mo23623P0(InterfaceC5964g1.a.b.f20201a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordViewModel$loadLayout$1(this, null), 3, null);
    }

    /* renamed from: w0 */
    public static final Unit m23717w0(String str, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53496t(str);
        return Unit.INSTANCE;
    }

    /* renamed from: A0 */
    public final void m23718A0(LoginByEmailUseCase.AbstractC5713a abstractC5713a) {
        if (abstractC5713a instanceof LoginByEmailUseCase.AbstractC5713a.b) {
            LoginEnterPasswordFreshViewModel.InterfaceC5877a interfaceC5877a = this.f20060m;
            Boolean bool = Boolean.TRUE;
            interfaceC5877a.mo23690d(bool);
            this.f20060m.mo23689c(bool);
            return;
        }
        if (!(abstractC5713a instanceof LoginByEmailUseCase.AbstractC5713a.a)) {
            if (!(abstractC5713a instanceof LoginByEmailUseCase.AbstractC5713a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f20060m.mo23690d(Boolean.TRUE);
            return;
        }
        LoginByEmailUseCase.AbstractC5713a.a aVar = (LoginByEmailUseCase.AbstractC5713a.a) abstractC5713a;
        if ((aVar instanceof LoginByEmailUseCase.AbstractC5713a.a.c) || (aVar instanceof LoginByEmailUseCase.AbstractC5713a.a.e)) {
            this.f20060m.mo23690d(null);
            this.f20060m.mo23688b(null, aVar.mo23043a());
        } else {
            LoginEnterPasswordFreshViewModel.InterfaceC5877a interfaceC5877a2 = this.f20060m;
            Boolean bool2 = Boolean.TRUE;
            interfaceC5877a2.mo23690d(bool2);
            this.f20060m.mo23688b(bool2, aVar.mo23043a());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r11 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23719l0(java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordViewModel.m23719l0(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: o */
    public final void m23720o() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordViewModel$onBackClick$1(this, null), 3, null);
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public InterfaceC5964g1 mo19562h() {
        return this.f20061n;
    }

    /* renamed from: q0 */
    public final void m23722q0(String str, LoginByEmailUseCase.AbstractC5713a.b bVar) {
        this.f20059l.m23332a(bVar.m23047b(), str);
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.k1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel.m23715r0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: s0 */
    public final void m23723s0(String email, boolean z11) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.f20062o = email;
        this.f20064q = z11;
        m23716t0();
    }

    /* renamed from: u0 */
    public final void m23724u0() {
        if (StringsKt.isBlank(this.f20063p)) {
            mo19562h().mo23627i().invoke(AbstractC3707a.a.f12635a);
        } else {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordViewModel$onConfirmButtonClick$1(this, null), 3, null);
        }
    }

    /* renamed from: v0 */
    public final void m23725v0(final String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.l1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel.m23717w0(email, (InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: x0 */
    public final void m23726x0() {
        this.f20060m.mo23687a();
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new LoginEnterPasswordViewModel$onForgotPasswordButtonClick$1(this, null), 3, null);
    }

    /* renamed from: y0 */
    public final void m23727y0(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.f20063p = password;
    }

    /* renamed from: z0 */
    public final void m23728z0() {
        m23716t0();
    }
}
