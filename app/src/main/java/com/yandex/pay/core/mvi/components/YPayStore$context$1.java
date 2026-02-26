package com.yandex.pay.core.mvi.components;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.InterfaceC18369w0;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, m57991d2 = {"<anonymous>", "", "STATE", "", "reducer", "Lkotlin/Function1;"}, m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.yandex.pay.core.mvi.components.YPayStore$context$1", m58029f = "YPayStore.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nYPayStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YPayStore.kt\ncom/yandex/pay/core/mvi/components/YPayStore$context$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,50:1\n230#2,5:51\n*S KotlinDebug\n*F\n+ 1 YPayStore.kt\ncom/yandex/pay/core/mvi/components/YPayStore$context$1\n*L\n26#1:51,5\n*E\n"})
/* loaded from: classes4.dex */
final class YPayStore$context$1 extends SuspendLambda implements Function2<Function1<Object, Object>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC13496g this$0;

    public YPayStore$context$1(AbstractC13496g abstractC13496g, Continuation<? super YPayStore$context$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        YPayStore$context$1 yPayStore$context$1 = new YPayStore$context$1(null, continuation);
        yPayStore$context$1.L$0 = obj;
        return yPayStore$context$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1 function1 = (Function1) this.L$0;
        InterfaceC18369w0 interfaceC18369w0M48009c = AbstractC13496g.m48009c(null);
        do {
            value = interfaceC18369w0M48009c.getValue();
        } while (!interfaceC18369w0M48009c.mo58754e(value, function1.invoke(value)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1<Object, Object> function1, Continuation<? super Unit> continuation) {
        return ((YPayStore$context$1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
