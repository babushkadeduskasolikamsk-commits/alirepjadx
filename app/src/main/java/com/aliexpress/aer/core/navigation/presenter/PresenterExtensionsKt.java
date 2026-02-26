package com.aliexpress.aer.core.navigation.presenter;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2150h;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.Lifecycle;
import androidx.view.ViewModelLazy;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.impl.AbstractC5170o;
import com.aliexpress.aer.core.navigation.presenter.impl.C5171p;
import com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

/* loaded from: classes.dex */
public abstract class PresenterExtensionsKt {
    /* renamed from: c */
    public static final PresenterImpl m20977c(InterfaceC5141d interfaceC5141d) {
        while (interfaceC5141d instanceof AbstractC5176k) {
            interfaceC5141d = ((AbstractC5176k) interfaceC5141d).m21104p();
        }
        if (interfaceC5141d instanceof PresenterImpl) {
            return (PresenterImpl) interfaceC5141d;
        }
        return null;
    }

    /* renamed from: d */
    public static final InterfaceC5141d m20978d(InterfaceC5141d.a aVar, final Fragment fragment, FragmentManager fragmentManager, int i11) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Integer numValueOf = Integer.valueOf(i11);
        final Function0 function0 = null;
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(fragment.m9623t2());
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
        }
        if (numValueOf == null) {
            throw new IllegalArgumentException("Container should not be zero");
        }
        int iIntValue = numValueOf.intValue();
        Function0 function02 = new Function0() { // from class: com.aliexpress.aer.core.navigation.presenter.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PresenterExtensionsKt.m20980f();
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$from$lambda$10$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$from$lambda$10$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function03.invoke();
            }
        });
        Lazy lazyM9859c = FragmentViewModelLazyKt.m9859c(fragment, Reflection.getOrCreateKotlinClass(AbstractC5170o.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$from$lambda$10$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$from$lambda$10$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function0;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function02);
        FragmentActivity fragmentActivityM9613p4 = fragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        FragmentManager fragmentManagerM9591i2 = fragment.m9591i2();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
        AbstractC5170o abstractC5170oM20981g = m20981g(lazyM9859c);
        String name = fragment.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PresenterImpl presenterImpl = new PresenterImpl(fragmentActivityM9613p4, fragmentManager, fragmentManagerM9591i2, iIntValue, abstractC5170oM20981g, name);
        Lifecycle lifecycleMo1133U1 = fragment.mo1133U1();
        Intrinsics.checkNotNullExpressionValue(lifecycleMo1133U1, "<get-lifecycle>(...)");
        m20986l(presenterImpl, lifecycleMo1133U1);
        return presenterImpl;
    }

    /* renamed from: e */
    public static final InterfaceC5141d m20979e(InterfaceC5141d.a aVar, final FragmentActivity activity, FragmentManager fragmentManager, int i11) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        final Function0 function0 = null;
        ViewModelLazy viewModelLazy = new ViewModelLazy(Reflection.getOrCreateKotlinClass(AbstractC5170o.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$from$lambda$3$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                C2177u0 viewModelStore = activity.mo1134W();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new Function0() { // from class: com.aliexpress.aer.core.navigation.presenter.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PresenterExtensionsKt.m20982h();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$from$lambda$3$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC20042a = (AbstractC20042a) function02.invoke()) != null) {
                    return abstractC20042a;
                }
                AbstractC20042a abstractC20042aMo1137c1 = activity.mo1137c1();
                Intrinsics.checkNotNullExpressionValue(abstractC20042aMo1137c1, "this.defaultViewModelCreationExtras");
                return abstractC20042aMo1137c1;
            }
        });
        FragmentManager fragmentManagerM9661l1 = activity.m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        AbstractC5170o abstractC5170oM20983i = m20983i(viewModelLazy);
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PresenterImpl presenterImpl = new PresenterImpl(activity, fragmentManager, fragmentManagerM9661l1, i11, abstractC5170oM20983i, name);
        Lifecycle lifecycleMo1133U1 = activity.mo1133U1();
        Intrinsics.checkNotNullExpressionValue(lifecycleMo1133U1, "<get-lifecycle>(...)");
        m20986l(presenterImpl, lifecycleMo1133U1);
        return presenterImpl;
    }

    /* renamed from: f */
    public static final C2169q0.b m20980f() {
        return new C5171p();
    }

    /* renamed from: g */
    public static final AbstractC5170o m20981g(Lazy lazy) {
        return (AbstractC5170o) lazy.getValue();
    }

    /* renamed from: h */
    public static final C2169q0.b m20982h() {
        return new C5171p();
    }

    /* renamed from: i */
    public static final AbstractC5170o m20983i(Lazy lazy) {
        return (AbstractC5170o) lazy.getValue();
    }

    /* renamed from: j */
    public static final FragmentActivity m20984j(InterfaceC5141d interfaceC5141d) {
        Intrinsics.checkNotNullParameter(interfaceC5141d, "<this>");
        PresenterImpl presenterImplM20977c = m20977c(interfaceC5141d);
        if (presenterImplM20977c != null) {
            return presenterImplM20977c.m21051A();
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: k */
    public static final Context m20985k(InterfaceC5141d interfaceC5141d) {
        Intrinsics.checkNotNullParameter(interfaceC5141d, "<this>");
        return m20984j(interfaceC5141d);
    }

    /* renamed from: l */
    public static final void m20986l(final PresenterImpl presenterImpl, Lifecycle lifecycle) {
        presenterImpl.m21056F();
        lifecycle.mo10257a(new InterfaceC2152i() { // from class: com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt$initialize$1
            @Override // androidx.view.InterfaceC2152i
            /* renamed from: b */
            public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10350a(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public void onDestroy(InterfaceC2178v owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                presenterImpl.m21063y();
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
        });
    }
}
