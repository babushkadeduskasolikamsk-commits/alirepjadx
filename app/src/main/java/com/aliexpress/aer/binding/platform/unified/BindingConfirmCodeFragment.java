package com.aliexpress.aer.binding.platform.unified;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeFragment;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md.AbstractC19102b;
import md.InterfaceC19101a;
import org.jetbrains.annotations.NotNull;
import p430nd.InterfaceC19429b;
import p483p3.AbstractC20042a;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001b\u0010\n\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR2\u0010\u0012\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0004\u0012\u00020\r0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/binding/platform/unified/BindingConfirmCodeFragment;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeFragment;", "Lmd/a;", "<init>", "()V", "Lmd/b;", "P0", "Lkotlin/Lazy;", "T5", "()Lmd/b;", "viewModel", "Lkotlin/Function1;", "Lnd/a;", "", "Q0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "R0", "a", "module-binding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBindingConfirmCodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindingConfirmCodeFragment.kt\ncom/aliexpress/aer/binding/platform/unified/BindingConfirmCodeFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,32:1\n106#2,15:33\n*S KotlinDebug\n*F\n+ 1 BindingConfirmCodeFragment.kt\ncom/aliexpress/aer/binding/platform/unified/BindingConfirmCodeFragment\n*L\n15#1:33,15\n*E\n"})
/* loaded from: classes4.dex */
public final class BindingConfirmCodeFragment extends BaseConfirmCodeFragment implements InterfaceC19101a {

    /* renamed from: R0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: P0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: Q0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BindingConfirmCodeFragment m19404a(ConfirmCodeConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            Bundle bundle = new Bundle();
            bundle.putParcelable("confirm_code_config", config);
            BindingConfirmCodeFragment bindingConfirmCodeFragment = new BindingConfirmCodeFragment();
            bindingConfirmCodeFragment.m9642z4(bundle);
            return bindingConfirmCodeFragment;
        }

        public Companion() {
        }
    }

    public BindingConfirmCodeFragment() {
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.binding.platform.unified.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindingConfirmCodeFragment.m19400U5(this.f16849a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(AbstractC19102b.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.binding.platform.unified.BindingConfirmCodeFragment$special$$inlined$viewModels$default$4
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
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.binding.platform.unified.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindingConfirmCodeFragment.m19399S5(this.f16850a, (Function1) obj);
            }
        };
    }

    /* renamed from: S5 */
    public static final Unit m19399S5(BindingConfirmCodeFragment bindingConfirmCodeFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        LayoutInflater.Factory factoryM9576d2 = bindingConfirmCodeFragment.m9576d2();
        Intrinsics.checkNotNull(factoryM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.binding.common.unified.navigation.BindingVerifyCredentialNavigatorProvider");
        command.invoke(((InterfaceC19429b) factoryM9576d2).mo19380X());
        return Unit.INSTANCE;
    }

    /* renamed from: U5 */
    public static final C2169q0.b m19400U5(BindingConfirmCodeFragment bindingConfirmCodeFragment) {
        return bindingConfirmCodeFragment.m26030E5().getViewModelFactory();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: T5, reason: merged with bridge method [inline-methods] */
    public AbstractC19102b mo19403j5() {
        return (AbstractC19102b) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }
}
