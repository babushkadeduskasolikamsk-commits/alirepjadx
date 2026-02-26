package com.yandex.pay.core.p133di.viewmodel;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Landroidx/lifecycle/o0;", "VM", "Landroidx/lifecycle/q0$b;", "invoke", "()Landroidx/lifecycle/q0$b;", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$8", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
/* renamed from: com.yandex.pay.core.di.viewmodel.ViewModelBoilerplateKt$injectedViewModelGraph$$inlined$viewModels$default$4 */
/* loaded from: classes4.dex */
public final class C13480x846d1535 extends Lambda implements Function0<C2169q0.b> {
    final /* synthetic */ Lazy $owner$delegate;
    final /* synthetic */ Fragment $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13480x846d1535(Fragment fragment, Lazy lazy) {
        super(0);
        this.$this_viewModels = fragment;
        this.$owner$delegate = lazy;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final C2169q0.b invoke() {
        C2169q0.b bVarMo1136b1;
        InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(this.$owner$delegate);
        InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
        if (interfaceC2164o != null && (bVarMo1136b1 = interfaceC2164o.mo1136b1()) != null) {
            return bVarMo1136b1;
        }
        C2169q0.b defaultViewModelProviderFactory = this.$this_viewModels.mo1136b1();
        Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
        return defaultViewModelProviderFactory;
    }
}
