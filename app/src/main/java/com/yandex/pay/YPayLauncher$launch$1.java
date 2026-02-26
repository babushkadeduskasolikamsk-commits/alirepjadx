package com.yandex.pay;

import e80.InterfaceC14185b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.YPayLauncher$launch$1", m58029f = "YPayLauncher.kt", m58030i = {}, m58031l = {44}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class YPayLauncher$launch$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC14185b $configProvider;
    final /* synthetic */ C13781r $yPayContractParams;
    int label;
    final /* synthetic */ YPayLauncher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YPayLauncher$launch$1(InterfaceC14185b interfaceC14185b, YPayLauncher yPayLauncher, C13781r c13781r, Continuation<? super YPayLauncher$launch$1> continuation) {
        super(2, continuation);
        this.$configProvider = interfaceC14185b;
        this.this$0 = yPayLauncher;
        this.$yPayContractParams = c13781r;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YPayLauncher$launch$1(this.$configProvider, this.this$0, this.$yPayContractParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC14185b interfaceC14185b = this.$configProvider;
            if (interfaceC14185b != null) {
                this.label = 1;
                if (interfaceC14185b.mo48905c(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.f40138d.m1256a(this.$yPayContractParams);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((YPayLauncher$launch$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
