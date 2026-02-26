package com.yandex.pay.core.network.interceptor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lokhttp3/a0;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lokhttp3/a0;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.network.interceptor.NetworkConnectionInterceptor$intercept$1", m58029f = "NetworkConnectionInterceptor.kt", m58030i = {}, m58031l = {25}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class NetworkConnectionInterceptor$intercept$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C19687a0>, Object> {
    final /* synthetic */ InterfaceC19766u.a $chain;
    final /* synthetic */ Ref.IntRef $curRetriesCount;
    int label;
    final /* synthetic */ AbstractC13531a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkConnectionInterceptor$intercept$1(Ref.IntRef intRef, AbstractC13531a abstractC13531a, InterfaceC19766u.a aVar, Continuation<? super NetworkConnectionInterceptor$intercept$1> continuation) {
        super(2, continuation);
        this.$curRetriesCount = intRef;
        this.$chain = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkConnectionInterceptor$intercept$1(this.$curRetriesCount, null, this.$chain, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0 && i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$curRetriesCount.element >= 3) {
            return null;
        }
        AbstractC13531a.m48042a(null);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C19687a0> continuation) {
        return ((NetworkConnectionInterceptor$intercept$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
