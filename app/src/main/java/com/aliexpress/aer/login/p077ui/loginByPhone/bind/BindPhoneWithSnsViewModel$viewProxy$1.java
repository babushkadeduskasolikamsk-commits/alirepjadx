package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2;
import com.aliexpress.aer.login.p077ui.social.AbstractC6766m;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6764k;
import ji0.C17523b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class BindPhoneWithSnsViewModel$viewProxy$1 implements InterfaceC6184c2, InterfaceC6764k, InterfaceC5308f {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f20654j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BindPhoneWithSnsViewModel$viewProxy$1.class, "screenState", "getScreenState()Lcom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithSnsView$ScreenState;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC6764k f20655a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f20656b;

    /* renamed from: c */
    public final StateProxy f20657c;

    /* renamed from: d */
    public final Function2 f20658d;

    /* renamed from: e */
    public final Function1 f20659e;

    /* renamed from: f */
    public final Function0 f20660f;

    /* renamed from: g */
    public final Function0 f20661g;

    /* renamed from: h */
    public final Function1 f20662h;

    /* renamed from: i */
    public final Function1 f20663i;

    public BindPhoneWithSnsViewModel$viewProxy$1(BindPhoneWithSnsViewModel bindPhoneWithSnsViewModel) {
        this.f20655a = AbstractC6766m.m25964a(bindPhoneWithSnsViewModel);
        this.f20656b = LoadingViewKt.m21583a(bindPhoneWithSnsViewModel, false);
        this.f20657c = LoadingViewKt.m21586d(bindPhoneWithSnsViewModel, new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.g2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24601H((InterfaceC6184c2) obj);
            }
        }, InterfaceC6184c2.a.b.f20676a, null, 4, null).provideDelegate(this, f20654j[0]);
        this.f20658d = (Function2) bindPhoneWithSnsViewModel.mo69294C(bindPhoneWithSnsViewModel.m69325W(bindPhoneWithSnsViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24610x((InterfaceC6184c2) obj);
            }
        })), new C17523b());
        this.f20659e = (Function1) bindPhoneWithSnsViewModel.m69321S(bindPhoneWithSnsViewModel.m69324V(bindPhoneWithSnsViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.i2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24602I((InterfaceC6184c2) obj);
            }
        })));
        this.f20660f = (Function0) bindPhoneWithSnsViewModel.m69321S(bindPhoneWithSnsViewModel.m69323U(bindPhoneWithSnsViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.j2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24599C((InterfaceC6184c2) obj);
            }
        })));
        this.f20661g = (Function0) bindPhoneWithSnsViewModel.m69321S(bindPhoneWithSnsViewModel.m69323U(bindPhoneWithSnsViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.k2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24598A((InterfaceC6184c2) obj);
            }
        })));
        this.f20662h = (Function1) bindPhoneWithSnsViewModel.m69321S(bindPhoneWithSnsViewModel.m69324V(bindPhoneWithSnsViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.l2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24611z((InterfaceC6184c2) obj);
            }
        })));
        this.f20663i = (Function1) bindPhoneWithSnsViewModel.m69321S(bindPhoneWithSnsViewModel.m69324V(bindPhoneWithSnsViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.m2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindPhoneWithSnsViewModel$viewProxy$1.m24600G((InterfaceC6184c2) obj);
            }
        })));
    }

    /* renamed from: A */
    public static final Function0 m24598A(InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayNoNetworkError();
    }

    /* renamed from: C */
    public static final Function0 m24599C(InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayUndefinedError();
    }

    /* renamed from: G */
    public static final Function1 m24600G(InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExecuteNavigation();
    }

    /* renamed from: H */
    public static final KMutableProperty0 m24601H(final InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithSnsViewModel$viewProxy$1$screenState$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6184c2) this.receiver).getScreenState();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6184c2) this.receiver).mo24522R0((InterfaceC6184c2.a) obj);
            }
        };
    }

    /* renamed from: I */
    public static final Function1 m24602I(InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSetupView();
    }

    /* renamed from: x */
    public static final Function2 m24610x(InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getApplyTranslations();
    }

    /* renamed from: z */
    public static final Function1 m24611z(InterfaceC6184c2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayErrorMessage();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0
    /* renamed from: E0 */
    public Function1 getDisplayErrorMessage() {
        return this.f20662h;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
    /* renamed from: K0 */
    public Function3 getExecuteLoginBySocial() {
        return this.f20655a.getExecuteLoginBySocial();
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    /* renamed from: R0 */
    public void mo24522R0(InterfaceC6184c2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f20657c.setValue(this, f20654j[0], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    /* renamed from: c */
    public Function2 getApplyTranslations() {
        return this.f20658d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    /* renamed from: e1 */
    public Function1 getSetupView() {
        return this.f20659e;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
    public Function1 getExecuteNavigation() {
        return this.f20663i;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6184c2
    public InterfaceC6184c2.a getScreenState() {
        return (InterfaceC6184c2.a) this.f20657c.getValue(this, f20654j[0]);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: j */
    public Function0 getDisplayUndefinedError() {
        return this.f20660f;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6263z0, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
    /* renamed from: o */
    public Function0 getDisplayNoNetworkError() {
        return this.f20661g;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f20656b.mo19547p();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f20656b.setLoading(z11);
    }
}
