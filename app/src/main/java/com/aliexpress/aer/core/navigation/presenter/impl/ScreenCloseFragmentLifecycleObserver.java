package com.aliexpress.aer.core.navigation.presenter.impl;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2150h;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0014²\u0006\f\u0010\u0013\u001a\u00020\u00108\nX\u008a\u0084\u0002"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/presenter/impl/ScreenCloseFragmentLifecycleObserver;", "Landroidx/lifecycle/i;", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "callback", "<init>", "(Lcom/aliexpress/aer/core/navigation/presenter/m;)V", "Landroidx/lifecycle/v;", "owner", "", "b", "(Landroidx/lifecycle/v;)V", "onDestroy", "Lcom/aliexpress/aer/core/navigation/presenter/impl/r;", "a", "Lcom/aliexpress/aer/core/navigation/presenter/impl/r;", "screenCloseCallbackViewModelFactory", "Lcom/aliexpress/aer/core/navigation/presenter/impl/q;", "Lcom/aliexpress/aer/core/navigation/presenter/impl/q;", "screenCloseCallbackViewModel", "vm", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nScreenCloseFragmentLifecycleObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCloseFragmentLifecycleObserver.kt\ncom/aliexpress/aer/core/navigation/presenter/impl/ScreenCloseFragmentLifecycleObserver\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,57:1\n106#2,15:58\n*S KotlinDebug\n*F\n+ 1 ScreenCloseFragmentLifecycleObserver.kt\ncom/aliexpress/aer/core/navigation/presenter/impl/ScreenCloseFragmentLifecycleObserver\n*L\n23#1:58,15\n*E\n"})
/* loaded from: classes4.dex */
public final class ScreenCloseFragmentLifecycleObserver implements InterfaceC2152i {

    /* renamed from: a, reason: from kotlin metadata */
    public final C5173r screenCloseCallbackViewModelFactory;

    /* renamed from: b, reason: from kotlin metadata */
    public C5172q screenCloseCallbackViewModel;

    public ScreenCloseFragmentLifecycleObserver(InterfaceC5178m interfaceC5178m) {
        this.screenCloseCallbackViewModelFactory = new C5173r(interfaceC5178m);
    }

    /* renamed from: c */
    public static final C2169q0.b m21069c(ScreenCloseFragmentLifecycleObserver screenCloseFragmentLifecycleObserver) {
        return screenCloseFragmentLifecycleObserver.screenCloseCallbackViewModelFactory;
    }

    /* renamed from: d */
    public static final C5172q m21070d(Lazy lazy) {
        return (C5172q) lazy.getValue();
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public void mo9208b(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        final Fragment fragment = (Fragment) owner;
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenCloseFragmentLifecycleObserver.m21069c(this.f17991a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.ScreenCloseFragmentLifecycleObserver$onCreate$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return fragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.ScreenCloseFragmentLifecycleObserver$onCreate$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.screenCloseCallbackViewModel = m21070d(FragmentViewModelLazyKt.m9859c(fragment, Reflection.getOrCreateKotlinClass(C5172q.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.ScreenCloseFragmentLifecycleObserver$onCreate$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.ScreenCloseFragmentLifecycleObserver$onCreate$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function0));
    }

    @Override // androidx.view.InterfaceC2152i
    public void onDestroy(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Fragment fragment = (Fragment) owner;
        if (fragment.m9613p4().isChangingConfigurations()) {
            return;
        }
        C5172q c5172q = this.screenCloseCallbackViewModel;
        if (c5172q == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        InterfaceC5178m interfaceC5178mM21103R = c5172q.m21103R();
        if (interfaceC5178mM21103R != null) {
            interfaceC5178mM21103R.mo21105a(fragment.m9543P2());
        }
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10352c(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10353d(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10354e(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10355f(this, interfaceC2178v);
    }
}
