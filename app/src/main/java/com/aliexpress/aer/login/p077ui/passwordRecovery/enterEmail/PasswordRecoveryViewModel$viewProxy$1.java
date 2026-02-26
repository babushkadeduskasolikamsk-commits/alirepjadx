package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0;
import java.util.List;
import ji0.C17523b;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import p301ik.AbstractC15415j;
import p301ik.InterfaceC15413h;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class PasswordRecoveryViewModel$viewProxy$1 implements InterfaceC6500l0, InterfaceC15413h {

    /* renamed from: h */
    public static final /* synthetic */ KProperty[] f21134h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(PasswordRecoveryViewModel$viewProxy$1.class, "emailValidationError", "getEmailValidationError()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryView$EmailValidationError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(PasswordRecoveryViewModel$viewProxy$1.class, "emailDomainSuggestions", "getEmailDomainSuggestions()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(PasswordRecoveryViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC15413h f21135a;

    /* renamed from: b */
    public final StateProxy f21136b;

    /* renamed from: c */
    public final StateProxy f21137c;

    /* renamed from: d */
    public final StateProxy f21138d;

    /* renamed from: e */
    public final Function1 f21139e;

    /* renamed from: f */
    public final Function1 f21140f;

    /* renamed from: g */
    public final Function1 f21141g;

    public PasswordRecoveryViewModel$viewProxy$1(PasswordRecoveryViewModel passwordRecoveryViewModel) {
        this.f21135a = AbstractC15415j.m53518a(passwordRecoveryViewModel);
        StateProxy.C21635a c21635aM69329a0 = passwordRecoveryViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel$viewProxy$1.m25369m((InterfaceC6500l0) obj);
            }
        }, null);
        KProperty[] kPropertyArr = f21134h;
        this.f21136b = c21635aM69329a0.provideDelegate(this, kPropertyArr[0]);
        this.f21137c = passwordRecoveryViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel$viewProxy$1.m25368l((InterfaceC6500l0) obj);
            }
        }, CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[1]);
        this.f21138d = LoadingViewKt.m21586d(passwordRecoveryViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel$viewProxy$1.m25370o((InterfaceC6500l0) obj);
            }
        }, InterfaceC6500l0.b.C23652b.f21165a, null, 4, null).provideDelegate(this, kPropertyArr[2]);
        this.f21139e = (Function1) passwordRecoveryViewModel.m69321S(passwordRecoveryViewModel.m69324V(passwordRecoveryViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel$viewProxy$1.m25366j((InterfaceC6500l0) obj);
            }
        })));
        this.f21140f = (Function1) passwordRecoveryViewModel.m69321S(passwordRecoveryViewModel.m69324V(passwordRecoveryViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel$viewProxy$1.m25367k((InterfaceC6500l0) obj);
            }
        })));
        this.f21141g = (Function1) passwordRecoveryViewModel.mo69294C(passwordRecoveryViewModel.m69324V(passwordRecoveryViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PasswordRecoveryViewModel$viewProxy$1.m25365i((InterfaceC6500l0) obj);
            }
        })), new C17523b());
    }

    /* renamed from: i */
    public static final Function1 m25365i(InterfaceC6500l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyLayout();
    }

    /* renamed from: j */
    public static final Function1 m25366j(InterfaceC6500l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCompleteEmail();
    }

    /* renamed from: k */
    public static final Function1 m25367k(InterfaceC6500l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayToastError();
    }

    /* renamed from: l */
    public static final KMutableProperty0 m25368l(final InterfaceC6500l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$viewProxy$1$emailDomainSuggestions$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6500l0) this.receiver).mo25265v();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6500l0) this.receiver).mo25264n((List) obj);
            }
        };
    }

    /* renamed from: m */
    public static final KMutableProperty0 m25369m(final InterfaceC6500l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$viewProxy$1$emailValidationError$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6500l0) this.receiver).mo25261a0();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6500l0) this.receiver).mo25256J1((InterfaceC6500l0.a) obj);
            }
        };
    }

    /* renamed from: o */
    public static final KMutableProperty0 m25370o(final InterfaceC6500l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6500l0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6500l0) this.receiver).mo25263l0((InterfaceC6500l0.b) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: J1 */
    public void mo25256J1(InterfaceC6500l0.a aVar) {
        this.f21136b.setValue(this, f21134h[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: a */
    public Function1 getApplyLayout() {
        return this.f21141g;
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: a0 */
    public InterfaceC6500l0.a mo25261a0() {
        return (InterfaceC6500l0.a) this.f21136b.getValue(this, f21134h[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: b */
    public Function1 getDisplayToastError() {
        return this.f21140f;
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    public InterfaceC6500l0.b getScreenState() {
        return (InterfaceC6500l0.b) this.f21138d.getValue(this, f21134h[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: l0 */
    public void mo25263l0(InterfaceC6500l0.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.f21138d.setValue(this, f21134h[2], bVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: n */
    public void mo25264n(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f21137c.setValue(this, f21134h[1], list);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: v */
    public List mo25265v() {
        return (List) this.f21137c.getValue(this, f21134h[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.InterfaceC6500l0
    /* renamed from: v1 */
    public Function1 getCompleteEmail() {
        return this.f21139e;
    }

    @Override // p301ik.InterfaceC15413h
    /* renamed from: x1 */
    public Function1 getExecutePasswordRecoveryNavigation() {
        return this.f21135a.getExecutePasswordRecoveryNavigation();
    }
}
