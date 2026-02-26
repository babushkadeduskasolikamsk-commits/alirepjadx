package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class CreateNewPasswordV2ViewModel$viewProxy$1 implements InterfaceC6903s, InterfaceC5310h, InterfaceC5308f {

    /* renamed from: g */
    public static final /* synthetic */ KProperty[] f21793g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2ViewModel$viewProxy$1.class, "isPasswordDoNotMatchErrorVisible", "isPasswordDoNotMatchErrorVisible()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2ViewModel$viewProxy$1.class, "isButtonEnabled", "isButtonEnabled()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(CreateNewPasswordV2ViewModel$viewProxy$1.class, "passwordValidationResult", "getPasswordValidationResult()Ljava/util/List;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f21794a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f21795b;

    /* renamed from: c */
    public final StateProxy f21796c;

    /* renamed from: d */
    public final StateProxy f21797d;

    /* renamed from: e */
    public final StateProxy f21798e;

    /* renamed from: f */
    public final Function1 f21799f;

    public CreateNewPasswordV2ViewModel$viewProxy$1(CreateNewPasswordV2ViewModel createNewPasswordV2ViewModel) {
        this.f21794a = AbstractC5312j.m21604a(createNewPasswordV2ViewModel);
        this.f21795b = LoadingViewKt.m21584b(createNewPasswordV2ViewModel, false, 1, null);
        Function1 function1 = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2ViewModel$viewProxy$1.m26345D((InterfaceC6903s) obj);
            }
        };
        Boolean bool = Boolean.FALSE;
        StateProxy.C21635a c21635aM69329a0 = createNewPasswordV2ViewModel.m69329a0(function1, bool);
        KProperty[] kPropertyArr = f21793g;
        this.f21796c = c21635aM69329a0.provideDelegate(this, kPropertyArr[0]);
        this.f21797d = createNewPasswordV2ViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2ViewModel$viewProxy$1.m26344C((InterfaceC6903s) obj);
            }
        }, bool).provideDelegate(this, kPropertyArr[1]);
        this.f21798e = createNewPasswordV2ViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2ViewModel$viewProxy$1.m26346E((InterfaceC6903s) obj);
            }
        }, CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[2]);
        this.f21799f = (Function1) createNewPasswordV2ViewModel.m69321S(createNewPasswordV2ViewModel.m69324V(createNewPasswordV2ViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateNewPasswordV2ViewModel$viewProxy$1.m26351y((InterfaceC6903s) obj);
            }
        })));
    }

    /* renamed from: C */
    public static final KMutableProperty0 m26344C(final InterfaceC6903s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$viewProxy$1$isButtonEnabled$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((InterfaceC6903s) this.receiver).mo26316p1());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6903s) this.receiver).mo26314f1(((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: D */
    public static final KMutableProperty0 m26345D(final InterfaceC6903s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$viewProxy$1$isPasswordDoNotMatchErrorVisible$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((InterfaceC6903s) this.receiver).mo26309F0());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6903s) this.receiver).mo26311K1(((Boolean) obj).booleanValue());
            }
        };
    }

    /* renamed from: E */
    public static final KMutableProperty0 m26346E(final InterfaceC6903s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.CreateNewPasswordV2ViewModel$viewProxy$1$passwordValidationResult$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6903s) this.receiver).mo26315o1();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6903s) this.receiver).mo26313b0((List) obj);
            }
        };
    }

    /* renamed from: y */
    public static final Function1 m26351y(InterfaceC6903s it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayToastError();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: F0 */
    public boolean mo26309F0() {
        return ((Boolean) this.f21796c.getValue(this, f21793g[0])).booleanValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: K1 */
    public void mo26311K1(boolean z11) {
        this.f21796c.setValue(this, f21793g[0], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: b */
    public Function1 getDisplayToastError() {
        return this.f21799f;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: b0 */
    public void mo26313b0(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f21798e.setValue(this, f21793g[2], list);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: f1 */
    public void mo26314f1(boolean z11) {
        this.f21797d.setValue(this, f21793g[1], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f21794a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: o1 */
    public List mo26315o1() {
        return (List) this.f21798e.getValue(this, f21793g[2]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f21795b.mo19547p();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.InterfaceC6903s
    /* renamed from: p1 */
    public boolean mo26316p1() {
        return ((Boolean) this.f21797d.getValue(this, f21793g[1])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f21795b.setLoading(z11);
    }
}
