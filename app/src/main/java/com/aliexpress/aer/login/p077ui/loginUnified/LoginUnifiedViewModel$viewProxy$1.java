package com.aliexpress.aer.login.p077ui.loginUnified;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView;
import java.util.List;
import ji0.C17523b;
import kotlin.collections.CollectionsKt;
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
public final class LoginUnifiedViewModel$viewProxy$1 implements LoginUnifiedView, InterfaceC5310h {

    /* renamed from: k */
    public static final /* synthetic */ KProperty[] f20950k = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginUnifiedViewModel$viewProxy$1.class, "screenContentState", "getScreenContentState()Lcom/aliexpress/aer/login/ui/loginUnified/LoginUnifiedView$ScreenContentState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginUnifiedViewModel$viewProxy$1.class, "isLoadingWithVisibleContent", "isLoadingWithVisibleContent()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginUnifiedViewModel$viewProxy$1.class, "emailDomainSuggestions", "getEmailDomainSuggestions()Ljava/util/List;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f20951a;

    /* renamed from: b */
    public final Function1 f20952b;

    /* renamed from: c */
    public final Function1 f20953c;

    /* renamed from: d */
    public final Function1 f20954d;

    /* renamed from: e */
    public final Function1 f20955e;

    /* renamed from: f */
    public final Function0 f20956f;

    /* renamed from: g */
    public final Function1 f20957g;

    /* renamed from: h */
    public final StateProxy f20958h;

    /* renamed from: i */
    public final StateProxy f20959i;

    /* renamed from: j */
    public final StateProxy f20960j;

    public LoginUnifiedViewModel$viewProxy$1(LoginUnifiedViewModel loginUnifiedViewModel) {
        this.f20951a = AbstractC5312j.m21604a(loginUnifiedViewModel);
        this.f20952b = (Function1) loginUnifiedViewModel.m69321S(loginUnifiedViewModel.m69324V(loginUnifiedViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25080y((LoginUnifiedView) obj);
            }
        })));
        this.f20953c = (Function1) loginUnifiedViewModel.mo69294C(loginUnifiedViewModel.m69324V(loginUnifiedViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25078s((LoginUnifiedView) obj);
            }
        })), new C17523b());
        this.f20954d = (Function1) loginUnifiedViewModel.mo69294C(loginUnifiedViewModel.m69324V(loginUnifiedViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25079w((LoginUnifiedView) obj);
            }
        })), new C17523b());
        this.f20955e = (Function1) loginUnifiedViewModel.m69321S(loginUnifiedViewModel.m69324V(loginUnifiedViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25068G((LoginUnifiedView) obj);
            }
        })));
        this.f20956f = (Function0) loginUnifiedViewModel.m69321S(loginUnifiedViewModel.m69323U(loginUnifiedViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25067F((LoginUnifiedView) obj);
            }
        })));
        this.f20957g = (Function1) loginUnifiedViewModel.m69321S(loginUnifiedViewModel.m69324V(loginUnifiedViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25066E((LoginUnifiedView) obj);
            }
        })));
        StateProxy.C21635a c21635aM21586d = LoadingViewKt.m21586d(loginUnifiedViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25065D((LoginUnifiedView) obj);
            }
        }, LoginUnifiedView.ScreenContentState.LOADING, null, 4, null);
        KProperty[] kPropertyArr = f20950k;
        this.f20958h = c21635aM21586d.provideDelegate(this, kPropertyArr[0]);
        this.f20959i = loginUnifiedViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25064C((LoginUnifiedView) obj);
            }
        }, Boolean.FALSE).provideDelegate(this, kPropertyArr[1]);
        this.f20960j = loginUnifiedViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginUnified.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginUnifiedViewModel$viewProxy$1.m25063B((LoginUnifiedView) obj);
            }
        }, CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[2]);
    }

    /* renamed from: B */
    public static final KMutableProperty0 m25063B(final LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$viewProxy$1$emailDomainSuggestions$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((LoginUnifiedView) this.receiver).mo24989v();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LoginUnifiedView) this.receiver).mo24987n((List) obj);
            }
        };
    }

    /* renamed from: C */
    public static final KMutableProperty0 m25064C(final LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$viewProxy$1$isLoadingWithVisibleContent$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((LoginUnifiedView) this.receiver).mo24988t());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LoginUnifiedView) this.receiver).mo24991z(((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: D */
    public static final KMutableProperty0 m25065D(final LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$viewProxy$1$screenContentState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((LoginUnifiedView) this.receiver).mo24984h();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LoginUnifiedView) this.receiver).mo24983d0((LoginUnifiedView.ScreenContentState) obj);
            }
        };
    }

    /* renamed from: E */
    public static final Function1 m25066E(LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSetInputError();
    }

    /* renamed from: F */
    public static final Function0 m25067F(LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getShowNoNetwork();
    }

    /* renamed from: G */
    public static final Function1 m25068G(LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getShowToastError();
    }

    /* renamed from: s */
    public static final Function1 m25078s(LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: w */
    public static final Function1 m25079w(LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyPhoneMasks();
    }

    /* renamed from: y */
    public static final Function1 m25080y(LoginUnifiedView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplySnsList();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: A */
    public Function0 getShowNoNetwork() {
        return this.f20956f;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f20953c;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: d */
    public Function1 getShowToastError() {
        return this.f20955e;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: d0 */
    public void mo24983d0(LoginUnifiedView.ScreenContentState screenContentState) {
        Intrinsics.checkNotNullParameter(screenContentState, "<set-?>");
        this.f20958h.setValue(this, f20950k[0], screenContentState);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f20951a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: h */
    public LoginUnifiedView.ScreenContentState mo24984h() {
        return (LoginUnifiedView.ScreenContentState) this.f20958h.getValue(this, f20950k[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: i */
    public Function1 getSetInputError() {
        return this.f20957g;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: l */
    public Function1 getApplySnsList() {
        return this.f20952b;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: n */
    public void mo24987n(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f20960j.setValue(this, f20950k[2], list);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: t */
    public boolean mo24988t() {
        return ((Boolean) this.f20959i.getValue(this, f20950k[1])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: v */
    public List mo24989v() {
        return (List) this.f20960j.getValue(this, f20950k[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: x */
    public Function1 getApplyPhoneMasks() {
        return this.f20954d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedView
    /* renamed from: z */
    public void mo24991z(boolean z11) {
        this.f20959i.setValue(this, f20950k[1], Boolean.valueOf(z11));
    }
}
