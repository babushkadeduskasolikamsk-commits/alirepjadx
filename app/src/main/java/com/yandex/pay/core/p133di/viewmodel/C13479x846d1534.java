package com.yandex.pay.core.p133di.viewmodel;

import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Landroidx/lifecycle/o0;", "VM", "Lp3/a;", "invoke", "()Lp3/a;", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$7", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
/* renamed from: com.yandex.pay.core.di.viewmodel.ViewModelBoilerplateKt$injectedViewModelGraph$$inlined$viewModels$default$3 */
/* loaded from: classes4.dex */
public final class C13479x846d1534 extends Lambda implements Function0<AbstractC20042a> {
    final /* synthetic */ Function0 $extrasProducer;
    final /* synthetic */ Lazy $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13479x846d1534(Function0 function0, Lazy lazy) {
        super(0);
        this.$extrasProducer = function0;
        this.$owner$delegate = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final AbstractC20042a invoke() {
        AbstractC20042a abstractC20042a;
        Function0 function0 = this.$extrasProducer;
        if (function0 != null && (abstractC20042a = (AbstractC20042a) function0.invoke()) != null) {
            return abstractC20042a;
        }
        InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(this.$owner$delegate);
        InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
        return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
    }
}
