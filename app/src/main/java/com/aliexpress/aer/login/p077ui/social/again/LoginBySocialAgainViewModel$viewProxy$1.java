package com.aliexpress.aer.login.p077ui.social.again;

import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.social.AbstractC6766m;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6764k;
import com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0;
import ji0.C17523b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class LoginBySocialAgainViewModel$viewProxy$1 implements InterfaceC6721d0, InterfaceC6764k, InterfaceC5308f, InterfaceC6457p {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f21519h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginBySocialAgainViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/social/again/LoginBySocialAgainView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginBySocialAgainViewModel$viewProxy$1.class, "portraitUrl", "getPortraitUrl()Ljava/lang/String;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC6764k f21520a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f21521b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC6457p f21522c;

    /* renamed from: d */
    public final StateProxy f21523d;

    /* renamed from: e */
    public final StateProxy f21524e;

    /* renamed from: f */
    public final Function0 f21525f;

    /* renamed from: g */
    public final Function1 f21526g;

    public LoginBySocialAgainViewModel$viewProxy$1(LoginBySocialAgainViewModel loginBySocialAgainViewModel) {
        this.f21520a = AbstractC6766m.m25964a(loginBySocialAgainViewModel);
        this.f21521b = LoadingViewKt.m21584b(loginBySocialAgainViewModel, false, 1, null);
        this.f21522c = AbstractC6527r.m25380a(loginBySocialAgainViewModel);
        StateProxy.C21635a c21635aM21586d = LoadingViewKt.m21586d(loginBySocialAgainViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel$viewProxy$1.m25948x((InterfaceC6721d0) obj);
            }
        }, InterfaceC6721d0.a.b.f21536a, null, 4, null);
        KProperty[] kPropertyArr = f21519h;
        this.f21523d = c21635aM21586d.provideDelegate(this, kPropertyArr[0]);
        this.f21524e = loginBySocialAgainViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel$viewProxy$1.m25947w((InterfaceC6721d0) obj);
            }
        }, null).provideDelegate(this, kPropertyArr[1]);
        this.f21525f = (Function0) loginBySocialAgainViewModel.m69321S(loginBySocialAgainViewModel.m69323U(loginBySocialAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel$viewProxy$1.m25946v((InterfaceC6721d0) obj);
            }
        })));
        this.f21526g = (Function1) loginBySocialAgainViewModel.mo69294C(loginBySocialAgainViewModel.m69324V(loginBySocialAgainViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.social.again.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginBySocialAgainViewModel$viewProxy$1.m25945t((InterfaceC6721d0) obj);
            }
        })), new C17523b());
    }

    /* renamed from: t */
    public static final Function1 m25945t(InterfaceC6721d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: v */
    public static final Function0 m25946v(InterfaceC6721d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayNetworkError();
    }

    /* renamed from: w */
    public static final KMutableProperty0 m25947w(final InterfaceC6721d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainViewModel$viewProxy$1$portraitUrl$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6721d0) this.receiver).mo25857k();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6721d0) this.receiver).mo25856f((String) obj);
            }
        };
    }

    /* renamed from: x */
    public static final KMutableProperty0 m25948x(final InterfaceC6721d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.social.again.LoginBySocialAgainViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6721d0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6721d0) this.receiver).mo25854O0((InterfaceC6721d0.a) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
    /* renamed from: K0 */
    public Function3 getExecuteLoginBySocial() {
        return this.f21520a.getExecuteLoginBySocial();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: O0 */
    public void mo25854O0(InterfaceC6721d0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f21523d.setValue(this, f21519h[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f21526g;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: f */
    public void mo25856f(String str) {
        this.f21524e.setValue(this, f21519h[1], str);
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f21522c.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    public InterfaceC6721d0.a getScreenState() {
        return (InterfaceC6721d0.a) this.f21523d.getValue(this, f21519h[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: k */
    public String mo25857k() {
        return (String) this.f21524e.getValue(this, f21519h[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.social.again.InterfaceC6721d0
    /* renamed from: m */
    public Function0 getDisplayNetworkError() {
        return this.f21525f;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f21521b.mo19547p();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f21521b.setLoading(z11);
    }
}
