package com.aliexpress.aer.notifications.permission.presentation.viewmodel;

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
public final class PermissionViewModel$viewProxy$1 extends AbstractC0250b.a implements InterfaceC23425a {

    /* renamed from: d */
    public static final /* synthetic */ KProperty[] f22531d = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(PermissionViewModel$viewProxy$1.class, "screenInfo", "getScreenInfo()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", 0))};

    /* renamed from: c */
    public final StateProxy f22532c;

    public PermissionViewModel$viewProxy$1(PermissionViewModel permissionViewModel) {
        super();
        this.f22532c = permissionViewModel.m69329a0(new Function1() { // from class: com.aliexpress.aer.notifications.permission.presentation.viewmodel.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PermissionViewModel$viewProxy$1.m27314d((InterfaceC23425a) obj);
            }
        }, permissionViewModel.f22528h.mo27198d()).provideDelegate(this, f22531d[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final KMutableProperty0 m27314d(final InterfaceC23425a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MutablePropertyReference0Impl(it) { // from class: com.aliexpress.aer.notifications.permission.presentation.viewmodel.PermissionViewModel$viewProxy$1$screenInfo$2$1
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
        this.f22532c.setValue(this, f22531d[0], baseNotificationsInfo);
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: o0 */
    public BaseNotificationsInfo mo27228o0() {
        return (BaseNotificationsInfo) this.f22532c.getValue(this, f22531d[0]);
    }
}
