package com.aliexpress.aer.change.p068ui.chooseVerificationMethod;

import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import com.aliexpress.aer.core.utils.summer.InterfaceC5308f;
import com.aliexpress.aer.core.utils.summer.InterfaceC5310h;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class ChooseVerificationMethodViewModel$viewProxy$1 implements InterfaceC4670l, InterfaceC5310h, InterfaceC5308f {

    /* renamed from: e */
    public static final /* synthetic */ KProperty[] f16914e = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ChooseVerificationMethodViewModel$viewProxy$1.class, "verificationFlows", "getVerificationFlows()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ChooseVerificationMethodViewModel$viewProxy$1.class, "error", "getError()Ljava/lang/String;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f16915a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f16916b;

    /* renamed from: c */
    public final StateProxy f16917c;

    /* renamed from: d */
    public final StateProxy f16918d;

    public ChooseVerificationMethodViewModel$viewProxy$1(ChooseVerificationMethodViewModel chooseVerificationMethodViewModel) {
        this.f16915a = AbstractC5312j.m21604a(chooseVerificationMethodViewModel);
        this.f16916b = LoadingViewKt.m21584b(chooseVerificationMethodViewModel, false, 1, null);
        StateProxy.C21635a c21635aM69329a0 = chooseVerificationMethodViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodViewModel$viewProxy$1.m19577w((InterfaceC4670l) obj);
            }
        }, null);
        KProperty[] kPropertyArr = f16914e;
        this.f16917c = c21635aM69329a0.provideDelegate(this, kPropertyArr[0]);
        this.f16918d = chooseVerificationMethodViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChooseVerificationMethodViewModel$viewProxy$1.m19576s((InterfaceC4670l) obj);
            }
        }, null).provideDelegate(this, kPropertyArr[1]);
    }

    /* renamed from: s */
    public static final KMutableProperty0 m19576s(final InterfaceC4670l it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$viewProxy$1$error$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC4670l) this.receiver).mo19549u();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC4670l) this.receiver).mo19545T((String) obj);
            }
        };
    }

    /* renamed from: w */
    public static final KMutableProperty0 m19577w(final InterfaceC4670l it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$viewProxy$1$verificationFlows$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC4670l) this.receiver).mo19548q1();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC4670l) this.receiver).mo19546U0((List) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: T */
    public void mo19545T(String str) {
        this.f16918d.setValue(this, f16914e[1], str);
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: U0 */
    public void mo19546U0(List list) {
        this.f16917c.setValue(this, f16914e[0], list);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f16915a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f16916b.mo19547p();
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: q1 */
    public List mo19548q1() {
        return (List) this.f16917c.getValue(this, f16914e[0]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f16916b.setLoading(z11);
    }

    @Override // com.aliexpress.aer.change.p068ui.chooseVerificationMethod.InterfaceC4670l
    /* renamed from: u */
    public String mo19549u() {
        return (String) this.f16918d.getValue(this, f16914e[1]);
    }
}
