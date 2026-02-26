package com.aliexpress.aer.webview.domain.usecase;

import com.aliexpress.aer.core.network.pojo.Response;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p815zg.InterfaceC23407a;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/core/network/pojo/Response;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/core/network/pojo/Response;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.domain.usecase.ShouldInterceptRequest2$makeProxyFetchRequest$response$1", m58029f = "ShouldInterceptRequest2.kt", m58030i = {}, m58031l = {248}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ShouldInterceptRequest2$makeProxyFetchRequest$response$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Response<? extends Unit>>, Object> {
    final /* synthetic */ AbstractC14850c $request;
    int label;
    final /* synthetic */ ShouldInterceptRequest2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShouldInterceptRequest2$makeProxyFetchRequest$response$1(ShouldInterceptRequest2 shouldInterceptRequest2, AbstractC14850c abstractC14850c, Continuation<? super ShouldInterceptRequest2$makeProxyFetchRequest$response$1> continuation) {
        super(2, continuation);
        this.this$0 = shouldInterceptRequest2;
        this.$request = abstractC14850c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShouldInterceptRequest2$makeProxyFetchRequest$response$1(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC23407a interfaceC23407a = this.this$0.f23401e;
        AbstractC14850c abstractC14850c = this.$request;
        this.label = 1;
        Object objMo15941b = interfaceC23407a.mo15941b(abstractC14850c, this);
        return objMo15941b == coroutine_suspended ? coroutine_suspended : objMo15941b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Response<? extends Unit>> continuation) {
        return ((ShouldInterceptRequest2$makeProxyFetchRequest$response$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
