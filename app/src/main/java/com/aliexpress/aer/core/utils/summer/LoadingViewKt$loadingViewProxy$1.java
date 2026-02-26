package com.aliexpress.aer.core.utils.summer;

import ck.AbstractC3706a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class LoadingViewKt$loadingViewProxy$1 implements InterfaceC5308f {

    /* renamed from: b */
    public static final /* synthetic */ KProperty[] f18362b = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LoadingViewKt$loadingViewProxy$1.class, "isLoading", "isLoading()Z", 0))};

    /* renamed from: a */
    public final StateProxy f18363a;

    public LoadingViewKt$loadingViewProxy$1(AbstractC3706a abstractC3706a, boolean z11) {
        this.f18363a = abstractC3706a.m69329a0(new Function1() { // from class: com.aliexpress.aer.core.utils.summer.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoadingViewKt$loadingViewProxy$1.m21593h((InterfaceC5308f) obj);
            }
        }, Boolean.valueOf(z11)).provideDelegate(this, f18362b[0]);
    }

    /* renamed from: h */
    public static final KMutableProperty0 m21593h(final InterfaceC5308f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.core.utils.summer.LoadingViewKt$loadingViewProxy$1$isLoading$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((InterfaceC5308f) this.receiver).mo19547p());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC5308f) this.receiver).setLoading(((Boolean) obj).booleanValue());
            }
        };
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.f18363a.getValue(this, f18362b[0])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f18363a.setValue(this, f18362b[0], Boolean.valueOf(z11));
    }
}
