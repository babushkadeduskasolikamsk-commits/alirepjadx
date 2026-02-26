package com.yandex.pay.core.p133di.viewmodel;

import androidx.view.ComponentActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Landroidx/lifecycle/o0;", "VM", "Lp3/a;", "invoke", "()Lp3/a;", "androidx/activity/ActivityViewModelLazyKt$viewModels$4", "<anonymous>"}, m57992k = 3, m57993mv = {2, 0, 0})
/* renamed from: com.yandex.pay.core.di.viewmodel.ViewModelBoilerplateKt$injectedViewModel$$inlined$viewModels$default$3 */
/* loaded from: classes4.dex */
public final class C13470x7d454a2 extends Lambda implements Function0<AbstractC20042a> {
    final /* synthetic */ Function0 $extrasProducer;
    final /* synthetic */ ComponentActivity $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13470x7d454a2(Function0 function0, ComponentActivity componentActivity) {
        super(0);
        this.$extrasProducer = function0;
        this.$this_viewModels = componentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final AbstractC20042a invoke() {
        AbstractC20042a abstractC20042a;
        Function0 function0 = this.$extrasProducer;
        return (function0 == null || (abstractC20042a = (AbstractC20042a) function0.invoke()) == null) ? this.$this_viewModels.mo1137c1() : abstractC20042a;
    }
}
