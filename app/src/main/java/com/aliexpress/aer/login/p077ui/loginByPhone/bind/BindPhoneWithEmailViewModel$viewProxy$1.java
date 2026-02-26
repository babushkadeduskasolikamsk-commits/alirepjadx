package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel;
import com.aliexpress.aer.login.p077ui.loginByEmail.C5881a;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j;
import com.aliexpress.aer.login.p077ui.loginByEmail.PasswordValidationError;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0;
import ji0.C17523b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class BindPhoneWithEmailViewModel$viewProxy$1 implements InterfaceC6222m0, InterfaceC5971j {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f20581j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithEmailViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ BaseLoginByEmailViewModel.BaseViewProxy f20582a;

    /* renamed from: b */
    public final StateProxy f20583b;

    /* renamed from: c */
    public final Function1 f20584c;

    /* renamed from: d */
    public final Function1 f20585d;

    /* renamed from: e */
    public final Function2 f20586e;

    /* renamed from: f */
    public final Function0 f20587f;

    /* renamed from: g */
    public final Function0 f20588g;

    /* renamed from: h */
    public final Function1 f20589h;

    /* renamed from: i */
    public final Function1 f20590i;

    public BindPhoneWithEmailViewModel$viewProxy$1(BindPhoneWithEmailViewModel bindPhoneWithEmailViewModel) {
        this.f20582a = new BaseLoginByEmailViewModel.BaseViewProxy();
        this.f20583b = LoadingViewKt.m21586d(bindPhoneWithEmailViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24473L((InterfaceC6222m0) obj);
            }
        }, InterfaceC6222m0.a.b.f20713a, null, 4, null).provideDelegate(this, f20581j[0]);
        this.f20584c = (Function1) bindPhoneWithEmailViewModel.mo69294C(bindPhoneWithEmailViewModel.m69324V(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24482z((InterfaceC6222m0) obj);
            }
        })), new C17523b());
        this.f20585d = (Function1) bindPhoneWithEmailViewModel.m69321S(bindPhoneWithEmailViewModel.m69324V(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24468C((InterfaceC6222m0) obj);
            }
        })));
        this.f20586e = (Function2) bindPhoneWithEmailViewModel.m69321S(bindPhoneWithEmailViewModel.m69325W(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24467A((InterfaceC6222m0) obj);
            }
        })));
        this.f20587f = (Function0) bindPhoneWithEmailViewModel.m69321S(bindPhoneWithEmailViewModel.m69323U(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24471I((InterfaceC6222m0) obj);
            }
        })));
        this.f20588g = (Function0) bindPhoneWithEmailViewModel.m69321S(bindPhoneWithEmailViewModel.m69323U(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24470H((InterfaceC6222m0) obj);
            }
        })));
        this.f20589h = (Function1) bindPhoneWithEmailViewModel.m69321S(bindPhoneWithEmailViewModel.m69324V(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24469G((InterfaceC6222m0) obj);
            }
        })));
        this.f20590i = (Function1) bindPhoneWithEmailViewModel.m69321S(bindPhoneWithEmailViewModel.m69324V(bindPhoneWithEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.w0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithEmailViewModel$viewProxy$1.m24472K((InterfaceC6222m0) obj);
            }
        })));
    }

    /* renamed from: A */
    public static final Function2 m24467A(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayCredentials();
    }

    /* renamed from: C */
    public static final Function1 m24468C(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayEmail();
    }

    /* renamed from: G */
    public static final Function1 m24469G(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayErrorMessage();
    }

    /* renamed from: H */
    public static final Function0 m24470H(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayNoNetworkError();
    }

    /* renamed from: I */
    public static final Function0 m24471I(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayUndefinedError();
    }

    /* renamed from: K */
    public static final Function1 m24472K(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExecuteNavigation();
    }

    /* renamed from: L */
    public static final KMutableProperty0 m24473L(final InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6222m0) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6222m0) this.receiver).mo24392X0((InterfaceC6222m0.a) obj);
            }
        };
    }

    /* renamed from: z */
    public static final Function1 m24482z(InterfaceC6222m0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyTranslations();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: B1 */
    public void mo23560B1(PasswordValidationError passwordValidationError) {
        this.f20582a.mo23560B1(passwordValidationError);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: C1 */
    public Function2 getDisplayCredentials() {
        return this.f20586e;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0
    /* renamed from: E0 */
    public Function1 getDisplayErrorMessage() {
        return this.f20589h;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: F */
    public Function0 getDisplayAccountBlocked() {
        return this.f20582a.getDisplayAccountBlocked();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: J */
    public PasswordValidationError mo23562J() {
        return this.f20582a.mo23562J();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: T0 */
    public Function1 getDisplayEmail() {
        return this.f20585d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: X0 */
    public void mo24392X0(InterfaceC6222m0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20583b.setValue(this, f20581j[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: Y */
    public C5881a mo23563Y() {
        return this.f20582a.mo23563Y();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    /* renamed from: c */
    public Function1 getApplyTranslations() {
        return this.f20584c;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f20590i;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6222m0
    public InterfaceC6222m0.a getScreenState() {
        return (InterfaceC6222m0.a) this.f20583b.getValue(this, f20581j[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j */
    public Function0 getDisplayUndefinedError() {
        return this.f20587f;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: k0 */
    public Function2 mo23565k0() {
        return this.f20582a.mo23565k0();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o */
    public Function0 getDisplayNoNetworkError() {
        return this.f20588g;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f20582a.mo19547p();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5971j
    /* renamed from: s0 */
    public void mo23567s0(C5881a c5881a) {
        this.f20582a.mo23567s0(c5881a);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f20582a.setLoading(z11);
    }
}
