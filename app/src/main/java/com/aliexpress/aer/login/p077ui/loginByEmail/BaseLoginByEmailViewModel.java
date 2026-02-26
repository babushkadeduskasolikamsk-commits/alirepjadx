package com.aliexpress.aer.login.p077ui.loginByEmail;

import androidx.view.AbstractC2167p0;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.domain.LoginByEmailUseCase;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public abstract class BaseLoginByEmailViewModel extends AbstractC17521a {

    /* renamed from: i */
    public final ProcessUseCase f19973i;

    /* renamed from: j */
    public final LoginByEmailUseCase f19974j;

    /* renamed from: k */
    public final C5786a f19975k;

    /* renamed from: l */
    public final InterfaceC5943b f19976l;

    /* renamed from: m */
    public final String f19977m;

    /* renamed from: n */
    public final String f19978n;

    /* renamed from: o */
    public final ProcessStateRequestBody.ProcessType f19979o;

    public final class BaseViewProxy implements InterfaceC5971j, InterfaceC5308f, InterfaceC6077s {

        /* renamed from: g */
        public static final /* synthetic */ KProperty[] f19980g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseViewProxy.class, "passwordError", "getPasswordError()Lcom/aliexpress/aer/login/ui/loginByEmail/PasswordValidationError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseViewProxy.class, "accountBusinessError", "getAccountBusinessError()Lcom/aliexpress/aer/login/ui/loginByEmail/AccountBusinessError;", 0))};

        /* renamed from: a */
        public final /* synthetic */ InterfaceC5308f f19981a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6077s f19982b;

        /* renamed from: c */
        public final StateProxy f19983c;

        /* renamed from: d */
        public final StateProxy f19984d;

        /* renamed from: e */
        public final Function2 f19985e;

        public BaseViewProxy() {
            this.f19981a = LoadingViewKt.m21584b(BaseLoginByEmailViewModel.this, false, 1, null);
            this.f19982b = AbstractC6086w.m24176a(BaseLoginByEmailViewModel.this);
            StateProxy.C21635a c21635aM69329a0 = BaseLoginByEmailViewModel.this.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseLoginByEmailViewModel.BaseViewProxy.m23558t((InterfaceC5971j) obj);
                }
            }, null);
            KProperty[] kPropertyArr = f19980g;
            this.f19983c = c21635aM69329a0.provideDelegate(this, kPropertyArr[0]);
            this.f19984d = BaseLoginByEmailViewModel.this.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseLoginByEmailViewModel.BaseViewProxy.m23557s((InterfaceC5971j) obj);
                }
            }, null).provideDelegate(this, kPropertyArr[1]);
            this.f19985e = (Function2) BaseLoginByEmailViewModel.this.m69321S(BaseLoginByEmailViewModel.this.m69325W(BaseLoginByEmailViewModel.this.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseLoginByEmailViewModel.BaseViewProxy.m23559v((InterfaceC5971j) obj);
                }
            })));
        }

        /* renamed from: s */
        public static final KMutableProperty0 m23557s(final InterfaceC5971j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailViewModel$BaseViewProxy$accountBusinessError$2$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InterfaceC5971j) this.receiver).mo23563Y();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((InterfaceC5971j) this.receiver).mo23567s0((C5881a) obj);
                }
            };
        }

        /* renamed from: t */
        public static final KMutableProperty0 m23558t(final InterfaceC5971j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailViewModel$BaseViewProxy$passwordError$2$1
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((InterfaceC5971j) this.receiver).mo23562J();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((InterfaceC5971j) this.receiver).mo23560B1((PasswordValidationError) obj);
                }
            };
        }

        /* renamed from: v */
        public static final Function2 m23559v(InterfaceC5971j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23565k0();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
        /* renamed from: B1 */
        public void mo23560B1(PasswordValidationError passwordValidationError) {
            this.f19983c.setValue(this, f19980g[0], passwordValidationError);
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
        /* renamed from: F */
        public Function0 getDisplayAccountBlocked() {
            return this.f19982b.getDisplayAccountBlocked();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
        /* renamed from: J */
        public PasswordValidationError mo23562J() {
            return (PasswordValidationError) this.f19983c.getValue(this, f19980g[0]);
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
        /* renamed from: Y */
        public C5881a mo23563Y() {
            return (C5881a) this.f19984d.getValue(this, f19980g[1]);
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
        public Function1 getExecuteNavigation() {
            return this.f19982b.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
        /* renamed from: j */
        public Function0 getDisplayUndefinedError() {
            return this.f19982b.getDisplayUndefinedError();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
        /* renamed from: k0 */
        public Function2 mo23565k0() {
            return this.f19985e;
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
        /* renamed from: o */
        public Function0 getDisplayNoNetworkError() {
            return this.f19982b.getDisplayNoNetworkError();
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
        /* renamed from: p */
        public boolean mo19547p() {
            return this.f19981a.mo19547p();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
        /* renamed from: s0 */
        public void mo23567s0(C5881a c5881a) {
            this.f19984d.setValue(this, f19980g[1], c5881a);
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
        public void setLoading(boolean z11) {
            this.f19981a.setLoading(z11);
        }
    }

    public /* synthetic */ BaseLoginByEmailViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a c5786a, InterfaceC5943b interfaceC5943b, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(processUseCase, loginByEmailUseCase, c5786a, interfaceC5943b, str, (i11 & 32) != 0 ? "Sign_In_With_Email_Exposure" : str2);
    }

    /* renamed from: o0 */
    public static /* synthetic */ Object m23535o0(BaseLoginByEmailViewModel baseLoginByEmailViewModel, String str, LoginByEmailUseCase.AbstractC5713a.b bVar, Continuation continuation) {
        LoginInfo loginInfoM23332a = baseLoginByEmailViewModel.mo23546m0().m23332a(bVar.m23047b(), str);
        baseLoginByEmailViewModel.f19976l.mo23874z(baseLoginByEmailViewModel.f19977m, Boxing.boxBoolean(true), LoginFlow.Email.f19316b);
        ((InterfaceC5971j) baseLoginByEmailViewModel.mo19562h()).mo23565k0().invoke(bVar.m23046a(), loginInfoM23332a);
        return Unit.INSTANCE;
    }

    /* renamed from: q0 */
    public static final Unit m23536q0(InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        navigator.mo53497v();
        return Unit.INSTANCE;
    }

    /* renamed from: r0 */
    public static final Unit m23537r0(LoginByEmailUseCase.AbstractC5713a abstractC5713a, InterfaceC15406a navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        LoginByEmailUseCase.AbstractC5713a.c cVar = (LoginByEmailUseCase.AbstractC5713a.c) abstractC5713a;
        navigator.mo15267y(cVar.m23049b(), cVar.m23048a());
        return Unit.INSTANCE;
    }

    /* renamed from: u0 */
    public static final Unit m23538u0(InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.mo53494l();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v0 */
    public final void m23539v0() {
        ((InterfaceC6077s) mo19562h()).getDisplayUndefinedError().invoke();
    }

    /* renamed from: g0 */
    public final void m23540g0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseLoginByEmailViewModel$executeLogin$1(this, null), 3, null);
    }

    /* renamed from: h0 */
    public final String m23541h0() {
        return this.f19977m;
    }

    /* renamed from: i0 */
    public abstract String mo23542i0();

    /* renamed from: j0 */
    public abstract String mo23543j0();

    /* renamed from: k0 */
    public ProcessStateRequestBody.ProcessType mo23544k0() {
        return this.f19979o;
    }

    /* renamed from: l0 */
    public final ProcessUseCase m23545l0() {
        return this.f19973i;
    }

    /* renamed from: m0 */
    public C5786a mo23546m0() {
        return this.f19975k;
    }

    /* renamed from: n0 */
    public Object mo23547n0(String str, LoginByEmailUseCase.AbstractC5713a.b bVar, Continuation continuation) {
        return m23535o0(this, str, bVar, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (mo23547n0(mo23542i0(), (com.aliexpress.aer.login.domain.LoginByEmailUseCase.AbstractC5713a.b) r12, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m23548p0(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel.m23548p0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: s0 */
    public final void m23549s0(String str) {
        ((InterfaceC5971j) mo19562h()).mo23567s0(new C5881a(str));
    }

    /* renamed from: t0 */
    public final void m23550t0() {
        ((InterfaceC6457p) mo19562h()).getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseLoginByEmailViewModel.m23538u0((InterfaceC15406a) obj);
            }
        });
    }

    /* renamed from: w0 */
    public final void m23551w0() {
        if (((InterfaceC5971j) mo19562h()).mo23563Y() != null) {
            ((InterfaceC5971j) mo19562h()).mo23567s0(null);
        }
    }

    /* renamed from: x0 */
    public final void m23552x0(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseLoginByEmailViewModel$restorePassword$1(this, email, null), 3, null);
    }

    /* renamed from: y0 */
    public final boolean m23553y0() {
        PasswordValidationError passwordValidationError = StringsKt.isBlank(mo23543j0()) ? PasswordValidationError.Empty : null;
        if (((InterfaceC5971j) mo19562h()).mo23562J() != passwordValidationError) {
            ((InterfaceC5971j) mo19562h()).mo23560B1(passwordValidationError);
        }
        return passwordValidationError == null;
    }

    public BaseLoginByEmailViewModel(ProcessUseCase processUseCase, LoginByEmailUseCase loginByEmailUseCase, C5786a saveLocalUserDataUseCase, InterfaceC5943b analytics, String analyticsPage, String exposureEventName) {
        Intrinsics.checkNotNullParameter(processUseCase, "processUseCase");
        Intrinsics.checkNotNullParameter(loginByEmailUseCase, "loginByEmailUseCase");
        Intrinsics.checkNotNullParameter(saveLocalUserDataUseCase, "saveLocalUserDataUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(analyticsPage, "analyticsPage");
        Intrinsics.checkNotNullParameter(exposureEventName, "exposureEventName");
        this.f19973i = processUseCase;
        this.f19974j = loginByEmailUseCase;
        this.f19975k = saveLocalUserDataUseCase;
        this.f19976l = analytics;
        this.f19977m = analyticsPage;
        this.f19978n = exposureEventName;
        analytics.mo23383i(analyticsPage, exposureEventName);
        this.f19979o = ProcessStateRequestBody.ProcessType.LOGIN_BY_EMAIL;
    }
}
