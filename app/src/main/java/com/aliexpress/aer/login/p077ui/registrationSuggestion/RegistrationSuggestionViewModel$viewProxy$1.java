package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0;
import ji0.C17523b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class RegistrationSuggestionViewModel$viewProxy$1 implements InterfaceC6639b0, InterfaceC5310h, InterfaceC5308f {

    /* renamed from: f */
    public static final /* synthetic */ KProperty[] f21370f = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(RegistrationSuggestionViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f21371a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f21372b;

    /* renamed from: c */
    public final StateProxy f21373c;

    /* renamed from: d */
    public final Function1 f21374d;

    /* renamed from: e */
    public final Function1 f21375e;

    public RegistrationSuggestionViewModel$viewProxy$1(RegistrationSuggestionViewModel registrationSuggestionViewModel) {
        this.f21371a = AbstractC5312j.m21604a(registrationSuggestionViewModel);
        this.f21372b = LoadingViewKt.m21584b(registrationSuggestionViewModel, false, 1, null);
        this.f21373c = LoadingViewKt.m21586d(registrationSuggestionViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionViewModel$viewProxy$1.m25732C((InterfaceC6639b0) obj);
            }
        }, InterfaceC6639b0.a.b.f21385a, null, 4, null).provideDelegate(this, f21370f[0]);
        this.f21374d = (Function1) registrationSuggestionViewModel.m69321S(registrationSuggestionViewModel.m69324V(registrationSuggestionViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionViewModel$viewProxy$1.m25737y((InterfaceC6639b0) obj);
            }
        })));
        this.f21375e = (Function1) registrationSuggestionViewModel.mo69294C(registrationSuggestionViewModel.m69324V(registrationSuggestionViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RegistrationSuggestionViewModel$viewProxy$1.m25736w((InterfaceC6639b0) obj);
            }
        })), new C17523b());
    }

    /* renamed from: C */
    public static final KMutableProperty0 m25732C(final InterfaceC6639b0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6639b0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6639b0) this.receiver).mo25655t1((InterfaceC6639b0.a) obj);
            }
        };
    }

    /* renamed from: w */
    public static final Function1 m25736w(InterfaceC6639b0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: y */
    public static final Function1 m25737y(InterfaceC6639b0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayToastError();
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f21375e;
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    /* renamed from: b */
    public Function1 getDisplayToastError() {
        return this.f21374d;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f21371a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    public InterfaceC6639b0.a getScreenState() {
        return (InterfaceC6639b0.a) this.f21373c.getValue(this, f21370f[0]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f21372b.mo19547p();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f21372b.setLoading(z11);
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.InterfaceC6639b0
    /* renamed from: t1 */
    public void mo25655t1(InterfaceC6639b0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f21373c.setValue(this, f21370f[0], aVar);
    }
}
