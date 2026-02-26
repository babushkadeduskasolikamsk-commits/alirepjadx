package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginByPhone.BaseLoginByPhoneViewModel;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0;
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
public final class LoginByPhoneAgainViewModel$viewProxy$1 extends BaseLoginByPhoneViewModel.AbstractC6094a implements InterfaceC6109a0 {

    /* renamed from: i */
    public static final /* synthetic */ KProperty[] f20497i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneAgainViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneAgainViewModel$viewProxy$1.class, "portraitUrl", "getPortraitUrl()Ljava/lang/String;", 0))};

    /* renamed from: d */
    public final StateProxy f20498d;

    /* renamed from: e */
    public final StateProxy f20499e;

    /* renamed from: f */
    public final Function1 f20500f;

    /* renamed from: g */
    public final Function0 f20501g;

    /* renamed from: h */
    public final Function1 f20502h;

    public LoginByPhoneAgainViewModel$viewProxy$1(LoginByPhoneAgainViewModel loginByPhoneAgainViewModel) {
        super();
        StateProxy.C21635a c21635aM21586d = LoadingViewKt.m21586d(loginByPhoneAgainViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel$viewProxy$1.m24331A((InterfaceC6109a0) obj);
            }
        }, InterfaceC6109a0.a.b.f20504a, null, 4, null);
        KProperty[] kPropertyArr = f20497i;
        this.f20498d = c21635aM21586d.provideDelegate(this, kPropertyArr[0]);
        this.f20499e = loginByPhoneAgainViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel$viewProxy$1.m24340z((InterfaceC6109a0) obj);
            }
        }, null).provideDelegate(this, kPropertyArr[1]);
        this.f20500f = (Function1) loginByPhoneAgainViewModel.mo69294C(loginByPhoneAgainViewModel.m69324V(loginByPhoneAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel$viewProxy$1.m24337v((InterfaceC6109a0) obj);
            }
        })), new C17523b());
        this.f20501g = (Function0) loginByPhoneAgainViewModel.m69321S(loginByPhoneAgainViewModel.m69323U(loginByPhoneAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel$viewProxy$1.m24339x((InterfaceC6109a0) obj);
            }
        })));
        this.f20502h = (Function1) loginByPhoneAgainViewModel.m69321S(loginByPhoneAgainViewModel.m69324V(loginByPhoneAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneAgainViewModel$viewProxy$1.m24338w((InterfaceC6109a0) obj);
            }
        })));
    }

    /* renamed from: A */
    public static final KMutableProperty0 m24331A(final InterfaceC6109a0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6109a0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6109a0) this.receiver).mo24261R((InterfaceC6109a0.a) obj);
            }
        };
    }

    /* renamed from: v */
    public static final Function1 m24337v(InterfaceC6109a0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: w */
    public static final Function1 m24338w(InterfaceC6109a0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayError();
    }

    /* renamed from: x */
    public static final Function0 m24339x(InterfaceC6109a0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayNetworkError();
    }

    /* renamed from: z */
    public static final KMutableProperty0 m24340z(final InterfaceC6109a0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainViewModel$viewProxy$1$portraitUrl$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6109a0) this.receiver).mo24264k();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6109a0) this.receiver).mo24263f((String) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: R */
    public void mo24261R(InterfaceC6109a0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20498d.setValue(this, f20497i[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f20500f;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: f */
    public void mo24263f(String str) {
        this.f20499e.setValue(this, f20497i[1], str);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    public InterfaceC6109a0.a getScreenState() {
        return (InterfaceC6109a0.a) this.f20498d.getValue(this, f20497i[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: k */
    public String mo24264k() {
        return (String) this.f20499e.getValue(this, f20497i[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: m */
    public Function0 getDisplayNetworkError() {
        return this.f20501g;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0
    /* renamed from: w0 */
    public Function1 getDisplayError() {
        return this.f20502h;
    }
}
