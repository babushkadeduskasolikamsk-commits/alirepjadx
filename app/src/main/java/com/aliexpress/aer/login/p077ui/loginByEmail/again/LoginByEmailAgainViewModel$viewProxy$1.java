package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5881a;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j;
import com.aliexpress.aer.login.p077ui.loginByEmail.PasswordValidationError;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0;
import ji0.C17523b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class LoginByEmailAgainViewModel$viewProxy$1 implements InterfaceC5920l0, InterfaceC5971j {

    /* renamed from: f */
    public static final /* synthetic */ KProperty[] f20122f = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByEmailAgainViewModel$viewProxy$1.class, "portraitUrl", "getPortraitUrl()Ljava/lang/String;", 0))};

    /* renamed from: a */
    public final /* synthetic */ BaseLoginByEmailViewModel.BaseViewProxy f20123a;

    /* renamed from: b */
    public final StateProxy f20124b;

    /* renamed from: c */
    public final StateProxy f20125c;

    /* renamed from: d */
    public final Function1 f20126d;

    /* renamed from: e */
    public final Function1 f20127e;

    public LoginByEmailAgainViewModel$viewProxy$1(LoginByEmailAgainViewModel loginByEmailAgainViewModel) {
        this.f20123a = new BaseLoginByEmailViewModel.BaseViewProxy();
        StateProxy.C21635a c21635aM21586d = LoadingViewKt.m21586d(loginByEmailAgainViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainViewModel$viewProxy$1.m23868x((InterfaceC5920l0) obj);
            }
        }, InterfaceC5920l0.a.b.f20151a, null, 4, null);
        KProperty[] kPropertyArr = f20122f;
        this.f20124b = c21635aM21586d.provideDelegate(this, kPropertyArr[0]);
        this.f20125c = loginByEmailAgainViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainViewModel$viewProxy$1.m23867w((InterfaceC5920l0) obj);
            }
        }, null).provideDelegate(this, kPropertyArr[1]);
        this.f20126d = (Function1) loginByEmailAgainViewModel.m69321S(loginByEmailAgainViewModel.m69324V(loginByEmailAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainViewModel$viewProxy$1.m23866v((InterfaceC5920l0) obj);
            }
        })));
        this.f20127e = (Function1) loginByEmailAgainViewModel.mo69294C(loginByEmailAgainViewModel.m69324V(loginByEmailAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByEmailAgainViewModel$viewProxy$1.m23865t((InterfaceC5920l0) obj);
            }
        })), new C17523b());
    }

    /* renamed from: t */
    public static final Function1 m23865t(InterfaceC5920l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: v */
    public static final Function1 m23866v(InterfaceC5920l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayPassword();
    }

    /* renamed from: w */
    public static final KMutableProperty0 m23867w(final InterfaceC5920l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainViewModel$viewProxy$1$portraitUrl$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC5920l0) this.receiver).mo23787k();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC5920l0) this.receiver).mo23786f((String) obj);
            }
        };
    }

    /* renamed from: x */
    public static final KMutableProperty0 m23868x(final InterfaceC5920l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC5920l0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC5920l0) this.receiver).mo23785c0((InterfaceC5920l0.a) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: B */
    public Function1 getDisplayPassword() {
        return this.f20126d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: B1 */
    public void mo23560B1(PasswordValidationError passwordValidationError) {
        this.f20123a.mo23560B1(passwordValidationError);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: F */
    public Function0 getDisplayAccountBlocked() {
        return this.f20123a.getDisplayAccountBlocked();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: J */
    public PasswordValidationError mo23562J() {
        return this.f20123a.mo23562J();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: Y */
    public C5881a mo23563Y() {
        return this.f20123a.mo23563Y();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f20127e;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: c0 */
    public void mo23785c0(InterfaceC5920l0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20124b.setValue(this, f20122f[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: f */
    public void mo23786f(String str) {
        this.f20125c.setValue(this, f20122f[1], str);
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f20123a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    public InterfaceC5920l0.a getScreenState() {
        return (InterfaceC5920l0.a) this.f20124b.getValue(this, f20122f[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j */
    public Function0 getDisplayUndefinedError() {
        return this.f20123a.getDisplayUndefinedError();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0
    /* renamed from: k */
    public String mo23787k() {
        return (String) this.f20125c.getValue(this, f20122f[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: k0 */
    public Function2 mo23565k0() {
        return this.f20123a.mo23565k0();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o */
    public Function0 getDisplayNoNetworkError() {
        return this.f20123a.getDisplayNoNetworkError();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f20123a.mo19547p();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: s0 */
    public void mo23567s0(C5881a c5881a) {
        this.f20123a.mo23567s0(c5881a);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f20123a.setLoading(z11);
    }
}
