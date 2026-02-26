package com.aliexpress.aer.login.p077ui.loginByEmail;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.KotlinVersion;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18299e1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

/* loaded from: classes4.dex */
public abstract class BaseLoginByEmailFreshViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final ProcessUseCase f19965d;

    /* renamed from: e */
    public final LoginByEmailUseCase f19966e;

    /* renamed from: f */
    public final C5786a f19967f;

    /* renamed from: g */
    public final InterfaceC5943b f19968g;

    /* renamed from: h */
    public final String f19969h;

    /* renamed from: i */
    public final InterfaceC18369w0 f19970i;

    /* renamed from: j */
    public final InterfaceC18308h1 f19971j;

    /* renamed from: k */
    public final ProcessStateRequestBody.ProcessType f19972k;

    public /* synthetic */ BaseLoginByEmailFreshViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a c5786a, InterfaceC5943b interfaceC5943b, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(processUseCase, loginByEmailUseCase, c5786a, interfaceC5943b, str, (i11 & 32) != 0 ? "Sign_In_With_Email_Exposure" : str2);
    }

    /* renamed from: f0 */
    public static final Unit m23512f0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* renamed from: g0 */
    public static /* synthetic */ Object m23513g0(BaseLoginByEmailFreshViewModel baseLoginByEmailFreshViewModel, String str, LoginByEmailUseCase.AbstractC5713a.b bVar, Continuation continuation) {
        baseLoginByEmailFreshViewModel.mo23524c0().m23332a(bVar.m23047b(), str);
        baseLoginByEmailFreshViewModel.f19968g.mo23874z(baseLoginByEmailFreshViewModel.f19969h, Boxing.boxBoolean(true), LoginFlow.Email.f19316b);
        baseLoginByEmailFreshViewModel.m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseLoginByEmailFreshViewModel.m23512f0((InterfaceC15406a) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (mo23526e0(mo23520Y(), (com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.b) r15, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23514h0(kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailFreshViewModel.m23514h0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i0 */
    public static final Unit m23515i0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: j0 */
    public static final Unit m23516j0(LoginByEmailUseCase.AbstractC5713a abstractC5713a, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LoginByEmailUseCase.AbstractC5713a.c cVar = (LoginByEmailUseCase.AbstractC5713a.c) abstractC5713a;
        it.mo15267y(cVar.m23049b(), cVar.m23048a());
        return Unit.INSTANCE;
    }

    /* renamed from: V */
    public final void m23517V() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseLoginByEmailFreshViewModel$executeLogin$1(this, null), 3, null);
    }

    /* renamed from: W */
    public final void m23518W(Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        InterfaceC18369w0 interfaceC18369w0 = this.f19970i;
        while (true) {
            Object value = interfaceC18369w0.getValue();
            Function1 function1 = command;
            if (interfaceC18369w0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, function1, KotlinVersion.MAX_COMPONENT_VALUE, null))) {
                return;
            } else {
                command = function1;
            }
        }
    }

    /* renamed from: X */
    public final String m23519X() {
        return this.f19969h;
    }

    /* renamed from: Y */
    public abstract String mo23520Y();

    /* renamed from: Z */
    public abstract String mo23521Z();

    /* renamed from: a0 */
    public ProcessStateRequestBody.ProcessType mo23522a0() {
        return this.f19972k;
    }

    /* renamed from: b0 */
    public final ProcessUseCase m23523b0() {
        return this.f19965d;
    }

    /* renamed from: c0 */
    public C5786a mo23524c0() {
        return this.f19967f;
    }

    public final void clean() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0 = this.f19970i;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, null, null, null, null, null, 207, null)));
    }

    /* renamed from: d0 */
    public final InterfaceC18369w0 m23525d0() {
        return this.f19970i;
    }

    /* renamed from: e0 */
    public Object mo23526e0(String str, LoginByEmailUseCase.AbstractC5713a.b bVar, Continuation continuation) {
        return m23513g0(this, str, bVar, continuation);
    }

    /* renamed from: k0 */
    public final void m23527k0(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseLoginByEmailFreshViewModel$restorePassword$1(this, email, null), 3, null);
    }

    /* renamed from: s */
    public final InterfaceC18308h1 m23528s() {
        return this.f19971j;
    }

    public BaseLoginByEmailFreshViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, InterfaceC5943b analytics, String analyticsPage, String exposureEventName) {
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Intrinsics.checkNotNullParameter(exposureEventName, "exposureEventName");
        this.f19965d = processUseCase;
        this.f19966e = loginByEmailUseCase;
        this.f19967f = saveLocalUserDataUseCase;
        this.f19968g = analytics;
        this.f19969h = analyticsPage;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new LoginByEmailUiState(null, false, false, null, null, null, null, null, null, 511, null));
        this.f19970i = interfaceC18369w0M58842a;
        this.f19971j = AbstractC18300f.m58812e0(interfaceC18369w0M58842a, AbstractC2167p0.m10401a(this), InterfaceC18299e1.f53512a.m58775a(), interfaceC18369w0M58842a.getValue());
        this.f19972k = ProcessStateRequestBody.ProcessType.LOGIN_BY_EMAIL;
        analytics.mo23383i(analyticsPage, exposureEventName);
    }
}
