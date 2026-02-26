package com.aliexpress.aer.login.p077ui.registration;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView;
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
public final class RegistrationByPhoneViewModel$viewProxy$1 implements RegistrationByPhoneView, InterfaceC5310h {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f21254j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationByPhoneViewModel$viewProxy$1.class, "screenContentState", "getScreenContentState()Lcom/aliexpress/aer/login/ui/registration/RegistrationByPhoneView$ScreenContentState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationByPhoneViewModel$viewProxy$1.class, "isLoadingWithVisibleContent", "isLoadingWithVisibleContent()Z", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f21255a;

    /* renamed from: b */
    public Function1 f21256b;

    /* renamed from: c */
    public final Function1 f21257c;

    /* renamed from: d */
    public final Function1 f21258d;

    /* renamed from: e */
    public final Function1 f21259e;

    /* renamed from: f */
    public final Function0 f21260f;

    /* renamed from: g */
    public final Function1 f21261g;

    /* renamed from: h */
    public final StateProxy f21262h;

    /* renamed from: i */
    public final StateProxy f21263i;

    public RegistrationByPhoneViewModel$viewProxy$1(RegistrationByPhoneViewModel registrationByPhoneViewModel) {
        this.f21255a = AbstractC5312j.m21604a(registrationByPhoneViewModel);
        this.f21256b = (Function1) registrationByPhoneViewModel.mo69294C(registrationByPhoneViewModel.m69324V(registrationByPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25611s((RegistrationByPhoneView) obj);
            }
        })), new C17523b());
        this.f21257c = (Function1) registrationByPhoneViewModel.mo69294C(registrationByPhoneViewModel.m69324V(registrationByPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25610r((RegistrationByPhoneView) obj);
            }
        })), new C17523b());
        this.f21258d = (Function1) registrationByPhoneViewModel.m69321S(registrationByPhoneViewModel.m69324V(registrationByPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25612w((RegistrationByPhoneView) obj);
            }
        })));
        this.f21259e = (Function1) registrationByPhoneViewModel.m69321S(registrationByPhoneViewModel.m69324V(registrationByPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25601E((RegistrationByPhoneView) obj);
            }
        })));
        this.f21260f = (Function0) registrationByPhoneViewModel.m69321S(registrationByPhoneViewModel.m69323U(registrationByPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25600D((RegistrationByPhoneView) obj);
            }
        })));
        this.f21261g = (Function1) registrationByPhoneViewModel.m69321S(registrationByPhoneViewModel.m69324V(registrationByPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.k1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25599C((RegistrationByPhoneView) obj);
            }
        })));
        StateProxy.C21635a c21635aM21586d = LoadingViewKt.m21586d(registrationByPhoneViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.registration.l1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25598B((RegistrationByPhoneView) obj);
            }
        }, RegistrationByPhoneView.ScreenContentState.LOADING, null, 4, null);
        KProperty[] kPropertyArr = f21254j;
        this.f21262h = c21635aM21586d.provideDelegate(this, kPropertyArr[0]);
        this.f21263i = registrationByPhoneViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.registration.m1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationByPhoneViewModel$viewProxy$1.m25613y((RegistrationByPhoneView) obj);
            }
        }, Boolean.FALSE).provideDelegate(this, kPropertyArr[1]);
    }

    /* renamed from: B */
    public static final KMutableProperty0 m25598B(final RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$viewProxy$1$screenContentState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((RegistrationByPhoneView) this.receiver).mo25431h();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((RegistrationByPhoneView) this.receiver).mo25425G1((RegistrationByPhoneView.ScreenContentState) obj);
            }
        };
    }

    /* renamed from: C */
    public static final Function1 m25599C(RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSetInputError();
    }

    /* renamed from: D */
    public static final Function0 m25600D(RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getShowNoNetwork();
    }

    /* renamed from: E */
    public static final Function1 m25601E(RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getShowToastError();
    }

    /* renamed from: r */
    public static final Function1 m25610r(RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: s */
    public static final Function1 m25611s(RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyPhoneMasks();
    }

    /* renamed from: w */
    public static final Function1 m25612w(RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplySnsList();
    }

    /* renamed from: y */
    public static final KMutableProperty0 m25613y(final RegistrationByPhoneView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$viewProxy$1$isLoadingWithVisibleContent$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((RegistrationByPhoneView) this.receiver).mo25434t());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((RegistrationByPhoneView) this.receiver).mo25436z(((Boolean) obj).booleanValue());
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: A */
    public Function0 getShowNoNetwork() {
        return this.f21260f;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: G1 */
    public void mo25425G1(RegistrationByPhoneView.ScreenContentState screenContentState) {
        Intrinsics.checkNotNullParameter(screenContentState, "<set-?>");
        this.f21262h.setValue(this, f21254j[0], screenContentState);
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f21257c;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: d */
    public Function1 getShowToastError() {
        return this.f21259e;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f21255a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: h */
    public RegistrationByPhoneView.ScreenContentState mo25431h() {
        return (RegistrationByPhoneView.ScreenContentState) this.f21262h.getValue(this, f21254j[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: i */
    public Function1 getSetInputError() {
        return this.f21261g;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: l */
    public Function1 getApplySnsList() {
        return this.f21258d;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: t */
    public boolean mo25434t() {
        return ((Boolean) this.f21263i.getValue(this, f21254j[1])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: x */
    public Function1 getApplyPhoneMasks() {
        return this.f21256b;
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneView
    /* renamed from: z */
    public void mo25436z(boolean z11) {
        this.f21263i.setValue(this, f21254j[1], Boolean.valueOf(z11));
    }
}
