package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6289a;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.AbstractC6327m1;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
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
public final class LoginByPhoneConfirmViewModel$viewProxy$1 implements InterfaceC6335q0, InterfaceC6457p {

    /* renamed from: l */
    public static final /* synthetic */ KProperty[] f20822l = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmView$ScreenState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmViewModel$viewProxy$1.class, "codeInputState", "getCodeInputState()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/CodeInputState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmViewModel$viewProxy$1.class, "requestCodeAgainState", "getRequestCodeAgainState()Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/TimerState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmViewModel$viewProxy$1.class, "resendChannels", "getResendChannels()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmViewModel$viewProxy$1.class, "codeLength", "getCodeLength()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoginByPhoneConfirmViewModel$viewProxy$1.class, "channel", "getChannel()Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC6457p f20823a;

    /* renamed from: b */
    public final StateProxy f20824b;

    /* renamed from: c */
    public final StateProxy f20825c;

    /* renamed from: d */
    public final StateProxy f20826d;

    /* renamed from: e */
    public final StateProxy f20827e;

    /* renamed from: f */
    public final StateProxy f20828f;

    /* renamed from: g */
    public final StateProxy f20829g;

    /* renamed from: h */
    public final Function1 f20830h;

    /* renamed from: i */
    public final Function1 f20831i;

    /* renamed from: j */
    public final Function0 f20832j;

    /* renamed from: k */
    public final Function0 f20833k;

