package com.aliexpress.aer.login.p077ui.login;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.login.LoginView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class LoginViewModel$viewProxy$1 implements LoginView, InterfaceC6457p {

    /* renamed from: c */
    public static final /* synthetic */ KProperty[] f19926c = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/login/LoginView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC6457p f19927a;

    /* renamed from: b */
    public final StateProxy f19928b;

    public LoginViewModel$viewProxy$1(LoginViewModel loginViewModel) {
        this.f19927a = AbstractC6527r.m25380a(loginViewModel);
        this.f19928b = LoadingViewKt.m21586d(loginViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.login.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginViewModel$viewProxy$1.m23479h((LoginView) obj);
            }
        }, LoginView.ScreenState.LOADING, null, 4, null).provideDelegate(this, f19926c[0]);
    }

    /* renamed from: h */
    public static final KMutableProperty0 m23479h(final LoginView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.login.LoginViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((LoginView) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LoginView) this.receiver).mo23450Q((LoginView.ScreenState) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.login.LoginView
    /* renamed from: Q */
    public void mo23450Q(LoginView.ScreenState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "<set-?>");
        this.f19928b.setValue(this, f19926c[0], screenState);
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f19927a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.login.LoginView
    public LoginView.ScreenState getScreenState() {
        return (LoginView.ScreenState) this.f19928b.getValue(this, f19926c[0]);
    }
}
