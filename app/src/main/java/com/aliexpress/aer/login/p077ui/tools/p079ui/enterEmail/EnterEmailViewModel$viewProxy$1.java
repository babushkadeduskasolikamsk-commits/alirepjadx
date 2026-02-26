package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class EnterEmailViewModel$viewProxy$1 implements InterfaceC6943m, InterfaceC5310h, InterfaceC5308f {

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f21913e = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterEmailViewModel$viewProxy$1.class, "inputError", "getInputError()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/InputError;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f21914a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f21915b;

    /* renamed from: c */
    public final StateProxy f21916c;

    /* renamed from: d */
    public final Function1 f21917d;

    public EnterEmailViewModel$viewProxy$1(EnterEmailViewModel enterEmailViewModel) {
        this.f21914a = AbstractC5312j.m21604a(enterEmailViewModel);
        this.f21915b = LoadingViewKt.m21584b(enterEmailViewModel, false, 1, null);
        this.f21916c = enterEmailViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailViewModel$viewProxy$1.m26517s((InterfaceC6943m) obj);
            }
        }, null).provideDelegate(this, f21913e[0]);
        this.f21917d = (Function1) enterEmailViewModel.m69321S(enterEmailViewModel.m69324V(enterEmailViewModel.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterEmailViewModel$viewProxy$1.m26518w((InterfaceC6943m) obj);
            }
        })));
    }

    /* renamed from: s */
    public static final KMutableProperty0 m26517s(final InterfaceC6943m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailViewModel$viewProxy$1$inputError$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6943m) this.receiver).mo26494q();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6943m) this.receiver).mo26493k1((AbstractC6948r) obj);
            }
        };
    }

    /* renamed from: w */
    public static final Function1 m26518w(InterfaceC6943m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo26492d();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.InterfaceC6943m
    /* renamed from: d */
    public Function1 mo26492d() {
        return this.f21917d;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f21914a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.InterfaceC6943m
    /* renamed from: k1 */
    public void mo26493k1(AbstractC6948r abstractC6948r) {
        this.f21916c.setValue(this, f21913e[0], abstractC6948r);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f21915b.mo19547p();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.InterfaceC6943m
    /* renamed from: q */
    public AbstractC6948r mo26494q() {
        return (AbstractC6948r) this.f21916c.getValue(this, f21913e[0]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f21915b.setLoading(z11);
    }
}
