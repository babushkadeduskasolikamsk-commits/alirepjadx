package com.aliexpress.aer.login.p077ui.snsList;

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
public final class SnsListHorizontalViewModel$viewProxy$1 implements InterfaceC6686k, InterfaceC5310h, InterfaceC5308f {

    /* renamed from: d */
    public static final /* synthetic */ KProperty[] f21423d = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SnsListHorizontalViewModel$viewProxy$1.class, "snsList", "getSnsList()Ljava/util/List;", 0))};

    /* renamed from: a */
    public final /* synthetic */ InterfaceC5310h f21424a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5308f f21425b;

    /* renamed from: c */
    public final StateProxy f21426c;

    public SnsListHorizontalViewModel$viewProxy$1(SnsListHorizontalViewModel snsListHorizontalViewModel) {
        this.f21424a = AbstractC5312j.m21604a(snsListHorizontalViewModel);
        this.f21425b = LoadingViewKt.m21584b(snsListHorizontalViewModel, false, 1, null);
        this.f21426c = snsListHorizontalViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.login.ui.snsList.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnsListHorizontalViewModel$viewProxy$1.m25770r((InterfaceC6686k) obj);
            }
        }, CollectionsKt.emptyList()).provideDelegate(this, f21423d[0]);
    }

    /* renamed from: r */
    public static final KMutableProperty0 m25770r(final InterfaceC6686k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.login.ui.snsList.SnsListHorizontalViewModel$viewProxy$1$snsList$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC6686k) this.receiver).getSnsList();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC6686k) this.receiver).setSnsList((List) obj);
            }
        };
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.f21424a.getExecuteNavigation();
    }

    @Override // com.aliexpress.aer.login.p077ui.snsList.InterfaceC6686k
    public List getSnsList() {
        return (List) this.f21426c.getValue(this, f21423d[0]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return this.f21425b.mo19547p();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.f21425b.setLoading(z11);
    }

    @Override // com.aliexpress.aer.login.p077ui.snsList.InterfaceC6686k
    public void setSnsList(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f21426c.setValue(this, f21423d[0], list);
    }
}
