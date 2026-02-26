package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone;

import cl.AbstractC3707a;
import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q;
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
public final class EnterPhoneViewModel$viewProxy$1 implements InterfaceC6987q, InterfaceC5310h {

    /* renamed from: g */
    public static final /* synthetic */ KProperty[] f22003g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterPhoneViewModel$viewProxy$1.class, "screenContentState", "getScreenContentState()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneView$ScreenContentState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterPhoneViewModel$viewProxy$1.class, "inputError", "getInputError()Lcom/aliexpress/aer/login/ui/tools/ui/CredentialInputError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterPhoneViewModel$viewProxy$1.class, "isPhoneVerifyExecuting", "isPhoneVerifyExecuting()Z", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f22004a;

    /* renamed from: b */
    public final Function1 f22005b;

    /* renamed from: c */
    public final StateProxy f22006c;

    /* renamed from: d */
    public final StateProxy f22007d;

    /* renamed from: e */
    public final StateProxy f22008e;

    /* renamed from: f */
    public final Function1 f22009f;

    public EnterPhoneViewModel$viewProxy$1(EnterPhoneViewModel enterPhoneViewModel) {
        this.f22004a = AbstractC5312j.m21604a(enterPhoneViewModel);
        this.f22005b = (Function1) enterPhoneViewModel.m69321S(enterPhoneViewModel.m69324V(enterPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel$viewProxy$1.m26661o((InterfaceC6987q) obj);
            }
        })));
        StateProxy.C21635a c21635aM69329a0 = enterPhoneViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel$viewProxy$1.m26664s((InterfaceC6987q) obj);
            }
        }, InterfaceC6987q.a.c.f22028a);
        KProperty[] kPropertyArr = f22003g;
        this.f22006c = c21635aM69329a0.provideDelegate(this, kPropertyArr[0]);
        this.f22007d = enterPhoneViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel$viewProxy$1.m26662p((InterfaceC6987q) obj);
            }
        }, null).provideDelegate(this, kPropertyArr[1]);
        this.f22008e = enterPhoneViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel$viewProxy$1.m26663r((InterfaceC6987q) obj);
            }
        }, Boolean.FALSE).provideDelegate(this, kPropertyArr[2]);
        this.f22009f = (Function1) enterPhoneViewModel.mo69294C(enterPhoneViewModel.m69324V(enterPhoneViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneViewModel$viewProxy$1.m26660m((InterfaceC6987q) obj);
            }
        })), new C17523b());
    }

    /* renamed from: m */
    public static final Function1 m26660m(InterfaceC6987q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo26616T1();
    }

    /* renamed from: o */
    public static final Function1 m26661o(InterfaceC6987q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo26617b();
    }

    /* renamed from: p */
    public static final KMutableProperty0 m26662p(final InterfaceC6987q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$viewProxy$1$inputError$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6987q) this.receiver).mo26621q();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6987q) this.receiver).mo26615J0((AbstractC3707a) obj);
            }
        };
    }

    /* renamed from: r */
    public static final KMutableProperty0 m26663r(final InterfaceC6987q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$viewProxy$1$isPhoneVerifyExecuting$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((InterfaceC6987q) this.receiver).mo26613I());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6987q) this.receiver).mo26618g0(((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: s */
    public static final KMutableProperty0 m26664s(final InterfaceC6987q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneViewModel$viewProxy$1$screenContentState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6987q) this.receiver).mo26619h();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6987q) this.receiver).mo26620m0((InterfaceC6987q.a) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: I */
    public boolean mo26613I() {
        return ((Boolean) this.f22008e.getValue(this, f22003g[2])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: J0 */
    public void mo26615J0(AbstractC3707a abstractC3707a) {
        this.f22007d.setValue(this, f22003g[1], abstractC3707a);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: T1 */
    public Function1 mo26616T1() {
        return this.f22009f;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: b */
    public Function1 mo26617b() {
        return this.f22005b;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: g0 */
    public void mo26618g0(boolean z11) {
        this.f22008e.setValue(this, f22003g[2], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f22004a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: h */
    public InterfaceC6987q.a mo26619h() {
        return (InterfaceC6987q.a) this.f22006c.getValue(this, f22003g[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: m0 */
    public void mo26620m0(InterfaceC6987q.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f22006c.setValue(this, f22003g[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: q */
    public AbstractC3707a mo26621q() {
        return (AbstractC3707a) this.f22007d.getValue(this, f22003g[1]);
    }
}
