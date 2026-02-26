package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1;
import ji0.C17523b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class LoginEnterPasswordViewModel$viewProxy$1 implements InterfaceC5964g1, InterfaceC5310h, InterfaceC5308f {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f20065h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginEnterPasswordViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f20066a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f20067b;

    /* renamed from: c */
    public final StateProxy f20068c;

    /* renamed from: d */
    public final Function1 f20069d;

    /* renamed from: e */
    public final Function0 f20070e;

    /* renamed from: f */
    public final Function1 f20071f;

    /* renamed from: g */
    public final Function1 f20072g;

    public LoginEnterPasswordViewModel$viewProxy$1(LoginEnterPasswordViewModel loginEnterPasswordViewModel) {
        this.f20066a = AbstractC5312j.m21604a(loginEnterPasswordViewModel);
        this.f20067b = LoadingViewKt.m21584b(loginEnterPasswordViewModel, false, 1, null);
        this.f20068c = LoadingViewKt.m21586d(loginEnterPasswordViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.n1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel$viewProxy$1.m23733F((InterfaceC5964g1) obj);
            }
        }, InterfaceC5964g1.a.b.f20201a, null, 4, null).provideDelegate(this, f20065h[0]);
        this.f20069d = (Function1) loginEnterPasswordViewModel.mo69294C(loginEnterPasswordViewModel.m69324V(loginEnterPasswordViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel$viewProxy$1.m23730C((InterfaceC5964g1) obj);
            }
        })), new C17523b());
        this.f20070e = (Function0) loginEnterPasswordViewModel.m69322T(loginEnterPasswordViewModel.m69323U(loginEnterPasswordViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.p1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel$viewProxy$1.m23732E((InterfaceC5964g1) obj);
            }
        })));
        this.f20071f = (Function1) loginEnterPasswordViewModel.m69321S(loginEnterPasswordViewModel.m69324V(loginEnterPasswordViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.q1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel$viewProxy$1.m23734G((InterfaceC5964g1) obj);
            }
        })));
        this.f20072g = (Function1) loginEnterPasswordViewModel.m69321S(loginEnterPasswordViewModel.m69324V(loginEnterPasswordViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.r1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginEnterPasswordViewModel$viewProxy$1.m23731D((InterfaceC5964g1) obj);
            }
        })));
    }

    /* renamed from: C */
    public static final Function1 m23730C(InterfaceC5964g1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: D */
    public static final Function1 m23731D(InterfaceC5964g1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayToastError();
    }

    /* renamed from: E */
    public static final Function0 m23732E(InterfaceC5964g1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOnBack();
    }

    /* renamed from: F */
    public static final KMutableProperty0 m23733F(final InterfaceC5964g1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC5964g1) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC5964g1) this.receiver).mo23623P0((InterfaceC5964g1.a) obj);
            }
        };
    }

    /* renamed from: G */
    public static final Function1 m23734G(InterfaceC5964g1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSetInputError();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: P0 */
    public void mo23623P0(InterfaceC5964g1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20068c.setValue(this, f20065h[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f20069d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: b */
    public Function1 getDisplayToastError() {
        return this.f20072g;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: g */
    public Function0 getOnBack() {
        return this.f20070e;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f20066a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    public InterfaceC5964g1.a getScreenState() {
        return (InterfaceC5964g1.a) this.f20068c.getValue(this, f20065h[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5964g1
    /* renamed from: i */
    public Function1 getSetInputError() {
        return this.f20071f;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f20067b.mo19547p();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f20067b.setLoading(z11);
    }
}
