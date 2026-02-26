package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC0472t;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.OnBackPressedDispatcher;
import cl.InterfaceC3711e;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p040bl.C3423l;
import p040bl.C3424m;
import p040bl.InterfaceC3414c;
import p040bl.InterfaceC3425n;
import p483p3.AbstractC20042a;
import p649uj.AbstractC22255g;

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR2\u0010!\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r0\u001c\u0012\u0004\u0012\u00020\r0\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeFragment;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeFragment;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/z;", "Lbl/n;", "<init>", "()V", "", "s", "()Z", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModel;", "P0", "Lkotlin/Lazy;", "W5", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModel;", "viewModel", "Lbl/c;", "Q0", "Lkotlin/properties/ReadOnlyProperty;", "V5", "()Lbl/c;", "navigator", "Lkotlin/Function1;", "R0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "Lkotlin/Function0;", "S0", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "onBack", "T0", "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nConfirmCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmCodeFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 NavigatorRegistry.kt\ncom/aliexpress/aer/login/ui/tools/navigation/NavigatorRegistryKt\n*L\n1#1,70:1\n106#2,15:71\n50#3:86\n*S KotlinDebug\n*F\n+ 1 ConfirmCodeFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeFragment\n*L\n16#1:71,15\n18#1:86\n*E\n"})
/* loaded from: classes4.dex */
public final class ConfirmCodeFragment extends BaseConfirmCodeFragment implements InterfaceC6824z, InterfaceC3425n {

    /* renamed from: P0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final ReadOnlyProperty navigator;

    /* renamed from: R0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: S0, reason: from kotlin metadata */
    public final Function0 onBack;

    /* renamed from: U0 */
    public static final /* synthetic */ KProperty[] f21625U0 = {Reflection.property1(new PropertyReference1Impl(ConfirmCodeFragment.class, "navigator", "getNavigator()Lcom/aliexpress/aer/login/ui/tools/navigation/ConfirmCodeNavigator;", 0))};

    /* renamed from: T0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ConfirmCodeFragment m26107a(ConfirmCodeConfig config, InterfaceC3414c navigator) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            C3424m.f11988a.m15283d(navigator);
            ConfirmCodeFragment confirmCodeFragment = new ConfirmCodeFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("confirm_code_config", config);
            confirmCodeFragment.m9642z4(bundle);
            return confirmCodeFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeFragment$b */
    public static final class C6783b extends AbstractC0472t {
        public C6783b() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            ConfirmCodeFragment.this.mo19401G5().m26127o();
        }
    }

    public ConfirmCodeFragment() {
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFragment.m26103Z5(this.f21673a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(ConfirmCodeViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeFragment$special$$inlined$viewModels$default$4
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
        }, function0);
        this.navigator = new C3423l(InterfaceC3414c.class);
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConfirmCodeFragment.m26100U5(this.f21674a, (Function1) obj);
            }
        };
        this.onBack = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFragment.m26101X5(this.f21675a);
            }
        };
    }

    /* renamed from: U5 */
    public static final Unit m26100U5(ConfirmCodeFragment confirmCodeFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(confirmCodeFragment.m26104V5());
        return Unit.INSTANCE;
    }

    /* renamed from: X5 */
    public static final Unit m26101X5(ConfirmCodeFragment confirmCodeFragment) {
        FragmentManager fragmentManagerM9661l1;
        FragmentActivity fragmentActivityM9576d2 = confirmCodeFragment.m9576d2();
        if (fragmentActivityM9576d2 != null && (fragmentManagerM9661l1 = fragmentActivityM9576d2.m9661l1()) != null) {
            if (fragmentManagerM9661l1.m9817z0() > 1) {
                fragmentManagerM9661l1.m9772i1();
            } else {
                FragmentActivity fragmentActivityM9576d22 = confirmCodeFragment.m9576d2();
                if (fragmentActivityM9576d22 != null) {
                    fragmentActivityM9576d22.finish();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: Y5 */
    public static final void m26102Y5(ConfirmCodeFragment confirmCodeFragment, View view) {
        ConfirmCodeAnalytics analytics = confirmCodeFragment.m26030E5().getAnalytics();
        if (analytics != null) {
            analytics.mo19578b();
        }
        confirmCodeFragment.mo19401G5().m26127o();
    }

    /* renamed from: Z5 */
    public static final C2169q0.b m26103Z5(ConfirmCodeFragment confirmCodeFragment) {
        return confirmCodeFragment.m26030E5().getViewModelFactory();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeFragment, com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        ViewGroup viewGroupMo16024u;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m26028D5().f66898h.setLeftButtonOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCode.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmCodeFragment.m26102Y5(this.f21676a, view2);
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C6783b());
        LayoutInflater.Factory factoryM9576d2 = m9576d2();
        InterfaceC3711e interfaceC3711e = factoryM9576d2 instanceof InterfaceC3711e ? (InterfaceC3711e) factoryM9576d2 : null;
        if (interfaceC3711e == null || (viewGroupMo16024u = interfaceC3711e.mo16024u()) == null) {
            return;
        }
        AbstractC22255g.m70901a(viewGroupMo16024u);
    }

    /* renamed from: V5 */
    public final InterfaceC3414c m26104V5() {
        return (InterfaceC3414c) this.navigator.getValue(this, f21625U0[0]);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: W5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ConfirmCodeViewModel mo19403j5() {
        return (ConfirmCodeViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.InterfaceC6824z
    /* renamed from: g, reason: from getter */
    public Function0 getOnBack() {
        return this.onBack;
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // p040bl.InterfaceC3425n
    /* renamed from: s */
    public boolean mo15284s() {
        return true;
    }
}