    public LoginByPhoneConfirmViewModel$viewProxy$1(LoginByPhoneConfirmViewModel loginByPhoneConfirmViewModel) {
        this.f20823a = AbstractC6527r.m25380a(loginByPhoneConfirmViewModel);
        StateProxy.C21635a c21635aM21586d = LoadingViewKt.m21586d(loginByPhoneConfirmViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24875I((InterfaceC6335q0) obj);
            }
        }, InterfaceC6335q0.a.b.f20884a, null, 4, null);
        KProperty[] kPropertyArr = f20822l;
        this.f20824b = c21635aM21586d.provideDelegate(this, kPropertyArr[0]);
        this.f20825c = loginByPhoneConfirmViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.b1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24890z((InterfaceC6335q0) obj);
            }
        }, AbstractC6289a.a.f20834a).provideDelegate(this, kPropertyArr[1]);
        this.f20826d = loginByPhoneConfirmViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24873G((InterfaceC6335q0) obj);
            }
        }, AbstractC6327m1.a.f20867a).provideDelegate(this, kPropertyArr[2]);
        this.f20827e = loginByPhoneConfirmViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.d1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24874H((InterfaceC6335q0) obj);
            }
        }, CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[3]);
        this.f20828f = loginByPhoneConfirmViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.e1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24871A((InterfaceC6335q0) obj);
            }
        }, 6).provideDelegate(this, kPropertyArr[4]);
        this.f20829g = loginByPhoneConfirmViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24888w((InterfaceC6335q0) obj);
            }
        }, LoginVerificationChannel.CALL).provideDelegate(this, kPropertyArr[5]);
        this.f20830h = (Function1) loginByPhoneConfirmViewModel.mo69294C(loginByPhoneConfirmViewModel.m69324V(loginByPhoneConfirmViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24887v((InterfaceC6335q0) obj);
            }
        })), new C17523b());
        this.f20831i = (Function1) loginByPhoneConfirmViewModel.m69321S(loginByPhoneConfirmViewModel.m69324V(loginByPhoneConfirmViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.h1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24872C((InterfaceC6335q0) obj);
            }
        })));
        this.f20832j = (Function0) loginByPhoneConfirmViewModel.m69321S(loginByPhoneConfirmViewModel.m69323U(loginByPhoneConfirmViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24889x((InterfaceC6335q0) obj);
            }
        })));
        this.f20833k = (Function0) loginByPhoneConfirmViewModel.m69322T(loginByPhoneConfirmViewModel.m69323U(loginByPhoneConfirmViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginByPhoneConfirmViewModel$viewProxy$1.m24876K((InterfaceC6335q0) obj);
            }
        })));
    }

    /* renamed from: A */
    public static final KMutableProperty0 m24871A(final InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$viewProxy$1$codeLength$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Integer.valueOf(((InterfaceC6335q0) this.receiver).mo24697O());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6335q0) this.receiver).mo24704n0(((Number) obj).intValue());
            }
        };
    }

    /* renamed from: C */
    public static final Function1 m24872C(InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayUndefinedError();
    }

    /* renamed from: G */
    public static final KMutableProperty0 m24873G(final InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$viewProxy$1$requestCodeAgainState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6335q0) this.receiver).mo24691E();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6335q0) this.receiver).mo24699P((AbstractC6327m1) obj);
            }
        };
    }

    /* renamed from: H */
    public static final KMutableProperty0 m24874H(final InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$viewProxy$1$resendChannels$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6335q0) this.receiver).mo24706u0();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6335q0) this.receiver).mo24700U((List) obj);
            }
        };
    }

    /* renamed from: I */
    public static final KMutableProperty0 m24875I(final InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6335q0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6335q0) this.receiver).mo24695N((InterfaceC6335q0.a) obj);
            }
        };
    }

    /* renamed from: K */
    public static final Function0 m24876K(InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getShowKeyboard();
    }

    /* renamed from: v */
    public static final Function1 m24887v(InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyTranslations();
    }

    /* renamed from: w */
    public static final KMutableProperty0 m24888w(final InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$viewProxy$1$channel$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6335q0) this.receiver).mo24702e();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6335q0) this.receiver).mo24694L1((LoginVerificationChannel) obj);
            }
        };
    }

    /* renamed from: x */
    public static final Function0 m24889x(InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getClearCode();
    }

    /* renamed from: z */
    public static final KMutableProperty0 m24890z(final InterfaceC6335q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$viewProxy$1$codeInputState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6335q0) this.receiver).mo24705r();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6335q0) this.receiver).mo24692I1((AbstractC6289a) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: D */
    public Function0 getShowKeyboard() {
        return this.f20833k;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: E */
    public AbstractC6327m1 mo24691E() {
        return (AbstractC6327m1) this.f20826d.getValue(this, f20822l[2]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: I1 */
    public void mo24692I1(AbstractC6289a abstractC6289a) {
        Intrinsics.checkNotNullParameter(abstractC6289a, "<set-?>");
        this.f20825c.setValue(this, f20822l[1], abstractC6289a);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: L1 */
    public void mo24694L1(LoginVerificationChannel loginVerificationChannel) {
        Intrinsics.checkNotNullParameter(loginVerificationChannel, "<set-?>");
        this.f20829g.setValue(this, f20822l[5], loginVerificationChannel);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: N */
    public void mo24695N(InterfaceC6335q0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20824b.setValue(this, f20822l[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: O */
    public int mo24697O() {
        return ((Number) this.f20828f.getValue(this, f20822l[4])).intValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: P */
    public void mo24699P(AbstractC6327m1 abstractC6327m1) {
        Intrinsics.checkNotNullParameter(abstractC6327m1, "<set-?>");
        this.f20826d.setValue(this, f20822l[2], abstractC6327m1);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: U */
    public void mo24700U(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f20827e.setValue(this, f20822l[3], list);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: c */
    public Function1 getApplyTranslations() {
        return this.f20830h;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: e */
    public LoginVerificationChannel mo24702e() {
        return (LoginVerificationChannel) this.f20829g.getValue(this, f20822l[5]);
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f20823a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    public InterfaceC6335q0.a getScreenState() {
        return (InterfaceC6335q0.a) this.f20824b.getValue(this, f20822l[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: j */
    public Function1 getDisplayUndefinedError() {
        return this.f20831i;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: n0 */
    public void mo24704n0(int i11) {
        this.f20828f.setValue(this, f20822l[4], Integer.valueOf(i11));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: r */
    public AbstractC6289a mo24705r() {
        return (AbstractC6289a) this.f20825c.getValue(this, f20822l[1]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: u0 */
    public List mo24706u0() {
        return (List) this.f20827e.getValue(this, f20822l[3]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6335q0
    /* renamed from: y */
    public Function0 getClearCode() {
        return this.f20832j;
    }
}
