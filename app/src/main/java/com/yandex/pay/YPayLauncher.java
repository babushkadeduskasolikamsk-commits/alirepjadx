package com.yandex.pay;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import androidx.view.LifecycleCoroutineScope;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import androidx.view.result.InterfaceC0465b;
import com.yandex.pay.core.analytics.api.crashmetrica.MerchantCallback;
import e80.InterfaceC14185b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

/* loaded from: classes3.dex */
public final class YPayLauncher {

    /* renamed from: a */
    public final InterfaceC13784u f40135a;

    /* renamed from: b */
    public final LifecycleCoroutineScope f40136b;

    /* renamed from: c */
    public final C13439a f40137c;

    /* renamed from: d */
    public final AbstractC0467d f40138d;

    public YPayLauncher(InterfaceC0465b interfaceC0465b, Lazy lazy, InterfaceC13784u interfaceC13784u, LifecycleCoroutineScope lifecycleCoroutineScope) {
        this.f40135a = interfaceC13784u;
        this.f40136b = lifecycleCoroutineScope;
        C13439a c13439a = new C13439a(lazy);
        this.f40137c = c13439a;
        this.f40138d = interfaceC0465b.mo1131M0(c13439a, new InterfaceC0464a() { // from class: com.yandex.pay.s
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                YPayLauncher.m47903d(this.f41085a, (YPayResult) obj);
            }
        });
    }

    /* renamed from: d */
    public static final void m47903d(YPayLauncher this$0, YPayResult it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.m47906f(it);
    }

    /* renamed from: g */
    public static final Unit m47904g(YPayLauncher this$0, YPayResult yPayResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(yPayResult, "$yPayResult");
        this$0.f40135a.mo29022a(yPayResult);
        return Unit.INSTANCE;
    }

    /* renamed from: e */
    public void m47905e(C13781r yPayContractParams) {
        Intrinsics.checkNotNullParameter(yPayContractParams, "yPayContractParams");
        InterfaceC13752i interfaceC13752iM49002b = yPayContractParams.m49002b();
        InterfaceC14185b interfaceC14185b = interfaceC13752iM49002b instanceof InterfaceC14185b ? (InterfaceC14185b) interfaceC13752iM49002b : null;
        if ((interfaceC14185b != null ? interfaceC14185b.mo48904b() : null) != null) {
            this.f40138d.m1256a(yPayContractParams);
        } else {
            AbstractC18431j.m59116d(this.f40136b, C18527z0.m59437b(), null, new YPayLauncher$launch$1(interfaceC14185b, this, yPayContractParams, null), 2, null);
        }
    }

    /* renamed from: f */
    public void m47906f(final YPayResult yPayResult) {
        Intrinsics.checkNotNullParameter(yPayResult, "yPayResult");
        new MerchantCallback(new Function0() { // from class: com.yandex.pay.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return YPayLauncher.m47904g(this.f41086a, yPayResult);
            }
        });
    }

    public YPayLauncher(final Fragment activityResultCaller, InterfaceC13784u paymentProcessCallback) {
        Intrinsics.checkNotNullParameter(activityResultCaller, "activityResultCaller");
        Intrinsics.checkNotNullParameter(paymentProcessCallback, "paymentProcessCallback");
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.yandex.pay.YPayLauncher$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return activityResultCaller;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.yandex.pay.YPayLauncher$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function0.invoke();
            }
        });
        final Function0 function02 = null;
        this(activityResultCaller, FragmentViewModelLazyKt.m9859c(activityResultCaller, Reflection.getOrCreateKotlinClass(C13785v.class), new Function0<C2177u0>() { // from class: com.yandex.pay.YPayLauncher$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.yandex.pay.YPayLauncher$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function03 = function02;
                if (function03 != null && (abstractC20042a = (AbstractC20042a) function03.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, new Function0<C2169q0.b>() { // from class: com.yandex.pay.YPayLauncher$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2169q0.b invoke() {
                C2169q0.b bVarMo1136b1;
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                if (interfaceC2164o != null && (bVarMo1136b1 = interfaceC2164o.mo1136b1()) != null) {
                    return bVarMo1136b1;
                }
                C2169q0.b defaultViewModelProviderFactory = activityResultCaller.mo1136b1();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }), paymentProcessCallback, AbstractC2180w.m10425a(activityResultCaller));
    }
}
