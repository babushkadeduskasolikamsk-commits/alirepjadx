package com.aliexpress.aer.notifications.onboarding.presentation.viewmodel;

import am.AbstractC0250b;
import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty;
import p820zl.InterfaceC23425a;
import summer.state.StateProxy;

/* loaded from: classes4.dex */
public final class AgreementViewModel$viewProxy$1 extends AbstractC0250b.a implements InterfaceC23425a {

    /* renamed from: d */
    public static final /* synthetic */ KProperty[] f22497d = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(AgreementViewModel$viewProxy$1.class, "screenInfo", "getScreenInfo()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", 0))};

    /* renamed from: c */
    public final StateProxy f22498c;

    public AgreementViewModel$viewProxy$1(AgreementViewModel agreementViewModel) {
        super();
        this.f22498c = agreementViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.viewmodel.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgreementViewModel$viewProxy$1.m27252d((InterfaceC23425a) obj);
            }
        }, agreementViewModel.f22493i.mo27198d()).provideDelegate(this, f22497d[0]);
    }

    /* renamed from: d */
    public static final KMutableProperty0 m27252d(final InterfaceC23425a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.notifications.onboarding.presentation.viewmodel.AgreementViewModel$viewProxy$1$screenInfo$2$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((InterfaceC23425a) this.receiver).mo27228o0();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((InterfaceC23425a) this.receiver).mo27224M((BaseNotificationsInfo) obj);
            }
        };
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: M */
    public void mo27224M(BaseNotificationsInfo baseNotificationsInfo) {
        this.f22498c.setValue(this, f22497d[0], baseNotificationsInfo);
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: o0 */
    public BaseNotificationsInfo mo27228o0() {
        return (BaseNotificationsInfo) this.f22498c.getValue(this, f22497d[0]);
    }
}
